using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day13 : IDay
{
    public int Day => 13;
    public string Title => "Claw Contraption";

    public object? Part1(Input input)
    {
        Vector2Int buttonA = new();
        Vector2Int buttonB = new();
        Vector2Int target = new();

        long totalTokens = 0;

        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();

            if (line.Contains("Button A: ")) buttonA = new Vector2Int(int.Parse(line.Split("X+")[1].Split(',')[0]), int.Parse(line.Split("Y+")[1]));
            if (line.Contains("Button B: ")) buttonB = new Vector2Int(int.Parse(line.Split("X+")[1].Split(',')[0]), int.Parse(line.Split("Y+")[1]));
            if (line.Contains("Prize: "))
            {
                target = new Vector2Int(int.Parse(line.Split("X=")[1].Split(',')[0]), int.Parse(line.Split("Y=")[1]));
                ClawMachine clawMachine = new ClawMachine(buttonA, buttonB, target);
                long tokens = clawMachine.CalculateOptimalPath();
                if (tokens != -1) totalTokens += tokens;
            }
        }

        return totalTokens;
    }

    public object? Part2(Input input)
    {
        Vector2Long buttonA = new();
        Vector2Long buttonB = new();
        Vector2Long target = new();

        long totalTokens = 0;

        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();

            if (line.Contains("Button A: ")) buttonA = new Vector2Int(int.Parse(line.Split("X+")[1].Split(',')[0]), int.Parse(line.Split("Y+")[1]));
            if (line.Contains("Button B: ")) buttonB = new Vector2Int(int.Parse(line.Split("X+")[1].Split(',')[0]), int.Parse(line.Split("Y+")[1]));
            if (line.Contains("Prize: "))
            {
                target = new Vector2Long(long.Parse(line.Split("X=")[1].Split(',')[0]) + 10000000000000, long.Parse(line.Split("Y=")[1]) + 10000000000000);
                ClawMachine clawMachine = new ClawMachine(buttonA, buttonB, target);
                long tokens = clawMachine.CalculateOptimalPath();
                if (tokens != -1) totalTokens += tokens;
            }
        }

        return totalTokens;
    }

}

public class ClawMachine
{
    Vector2Long buttonA;
    Vector2Long buttonB;
    Vector2Long target;

    public ClawMachine(Vector2Long buttonA, Vector2Long buttonB, Vector2Long target)
    {
        this.buttonA = buttonA;
        this.buttonB = buttonB;
        this.target = target;
    }

    public long CalculateOptimalPath()
    {
        long denominator = (buttonA.x * buttonB.y) - (buttonA.y * buttonB.x);

        if (denominator == 0) return -1;

        double b = ((buttonA.x * target.y) - (buttonA.y * target.x)) / (double)denominator;
        double a = ((target.x - (buttonB.x * b)) / buttonA.x);

        if (!long.TryParse(a.ToString(), out long longA)) return -1;
        if (!long.TryParse(b.ToString(), out long longB)) return -1;

        return longA * 3 + longB;
    }

}