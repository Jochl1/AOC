using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day14 : IDay
{
    public int Day => 14;
    public string Title => "Restroom Redoubt";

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

public class Robot
{
    private Vector2Int position;
    private Vector2Int velocity;
    private Vector2Int space;

    public Robot(Vector2Int position, Vector2Int velocity, Vector2Int space)
    {
        this.position = position;
        this.velocity = velocity;
        this.space = space;
    }
}