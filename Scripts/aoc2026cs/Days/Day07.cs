using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day07 : IDay
{
    public int Day => 7;
    public string Title => "Lava Flows";

    private List<Instruction> instructions = new();
    private Dictionary<string, Vector2Int> positions = new();

    private Dictionary<string, (string, Vector2Int)> fromPositions = new();

    private Dictionary<string, int> symbols = new();

    public object? Part1(Input input)
    {
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            instructions.Add(new Instruction(line));
        }

        Stack<string> stack = new();
        stack.Push("SHOVEL");

        while (stack.Count > 0)
        {
            string target = stack.Peek();

            List<Instruction> instructions = FindInstructionsWith(target);

            foreach (Instruction instruction in instructions)
            {   
                if (CanResolve(instruction))
                {
                    stack.Pop();
                    Resolve(instruction);   
                }
                else
                {
                    switch (instruction.type)
                    {
                        case Instruction.Type.From: 
                            if (!stack.Contains(instruction.from)) stack.Push(instruction.from); 
                            break;
                        case Instruction.Type.Between: 
                            if (!positions.ContainsKey(instruction.from) && !stack.Contains(instruction.from)) stack.Push(instruction.from); 
                            if (!positions.ContainsKey(instruction.to) && !stack.Contains(instruction.to)) stack.Push(instruction.to); 
                            break;
                    }
                }
            } 
        }

        return positions["SHOVEL"];
    }

    private bool CanResolve(Instruction instruction)
    {
        int count = 0;
        switch (instruction.type)
        {
            case Instruction.Type.Is: return true;
            case Instruction.Type.From: 
                count = 0;
                if (positions.ContainsKey(instruction.target)) count++;
                if (positions.ContainsKey(instruction.from)) count++;
                return count > 0;
            case Instruction.Type.Between: 
                count = 0;
                if (positions.ContainsKey(instruction.target)) count++;
                if (positions.ContainsKey(instruction.from)) count++;
                if (positions.ContainsKey(instruction.to)) count++;
                return count >= 2;
        }

        return false;
    }

    private void Resolve(Instruction instruction)
    {
        switch (instruction.type)
        {
            case Instruction.Type.Is: 
                positions.Add(instruction.target, instruction.position); 
                return;
            case Instruction.Type.From: 
                if (positions.ContainsKey(instruction.from)) positions.Add(instruction.target, positions[instruction.from] + instruction.position);
                else positions.Add(instruction.from, positions[instruction.target] + (instruction.position * -1));
                return;
            case Instruction.Type.Between:

                if (positions.ContainsKey(instruction.target))
                {
                    if (positions.ContainsKey(instruction.from)) positions.Add(instruction.to, positions[instruction.target] + (positions[instruction.target] - positions[instruction.from]));
                    else positions.Add(instruction.from, positions[instruction.target] + (positions[instruction.target] - positions[instruction.to]));
                }
                else positions.Add(instruction.target, (positions[instruction.from] + positions[instruction.to]) / 2);
                return;
        }

    }

    private  List<Instruction> FindInstructionsWith(string target)
    {
        List<Instruction> instructions = new();

        foreach (Instruction instruction in this.instructions)
        {
            if (instruction.target == target || instruction.from == target || instruction.to == target)
            {
                instructions.Add(instruction);
            }
        }

        return instructions;
    }

    public object? Part2(Input input)
    {
        using var bar = Terminal.Progress("Progress", 4);

        foreach (var line in input.Lines)
        {
            Instruction instruction = new Instruction(line);
            instructions.Add(instruction);

            switch (instruction.type)
            {
                case Instruction.Type.Is: 
                    GetCollum(instruction.target); 
                break;
                case Instruction.Type.From: 
                    GetCollum(instruction.target); 
                    GetCollum(instruction.from); 
                break;
                case Instruction.Type.Between: 
                    GetCollum(instruction.target); 
                    GetCollum(instruction.from); 
                    GetCollum(instruction.to); 
                break;
            }
        }

        bar.Step();

        int width = symbols.Count + 1;
        int height = instructions.Count;

        double[][] xMatrix = new double[height][];
        double[][] yMatrix = new double[height][];
        

        for (int row = 0; row < height; row++)
        {
            xMatrix[row] = new double[width];
            yMatrix[row] = new double[width];
        }

        for (int row = 0; row < height; row++)
        {
            Instruction instruction = instructions[row];
            switch (instruction.type)
            {
                case Instruction.Type.Is:
                    xMatrix[row][GetCollum(instruction.target)] = 1;
                    yMatrix[row][GetCollum(instruction.target)] = 1;
                    xMatrix[row][width - 1] = instruction.position.x;
                    yMatrix[row][width - 1] = instruction.position.y;
                break;
                case Instruction.Type.From:
                    xMatrix[row][GetCollum(instruction.target)] = 1;
                    yMatrix[row][GetCollum(instruction.target)] = 1;
                    xMatrix[row][GetCollum(instruction.from)] = -1;
                    yMatrix[row][GetCollum(instruction.from)] = -1;
                    xMatrix[row][width - 1] = instruction.position.x;
                    yMatrix[row][width - 1] = instruction.position.y;
                break;
                case Instruction.Type.Between:
                    xMatrix[row][GetCollum(instruction.target)] = 2;
                    yMatrix[row][GetCollum(instruction.target)] = 2;
                    xMatrix[row][GetCollum(instruction.from)] = -1;
                    yMatrix[row][GetCollum(instruction.from)] = -1;
                    xMatrix[row][GetCollum(instruction.to)] = -1;
                    yMatrix[row][GetCollum(instruction.to)] = -1;
                    xMatrix[row][width - 1] = 0;
                    yMatrix[row][width - 1] = 0;
                break;
            }
        }

        bar.Step();

        Matrix solver = new Matrix();

        xMatrix = solver.GaussJordanElimination(xMatrix);
        bar.Step();

        yMatrix = solver.GaussJordanElimination(yMatrix);
        bar.Step();

        Vector2Int position = new();

        for (int row = 0; row < height; row++)
        {
            if (xMatrix[row][GetCollum("X")] > Matrix.EPSILON) position.x = (int)Math.Round(xMatrix[row][width - 1]);
        }

        for (int row = 0; row < height; row++)
        {
            if (yMatrix[row][GetCollum("X")] > Matrix.EPSILON) position.y = (int)Math.Round(yMatrix[row][width - 1]);
        }

        return position;
    }

    private int GetCollum(string symbol)
    {
        if (!symbols.ContainsKey(symbol)) symbols.Add(symbol, symbols.Count);
        return symbols[symbol];
    }

}

