using System.Text.RegularExpressions;

namespace AoC.Core;

/// <summary>Puzzle input with the usual parsing helpers.</summary>
public sealed partial class Input
{
    public string Raw { get; }
    public string[] Lines { get; }

    public Input(string raw)
    {
        Raw = raw.Replace("\r\n", "\n").TrimEnd('\n');
        Lines = Raw.Split('\n');
    }

    public static Input FromFile(string path) => new(File.ReadAllText(path));

    public int Count => Lines.Length;
    public string this[int i] => Lines[i];

    /// <summary>Lines as char grid: grid[row][col].</summary>
    public char[][] Grid() => Lines.Select(l => l.ToCharArray()).ToArray();

    /// <summary>Lines as rectangular char grid: grid[row, col] (short lines padded with ' ').</summary>
    public char[,] Grid2D()
    {
        int rows = Lines.Length, cols = Lines.Max(l => l.Length);
        var grid = new char[rows, cols];
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                grid[r, c] = c < Lines[r].Length ? Lines[r][c] : ' ';
        return grid;
    }

    /// <summary>Rectangular grid with every char mapped by a selector: grid[row, col] = selector(char)
    /// (short lines padded with <paramref name="pad"/> before mapping). E.g. Grid2D(c => c == '#') -> bool[,].</summary>
    public T[,] Grid2D<T>(Func<char, T> selector, char pad = ' ')
    {
        int rows = Lines.Length, cols = Lines.Max(l => l.Length);
        var grid = new T[rows, cols];
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                grid[r, c] = selector(c < Lines[r].Length ? Lines[r][c] : pad);
        return grid;
    }

    /// <summary>Lines as digit grid ("123" -> [1, 2, 3]).</summary>
    public int[][] DigitGrid() => Lines.Select(l => l.Select(c => c - '0').ToArray()).ToArray();

    /// <summary>Blocks separated by empty lines.</summary>
    public string[][] Blocks() => Raw.Split("\n\n").Select(b => b.Split('\n')).ToArray();

    /// <summary>Every line split by a separator (empty entries removed, trimmed).</summary>
    public string[][] Split(string separator = " ") =>
        Lines.Select(l => l.Split(separator, StringSplitOptions.RemoveEmptyEntries | StringSplitOptions.TrimEntries)).ToArray();

    /// <summary>Each line parsed with a custom parser.</summary>
    public T[] Parse<T>(Func<string, T> parser) => Lines.Select(parser).ToArray();

    /// <summary>All integers (incl. negative) in the whole input.</summary>
    public long[] Longs() => ExtractLongs(Raw);

    public int[] Ints() => ExtractInts(Raw);

    /// <summary>All integers per line.</summary>
    public long[][] LongsPerLine() => Lines.Select(ExtractLongs).ToArray();

    public int[][] IntsPerLine() => Lines.Select(ExtractInts).ToArray();

    public static long[] ExtractLongs(string s) => NumberRegex().Matches(s).Select(m => long.Parse(m.Value)).ToArray();
    public static int[] ExtractInts(string s) => NumberRegex().Matches(s).Select(m => int.Parse(m.Value)).ToArray();

    [GeneratedRegex(@"-?\d+")]
    private static partial Regex NumberRegex();
}
