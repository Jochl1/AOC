package aoc2025.days;

import java.util.ArrayList;

import helpers.ReadInput;
import jochli.terminal.TerminalManager;

public class Day6 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        String[][] grid = ReadInput.stringArrayToStringGrid(input, "\\s+", true);
        grid = ReadInput.transposeStringGrid(grid);
        long result = 0;

        terminal.addProgressBar("Progress", grid.length - 1);

        for (String[] line : grid)
        {
            terminal.stepProgressBar();
            result += evaluateEqation(line);
        }

        terminal.println("Sum: " + result);

    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String[][] grid = ReadInput.stringArrayToStringGrid(input, "", false);
        grid = ReadInput.transposeStringGrid(grid);

        long result = 0;
        int start = 0;

        terminal.addProgressBar("Progress", grid.length - 1);

        for (int i = 0; i < grid.length; i++)
        {
            terminal.stepProgressBar();
            if (isEmpty(grid[i]))
            {
                String[][] block = getBlock(grid, start, i);
                result += solveBlock(block);
                start = i + 1;
            }

            if (i == grid.length - 1)
            {
                String[][] block = getBlock(grid, start, i + 1);
                result += solveBlock(block);
            }

        }

        terminal.println("Sum: " + result);
    }

    private boolean isEmpty(String[] line)
    {
        for (String elemet : line)
        {
            if (!elemet.equals(" "))
                return false;
        }

        return true;
    }

    private long solveBlock(String[][] block)
    {
        boolean add = block[0][block[0].length - 1].equals("+");
        block[0][block[0].length - 1] = " ";
        long result = parseNumber(block[0]);

        for (int i = 1; i < block.length; i++)
        {
            long number = parseNumber(block[i]);

            if (add)
                result += number;
            else
                result *= number;
        }

        return result;
    }

    private long evaluateEqation(String[] line)
    {
        boolean add = line[line.length - 1].equals("+");
        long result = Long.parseLong(line[0]);

        for (int i = 1; i < line.length - 1; i++)
        {
            if (add)
                result += Long.parseLong(line[i]);
            else
                result *= Long.parseLong(line[i]);
        }

        return result;
    }

    private String[][] getBlock(String[][] grid, int start, int stop)
    {
        ArrayList<ArrayList<String>> block = new ArrayList<ArrayList<String>>();

        for (int i = start; i < stop; i++)
        {
            ArrayList<String> line = new ArrayList<String>();

            for (int j = 0; j < grid[i].length; j++)
            {
                line.add(grid[i][j]);
            }

            block.add(line);
        }

        String[][] result = new String[block.size()][];
        for (int i = 0; i < block.size(); i++)
        {
            result[i] = block.get(i).toArray(new String[0]);
        }

        return result;
    }

    private long parseNumber(String[] line)
    {
        StringBuilder numberString = new StringBuilder();

        for (String element : line)
        {
            if (!element.equals(" "))
                numberString.append(element);
        }

        return Long.parseLong(numberString.toString());
    }

}
