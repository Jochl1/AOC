using System.Diagnostics;

namespace AoC.Core;

/// <summary>Console helpers: prompts, colors, titles, waiting and a progress bar.</summary>
public static class Terminal
{
    /// <summary>True while a progress bar line is open (no newline written yet).</summary>
    internal static bool ProgressLineOpen;

    /// <summary>Ends an open progress bar line so following output starts on a new line.</summary>
    internal static void CloseProgressLine()
    {
        if (!ProgressLineOpen) return;
        ProgressLineOpen = false;
        Console.WriteLine();
    }

    public static void Title(string text, int width = 60)
    {
        text = $"{{ {text} }}";
        int pad = Math.Max(0, width - text.Length);
        WriteLine(new string('-', pad / 2) + text + new string('-', pad - pad / 2), ConsoleColor.Yellow);
    }

    public static void WriteLine(object? message = null, ConsoleColor? color = null)
    {
        CloseProgressLine();
        if (color is { } c) Console.ForegroundColor = c;
        Console.WriteLine(message);
        if (color is not null) Console.ResetColor();
    }

    public static void Write(object? message, ConsoleColor? color = null)
    {
        CloseProgressLine();
        if (color is { } c) Console.ForegroundColor = c;
        Console.Write(message);
        if (color is not null) Console.ResetColor();
    }

    /// <summary>Prints a 2D grid row by row, each cell mapped to a char (default: ToString()).
    /// E.g. WriteGrid(boolGrid, b => b ? '#' : '.').</summary>
    public static void WriteGrid<T>(T[,] grid, Func<T, char>? cell = null)
    {
        CloseProgressLine();
        var sb = new System.Text.StringBuilder();
        for (int r = 0; r < grid.GetLength(0); r++)
        {
            for (int c = 0; c < grid.GetLength(1); c++)
                sb.Append(cell is null ? grid[r, c]?.ToString() : cell(grid[r, c]));
            sb.AppendLine();
        }
        Console.Write(sb);
    }

    /// <summary>Pauses the program for the given number of milliseconds, e.g. to watch output step by step.</summary>
    public static void Wait(int ms)
    {
        if (ms > 0) Thread.Sleep(ms);
    }

    /// <summary>Waits for a single key press (not echoed) and returns it. With allowed keys given,
    /// other keys are ignored. The prompt is removed again afterwards.</summary>
    public static ConsoleKey ReadKey(string? prompt = null, params ConsoleKey[] allowed)
    {
        CloseProgressLine();
        if (prompt is not null) Write(prompt, ConsoleColor.DarkGray);
        try
        {
            if (Console.IsInputRedirected)
            {
                // No real console (redirected input): Enter = Spacebar, "q"/"esc" or end of input = Escape.
                string? line = Console.ReadLine()?.Trim().ToLowerInvariant();
                return line is null or "q" or "esc" ? ConsoleKey.Escape : ConsoleKey.Spacebar;
            }
            while (true)
            {
                var key = Console.ReadKey(intercept: true).Key;
                if (allowed.Length == 0 || allowed.Contains(key)) return key;
            }
        }
        finally
        {
            if (prompt is not null && !Console.IsInputRedirected)
                Console.Write("\r" + new string(' ', prompt.Length) + "\r");
        }
    }

    /// <summary>For stepping through a simulation: Space/Enter = next step (true), Esc = stop (false).
    /// Usage: <c>for (int step = 0; ; step++) { ...draw...; if (!Terminal.WaitStep()) break; }</c></summary>
    public static bool WaitStep(string prompt = "[Space] next step   [Esc] stop") =>
        ReadKey(prompt, ConsoleKey.Spacebar, ConsoleKey.Enter, ConsoleKey.Escape) != ConsoleKey.Escape;

    public static string ReadString(string prompt)
    {
        Write(prompt, ConsoleColor.Cyan);
        return Console.ReadLine()?.Trim() ?? "";
    }

    public static int ReadInt(string prompt, int min, int max)
    {
        while (true)
        {
            if (int.TryParse(ReadString(prompt), out int value) && value >= min && value <= max)
                return value;
            WriteLine($"Please enter a number between {min} and {max}.", ConsoleColor.Red);
        }
    }

    public static bool ReadYesNo(string prompt)
    {
        while (true)
        {
            switch (ReadString(prompt).ToLowerInvariant())
            {
                case "y" or "yes" or "j" or "ja": return true;
                case "n" or "no" or "nein": return false;
            }
            WriteLine("Please answer yes or no.", ConsoleColor.Red);
        }
    }

    /// <summary>
    /// Usage: <c>using var bar = Terminal.Progress("Progress", input.Count);</c> then <c>bar.Step()</c> or <c>bar.Set(i)</c>.
    /// Redraws are throttled, so calling it in hot loops is fine.
    /// </summary>
    public static ProgressBar Progress(string name, long total) => new(name, total);

    public static void CopyToClipboard(string text)
    {
        try
        {
            if (!OperatingSystem.IsWindows()) return;
            using var p = Process.Start(new ProcessStartInfo("clip") { RedirectStandardInput = true, UseShellExecute = false });
            if (p is null) return;
            p.StandardInput.Write(text);
            p.StandardInput.Close();
            p.WaitForExit();
        }
        catch { /* clipboard is a nice-to-have */ }
    }
}

public sealed class ProgressBar : IDisposable
{
    private const int BarLength = 40;
    private readonly string _name;
    private readonly long _total;
    private readonly Stopwatch _sinceDraw = Stopwatch.StartNew();
    private long _current;
    private bool _done;

    internal ProgressBar(string name, long total)
    {
        _name = name;
        _total = Math.Max(1, total);
        Draw();
    }

    public void Step(long amount = 1) => Set(_current + amount);

    public void Set(long value)
    {
        _current = Math.Clamp(value, 0, _total);
        if (_sinceDraw.ElapsedMilliseconds >= 50 || _current == _total)
            Draw();
    }

    private void Draw()
    {
        _sinceDraw.Restart();
        double progress = (double)_current / _total;
        int filled = (int)Math.Round(progress * BarLength);
        Console.Write($"\r{_name} [{new string('#', filled)}{new string('-', BarLength - filled)}] {progress * 100,6:0.00}%");
        Terminal.ProgressLineOpen = true;
    }

    public void Dispose()
    {
        if (_done) return;
        _done = true;
        if (_current != _total)
        {
            _current = _total;
            Draw();
        }
        Terminal.CloseProgressLine();
    }
}