public class Instruction
{
    public enum Type { Is, Between, From };

    public Type type;
    public string target = "";
    public Vector2Int position = Vector2Int.Zero;
    public string from = "";
    public string to = "";

    public Instruction(string line)
    {
        if (line.Contains("is at"))
        {
            type = Type.Is;

            var parts = line.Split(" is at ");
            target = parts[0];
            var numbers = parts[1].Split(",");
            position = new Vector2Int(int.Parse(numbers[0]), int.Parse(numbers[1]));
        }
        else if (line.Contains(" is between "))
        {
            type = Type.Between;

            var parts = line.Split(" is between ");
            target = parts[0];
            var targets = parts[1].Split(" and ");
            from = targets[0];
            to = targets[1];
        }
        else
        {
            type = Type.From;

            var parts = line.Split(" is ");
            target = parts[0];
            var targets = parts[1].Split(" from ");
            var numbers = targets[0].Split(",");
            position = new Vector2Int(int.Parse(numbers[0]), int.Parse(numbers[1]));
            from = targets[1];
        }
    }

    public override string ToString()
    {
        switch (type)
        {
            case Type.Is: return $"{target} is {position}";
            case Type.From: return $"{target} is {position} from {from}";
            case Type.Between: return $"{target} is between {from} and {to}";
        }

        return "Instruction could not be parsed!";
    }


}