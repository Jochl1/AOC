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

public class Section
{
    private char type;
    private List<Vector2Int> parts = new();
    public Section(char type)
    {
        this.type = type;
    }

    public void Add(int x, int y)
    {
        parts.Add(new Vector2Int(x, y));
    }

    public int CalculatePerimeterCost()
    {
        int area = parts.Count;
        int perimeter = 0;

        foreach (Vector2Int part in parts)
        {
            if (!parts.Contains(part + Vector2Int.Up)) perimeter++;
            if (!parts.Contains(part + Vector2Int.Right)) perimeter++;
            if (!parts.Contains(part + Vector2Int.Down)) perimeter++;
            if (!parts.Contains(part + Vector2Int.Left)) perimeter++;
        }

        return area * perimeter;
    }

    private List<Fence> fences = new();

    public int CalculateSideCost()
    {
        int area = parts.Count;

        foreach(Vector2Int part in parts)
        {
            if (!parts.Contains(part + Vector2Int.Up)) fences.Add(new Fence(part, Vector2Int.Up));
            if (!parts.Contains(part + Vector2Int.Right)) fences.Add(new Fence(part, Vector2Int.Right));
            if (!parts.Contains(part + Vector2Int.Down)) fences.Add(new Fence(part, Vector2Int.Down));
            if (!parts.Contains(part + Vector2Int.Left)) fences.Add(new Fence(part, Vector2Int.Left));
        }

        for (int i = 0; i < fences.Count; i++)
        {
            for (int j = fences.Count - 1; j > i; j--)
            {
                if (fences[i].Join(fences[j]))
                {
                    fences[i].Add(fences[j]);
                    fences.RemoveAt(j);

                    j = fences.Count;
                }
            }
        }

        return area * fences.Count;
    }

}

public class Fence
{
    public List<Vector2Int> positions = new ();
    private Vector2Int direction;

    public Fence(Vector2Int position, Vector2Int direction)
    {
        positions.Add(position);
        this.direction = direction;
    }

    public void Add(Vector2Int position)
    {
        positions.Add(position);
    }

    public void Add(Fence fence)
    {
        foreach (Vector2Int position in fence.positions) positions.Add(position);
    }

    public bool Join(Fence fence)
    {
        if (fence.direction != direction) return false;

        Vector2Int left = direction.RotateLeft();
        Vector2Int right = direction.RotateRight();

        foreach (Vector2Int position in positions)
        {
            foreach (Vector2Int otherPosition in fence.positions)
            {
                if (position + left == otherPosition) return true;
                if (position + right == otherPosition) return true;
            }
        }

        return false;
    }
}
