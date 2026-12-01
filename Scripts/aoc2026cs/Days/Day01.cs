using AoC.Core;

namespace AoC.Days;

public class Day01 : IDay
{
    public int Day => 1;
    public string Title => "Dusty Shed";

    public object? Part1(Input input)
    {
        Dictionary<int, int> count = new();

        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            int id = int.Parse(line);

            if (count.ContainsKey(id)) count[id]++;
            else count.Add(id, 1);
        }

        var sorted = count.OrderByDescending(kv => kv.Value).ToList();
        Terminal.WriteLine($"Most common ids: {sorted[0]}, {sorted[1]}, {sorted[2]}");
        int product = sorted[0].Key * sorted[1].Key * sorted[2].Key;

        return product;
    }

    public object? Part2(Input input)
    {
        Dictionary<int, int> count = new();

        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            int id = int.Parse(line);

            if (count.ContainsKey(id)) count[id]++;
            else count.Add(id, 1);
        }

        var sorted = count.OrderBy(kv => kv.Value).ToList();
        Terminal.WriteLine($"Least common ids: {sorted[0]}, {sorted[1]}, {sorted[2]}");
        int product = sorted[0].Key * sorted[1].Key * sorted[2].Key;

        return product;
    }
}
