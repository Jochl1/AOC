namespace AoC.Core;

/// <summary>
/// Implement this for every day. Days are discovered automatically via reflection,
/// so there is no list to maintain – just add a new DayXX.cs file.
/// </summary>
public interface IDay
{
    int Day { get; }
    string Title { get; }

    /// <summary>Return the answer (number, string, ...). It gets printed and copied to the clipboard.</summary>
    object? Part1(Input input);

    object? Part2(Input input);
}
