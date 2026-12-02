using System.Numerics;
using AoC.Core;

namespace AoC.Helpers;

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