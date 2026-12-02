using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day12 : IDay
{
    public int Day => 12;
    public string Title => "Garden Groups";

    private List<Section> sections = new();
    char[,] plot;
    bool[,] counted;

    int heigth;
    int width;

    public object? Part1(Input input)
    {
        plot = input.Grid2D();
        heigth = plot.GetLength(0);
        width = plot.GetLength(1);

        counted = new bool[width,heigth];
        int cost = 0;
        
        
        Terminal.WriteLine($"Plot: {width}x{heigth} ({width*heigth})");

        using var bar = Terminal.Progress("Progress", width*heigth);
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < heigth; y++)
            {
                bar.Step();

                if (!counted[x, y])
                {
                    Section section = new Section(plot[x,y]);
                    sections.Add(section);
                    FloodFill(x, y, plot[x,y], section);
                    cost += section.CalculatePerimeterCost();
                }
            }
        }

        Terminal.WriteLine($"Found {sections.Count} sections!");

        return cost;
    }

    private void FloodFill(int x, int y, char target, Section section)
    {
        if (x < 0 || x >= width || y < 0 || y >= heigth) return;
        if (counted[x, y]) return;
        if (plot[x, y] != target) return;

        section.Add(x, y);
        counted[x, y] = true;

        FloodFill(x + 1, y, target, section);
        FloodFill(x - 1, y, target, section);
        FloodFill(x, y + 1, target, section);
        FloodFill(x, y - 1, target, section);
    }

    public object? Part2(Input input)
    {
        plot = input.Grid2D();
        heigth = plot.GetLength(0);
        width = plot.GetLength(1);

        counted = new bool[width,heigth];
        int cost = 0;
        
        
        Terminal.WriteLine($"Plot: {width}x{heigth} ({width*heigth})");

        using var bar = Terminal.Progress("Progress", width*heigth);
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < heigth; y++)
            {
                bar.Step();
                if (!counted[x, y])
                {
                    Section section = new Section(plot[x,y]);
                    sections.Add(section);
                    FloodFill(x, y, plot[x,y], section);
                    cost += section.CalculateSideCost();
                }
            }
        }

        Terminal.WriteLine($"Found {sections.Count} sections!");

        return cost;
    }

}