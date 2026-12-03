using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day03 : IDay
{
    public int Day => 3;
    public string Title => "Foggy Forest";

    private bool[,] forrest;
    private int width;

    public object? Part1(Input input)
    {
        forrest = input.Grid2D(c => c == '#');
        width = forrest.GetLength(0);

        Terminal.WriteLine("Forrest: " + width + " x " + width);

        int count = 0;

        using var bar = Terminal.Progress("Progress", width * width);
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < width; y++)
            {
                bar.Step();

                if (!forrest[x, y]) continue;

                for (int width = 1; width < this.width; width++)
                {
                    if (CheckTreeSquare(x, y, width)) count++;
                }
            }
        }

        return count;
    }

    private bool CheckTreeSquare(int x, int y, int width)
    {
        if (x + width >= this.width || y + width >= this.width) return false;

        if (forrest[x, y] && forrest[x + width, y] && forrest[x, y + width] && forrest[x + width, y + width]) return true;

        return false;
    }

    public object? Part2(Input input)
    {
        forrest = input.Grid2D(c => c == '#');
        width = forrest.GetLength(0);

        Terminal.WriteLine("Forrest: " + width + " x " + width);

        int count = 0;

        using var bar = Terminal.Progress("Progress", width * width);
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < width; y++)
            {
                bar.Step();

                if (!forrest[x, y]) continue;

                for (int deltaX = x + 1; deltaX < width; deltaX++)
                {
                    for (int deltaY = y + 1; deltaY < width; deltaY++)
                    {
                        if (!forrest[deltaX, deltaY]) continue;

                        if (CheckRotatedTreeSquare(new Vector2Int(x, y), new Vector2Int(deltaX, deltaY))) count++;
                    }
                }

                for (int width = 1; width < this.width; width++)
                {
                    if (CheckTreeSquare(x, y, width)) count++;
                }
            }
        }

        return count;
    }

    private bool CheckRotatedTreeSquare(Vector2Int a, Vector2Int b)
    {
        Vector2Int delta = (b - a).RotateLeft();

        if (a.x + delta.x < 0 || a.x + delta.x >= width) return false;
        if (a.y + delta.y < 0 || a.y + delta.y >= width) return false;
        if (b.x + delta.x < 0 || b.x + delta.x >= width) return false;
        if (b.y + delta.y < 0 || b.y + delta.y >= width) return false;


        if (forrest[a.x, a.y] && forrest[b.x, b.y] && forrest[a.x + delta.x, a.y + delta.y] && forrest[b.x + delta.x, b.y + delta.y])
        {
            //Terminal.WriteLine($"Sqare at: {a} to {b}, {a+delta} to {b+delta} Delta: {delta}, {(b-a)}");
            return true;
        }

        return false;
    }

}