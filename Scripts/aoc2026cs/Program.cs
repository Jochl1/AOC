using System.Diagnostics;
using System.Reflection;
using AoC.Core;

// Usage:
//   dotnet run                -> interactive menu
//   dotnet run -- 3 1         -> day 3, part 1
//   dotnet run -- 3 2 e       -> day 3, part 2 with example input (Inputs/2026/day3.example.txt)

const int Year = 2026;

var days = Assembly.GetExecutingAssembly().GetTypes()
    .Where(t => typeof(IDay).IsAssignableFrom(t) && t is { IsAbstract: false, IsInterface: false })
    .Select(t => (IDay)Activator.CreateInstance(t)!)
    .ToDictionary(d => d.Day);

string inputDir = FindInputDir();

if (args.Length >= 2)
{
    Run(int.Parse(args[0]), int.Parse(args[1]), args.Length > 2 && args[2].StartsWith('e'));
    return;
}

Terminal.Title($"Advent of Code {Year}");
do
{
    if (days.Count == 0)
    {
        Terminal.WriteLine("No days implemented yet. Add a DayXX.cs in Days/.", ConsoleColor.Red);
        return;
    }

    foreach (var d in days.Values.OrderBy(d => d.Day))
        Terminal.WriteLine($"  {d.Day,2}: {d.Title}", ConsoleColor.DarkGray);

    int day;
    while (!days.ContainsKey(day = Terminal.ReadInt("Which day do you want to load: ", 1, 25)))
        Terminal.WriteLine($"Day {day} is not implemented.", ConsoleColor.Red);

    int part = Terminal.ReadInt("Which part do you want to solve: ", 1, 2);
    bool example = File.Exists(InputPath(day, true)) && Terminal.ReadYesNo("Use example input? ");

    if (!Console.IsOutputRedirected) Console.Clear();
    Run(day, part, example);
}
while (Terminal.ReadYesNo("Do you want to load another day: "));

Terminal.WriteLine("Good bye!");

void Run(int day, int part, bool example)
{
    if (!days.TryGetValue(day, out var problem))
    {
        Terminal.WriteLine($"Day {day} is not implemented.", ConsoleColor.Red);
        return;
    }

    string path = InputPath(day, example);
    if (!File.Exists(path))
    {
        Terminal.WriteLine($"Input file not found: {path}", ConsoleColor.Red);
        return;
    }

    var input = Input.FromFile(path);
    Terminal.Title($"Day {day}: {problem.Title} part {part}{(example ? " (example)" : "")}");

    var sw = Stopwatch.StartNew();
    object? result = part == 1 ? problem.Part1(input) : problem.Part2(input);
    sw.Stop();

    if (result is not null)
    {
        Terminal.Write("Result: ");
        Terminal.WriteLine(result, ConsoleColor.Green);
        Terminal.CopyToClipboard(result.ToString() ?? "");
    }

    Terminal.Title($"Finished in {sw.Elapsed.TotalMilliseconds:0.###}ms");
}

string InputPath(int day, bool example) =>
    Path.Combine(inputDir, Year.ToString(), example ? $"day{day}.example.txt" : $"day{day}.txt");

// Walks up from the working dir / exe dir until it finds the repo's "Inputs" folder.
static string FindInputDir()
{
    foreach (var start in new[] { Directory.GetCurrentDirectory(), AppContext.BaseDirectory })
    {
        for (var dir = new DirectoryInfo(start); dir is not null; dir = dir.Parent)
        {
            var candidate = Path.Combine(dir.FullName, "Inputs");
            if (Directory.Exists(candidate))
                return candidate;
        }
    }
    throw new DirectoryNotFoundException("Could not find the 'Inputs' folder.");
}
