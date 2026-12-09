using System.Diagnostics;
using System.Reflection;

namespace AoC.Core;

/// <summary>
/// Shared entry point for every year. Program.cs of a year only calls <c>Runner.Run(year, args)</c>.
/// Usage:
///   dotnet run                -> interactive menu
///   dotnet run -- 3 1         -> day 3, part 1
///   dotnet run -- 3 2 e       -> day 3, part 2 with example input (Inputs/&lt;year&gt;/day3.example.txt)
/// </summary>
public static class Runner
{
    public static void Run(int year, string[] args)
    {
        var assembly = Assembly.GetEntryAssembly() ?? Assembly.GetExecutingAssembly();
        var days = assembly.GetTypes()
            .Where(t => typeof(IDay).IsAssignableFrom(t) && t is { IsAbstract: false, IsInterface: false })
            .Select(t => (IDay)Activator.CreateInstance(t)!)
            .Where(d => d.Day > 0) // Day0.template.cs is only a copy template
            .ToDictionary(d => d.Day);

        string inputDir = FindInputDir();

        if (args.Length >= 2)
        {
            RunDay(int.Parse(args[0]), int.Parse(args[1]), args.Length > 2 && args[2].StartsWith('e'));
            return;
        }

        Terminal.Title($"Advent of Code {year}");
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
            RunDay(day, part, example);
        }
        while (Terminal.ReadYesNo("Do you want to load another day: "));

        Terminal.WriteLine("Good bye!");

        void RunDay(int day, int part, bool example)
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
            Path.Combine(inputDir, year.ToString(), example ? $"day{day}.example.txt" : $"day{day}.txt");
    }

    /// <summary>Walks up from the working dir / exe dir until it finds the repo's "Inputs" folder.</summary>
    private static string FindInputDir()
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
}
