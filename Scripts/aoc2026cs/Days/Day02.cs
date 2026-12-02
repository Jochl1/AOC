using AoC.Core;

namespace AoC.Days;

public class Day02 : IDay
{
    public int Day => 2;
    public string Title => "Fulminating Farmland";

    private int[,] travel = new int[6, 6];

    // red (r), orange (o), yellow (y), green (g), blue (b), violet (v)
    public object? Part1(Input input)
    {
        // tabelle bauen
        for (int i = 0; i < 6; i++)
        {
            for (int j = 0; j < 6; j++)
            {
                // Züge die es braucht von i nach j
                int step = (j - i);
                if (step <= 0) step += 6;
                travel[i, j] = step;
            }
        }

        int steps = 0;
        int currentId = 0;
        char[] instructions = input.Grid()[0];

        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var instruction in instructions)
        {
            bar.Step();
            int nextId = InstructionToId(instruction);
            steps += travel[currentId, nextId];

            //Terminal.WriteLine(currentId + " to " + instruction + ": " + travel[currentId, nextId]);
            currentId = nextId;
        }

        return steps;
    }

    private int InstructionToId(char instruction)
    {
        return instruction switch
        {
            'r' => 0,
            'o' => 1,
            'y' => 2,
            'g' => 3,
            'b' => 4,
            'v' => 5,
            _ => -1,
        };
    }

    public object? Part2(Input input)
    {        
        char[] instructions = input.Grid()[0];
        int[] count = new int[6];

        using var bar = Terminal.Progress("Progress", instructions.Length);
        foreach (var instruction in instructions)
        {
            bar.Step();
            count[InstructionToId(instruction)]++;
        }

        int steps = count[0] * 6;
        for (int id = 5; id > 0; id--)
        {
            if (count[id] == 0) continue;
            steps += count[id] * 6 - 1;
        }

        return steps;
    }

}