using AoC.Core;

namespace AoC.Days;

public class Day0 : IDay
{
    public int Day => 0;
    public string Title => "";

    public object? Part1(Input input)
    {
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
        }

        return null;
    }

    public object? Part2(Input input)
    {
        return null;
    }

}