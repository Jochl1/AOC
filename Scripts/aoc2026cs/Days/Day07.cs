using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day07 : IDay
{
    public int Day => 7;
    public string Title => "Lava Flows";

    private List<Instruction> instructions = new();
    private Dictionary<string, Vector2Int> positions = new();

    private Dictionary<string, (string, Vector2Int)> fromPositions = new();

    public object? Part1(Input input)
    {
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            instructions.Add(new Instruction(line));
        }

        List<string> needed = new();
        List<string> neededForFrom = new();
        needed.Add("SHOVEL");

        while (needed.Count > 0)
        {
            Instruction instruction = FindInstructionWith(needed[0]);

            switch (instruction.type)
            {
                case Instruction.Type.Is:
                    if (neededForFrom.Contains(instruction.target)) ResolveFrom(instruction.target);
                    positions.Add(instruction.target, instruction.position);
                    instructions.Remove(instruction);
                    break;
                case Instruction.Type.From:
                    if (positions.ContainsKey(instruction.from))
                        positions.Add(instruction.target, positions[instruction.from] + instruction.position);
                    else
                    {
                        fromPositions.Add(instruction.target, (instruction.from, instruction.position));
                        if (!neededForFrom.Contains(instruction.from)) neededForFrom.Add(instruction.from);
                    }
                    instructions.Remove(instruction);
                    break;
                case Instruction.Type.Between:
                    if (positions.ContainsKey(instruction.to))
            }

        }

        return null;
    }

    private void ResolveFrom(string target)
    {
        for (int i = fromPositions.Count - 1; i > 0; i--)
        {
            var kv = fromPositions.ElementAt(i);

            if (kv.Value.Item1 == target)
            {
                positions.Add(kv.Key, positions[kv.Value.Item1] + kv.Value.Item2);
            }
        }
    }

    private Instruction FindInstructionWith(string target)
    {
        foreach (Instruction instruction in instructions)
        {
            if (instruction.target == target) return instruction;
        }

        return null;
    }

    public object? Part2(Input input)
    {
        return null;
    }

}

public class Instruction
{
    public enum Type { Is, Between, From };

    public Type type;
    public string target = "";
    public Vector2Int position = Vector2Int.Zero;
    public string from = "";
    public string to = "";

    public Instruction(string line)
    {
        if (line.Contains("is at"))
        {
            type = Type.Is;

            var parts = line.Split(" is at ");
            target = parts[0];
            var numbers = parts[1].Split(",");
            position = new Vector2Int(int.Parse(numbers[0]), int.Parse(numbers[1]));
        }
        else if (line.Contains(" is between "))
        {
            type = Type.Between;

            var parts = line.Split(" is between ");
            target = parts[0];
            var targets = parts[1].Split(" and ");
            from = targets[0];
            to = targets[1];
        }
        else
        {
            type = Type.From;

            var parts = line.Split(" is ");
            target = parts[0];
            var targets = parts[1].Split(" from ");
            var numbers = targets[0].Split(",");
            position = new Vector2Int(int.Parse(numbers[0]), int.Parse(numbers[1]));
            from = targets[1];
        }
    }


}