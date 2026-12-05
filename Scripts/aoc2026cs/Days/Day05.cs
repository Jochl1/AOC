using System.Diagnostics.CodeAnalysis;
using System.Text.RegularExpressions;
using AoC.Core;

namespace AoC.Days;

public class Day05 : IDay
{
    public int Day => 5;
    public string Title => "Rhythmic Factory";

    public object? Part1(Input input)
    {
        List<Button> buttons = new();
        using var bar = Terminal.Progress("Progress", input.Count);

        Regex regex = new Regex(@"\[([^\]]+)\]");
        Regex numberRegex = new Regex(@"-?\d+");

        List<int> possibileNumbers = new();
        possibileNumbers.Add(0);

        foreach (Match match in regex.Matches(input.Raw))
        {
            string inner = match.Groups[1].Value;   // "9", "*9", "/2", "1->9", "oct", "bksp"

            int[] numbers = numberRegex.Matches(inner).Select(m => int.Parse(m.Value)).ToArray();

            if (inner.Contains("*")) buttons.Add(new Button(Button.Type.Multiply, numbers[0], 0));
            else if (inner.Contains("/")) buttons.Add(new Button(Button.Type.Divide, numbers[0], 0));
            else if (inner.Contains("->")) buttons.Add(new Button(Button.Type.Replace, numbers[0], numbers[1]));
            else if (inner.Contains("oct")) buttons.Add(new Button(Button.Type.Transform, 0, 0));
            else if (inner.Contains("bksp")) buttons.Add(new Button(Button.Type.Back, 0, 0));
            else buttons.Add(new Button(Button.Type.Append, numbers[0], 0));
        }

        for (int i = 0; i < 3; i++)
        {
            List<int> newNumbers = new();

            foreach (Button button in buttons)
            {
                foreach (int number in possibileNumbers)
                {
                    int result = button.Apply(number);
                    if (!possibileNumbers.Contains(result) && !newNumbers.Contains(result)) newNumbers.Add(result);
                }
            }

            possibileNumbers.AddRange(newNumbers);
        }

        int sum = 0;
        foreach (int num in possibileNumbers) sum += num;


        return sum;
    }

    public object? Part2(Input input)
    {
        List<Button> buttons = new();
        using var bar = Terminal.Progress("Progress", input.Count);

        Regex regex = new Regex(@"\[([^\]]+)\]");
        Regex numberRegex = new Regex(@"-?\d+");

        List<int> possibileNumbers = new();
        possibileNumbers.Add(0);

        foreach (Match match in regex.Matches(input.Raw))
        {
            string inner = match.Groups[1].Value;   // "9", "*9", "/2", "1->9", "oct", "bksp"

            int[] numbers = numberRegex.Matches(inner).Select(m => int.Parse(m.Value)).ToArray();

            if (inner.Contains("*")) buttons.Add(new Button(Button.Type.Multiply, numbers[0], 0));
            else if (inner.Contains("/")) buttons.Add(new Button(Button.Type.Divide, numbers[0], 0));
            else if (inner.Contains("->")) buttons.Add(new Button(Button.Type.Replace, numbers[0], numbers[1]));
            else if (inner.Contains("oct")) buttons.Add(new Button(Button.Type.Transform, 0, 0));
            else if (inner.Contains("bksp")) buttons.Add(new Button(Button.Type.Back, 0, 0));
            else buttons.Add(new Button(Button.Type.Append, numbers[0], 0));
        }

        while (true)
        {
            List<int> newNumbers = new();

            foreach (Button button in buttons)
            {
                foreach (int number in possibileNumbers)
                {
                    int result = button.Apply(number);
                    if (result > 9999) continue;
                    if (!possibileNumbers.Contains(result) && !newNumbers.Contains(result)) newNumbers.Add(result);
                }
            }

            if (newNumbers.Count == 0) break;

            possibileNumbers.AddRange(newNumbers);
        }

        int sum = 0;
        foreach (int num in possibileNumbers) sum += num;


        return sum;
    }

}

public class Button
{
    public enum Type { Append, Multiply, Divide, Replace, Transform, Back };

    Type type;
    int a;
    int b;

    public Button(Type type, int a, int b)
    {
        this.type = type;
        this.a = a;
        this.b = b;
    }

    public int Apply(int number)
    {
        switch (type)
        {
            case Type.Append: return int.Parse(number.ToString() + a.ToString());
            case Type.Multiply: return number * a;
            case Type.Divide: return (int)Math.Floor(number / (double)a);
            case Type.Replace: return int.Parse(Regex.Replace(number.ToString(), @$"{a}", b.ToString()));
            case Type.Transform: return int.Parse(Convert.ToString(number, 8));
            case Type.Back: if (number.ToString().Length > 1) return int.Parse(number.ToString().Substring(0, number.ToString().Length - 1)); else return 0;
        }

        return number;
    }
}