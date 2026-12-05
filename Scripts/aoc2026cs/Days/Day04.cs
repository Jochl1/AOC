using AoC.Core;

namespace AoC.Days;

public class Day04 : IDay
{
    public int Day => 4;
    public string Title => "Perilous Pier";

    public object? Part1(Input input)
    {
        int totalLength = 0;
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();

            for (int i = 1; i < line.Length + 1; i++)
            {
                if (CheckSegment(line, i))
                {
                    Console.WriteLine($"{line}: min pattern is {i} long!");
                    totalLength += i;
                    break;
                }
            }
        }

        return totalLength;
    }

    private bool CheckSegment(string pattern, int segmentLength)
    {
        List<string> parts = new();
        int remainder = pattern.Length % segmentLength;
        int segments = (pattern.Length - remainder) / segmentLength;
        if (remainder > 0) segments++;
        for (int i = 0; i < segments; i++)
        {
            //Console.WriteLine($"{pattern}: part {i}: {segmentLength}");
            parts.Add(pattern.Substring(segmentLength * i, Math.Min(segmentLength, pattern.Length - (segmentLength * i))));
        }

        for (int i = 0; i < segmentLength; i++)
        {
            char symbol = '?';
            for (int segment = 0; segment < segments; segment++)
            {
                if (i > parts[segment].Length - 1) continue;

                if (parts[segment][i] != '?')
                {
                    if (symbol == '?') symbol = parts[segment][i];
                    else if (symbol != parts[segment][i]) return false;
                }
            }
        }

        return true;
    }

    public object? Part2(Input input)
    {
        int totalLength = 0;
        string barcode = "";
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines) barcode += line;

        Console.WriteLine(barcode);

        for (int i = 1; i < barcode.Length + 1; i++)
        {
            bar.Step();
            Terminal.Wait(100);

            if (CheckSegment(barcode, i))
            {
                Console.WriteLine($"{barcode}: min pattern is {i} long!");
                totalLength += i;
                break;
            }
        }

        return totalLength;
    }

}