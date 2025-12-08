package aoc2025.days;

import helpers.ReadInput;
import helpers.RemoveResult;
import jochli.terminal.TerminalManager;

public class Day4 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        String[][] stringGrid = ReadInput.stringArrayToStringGrid(input, "", false);
        Boolean[][] grid = ReadInput.parseStringGrid(stringGrid, s -> s.equals("@"), Boolean.class);

        terminal.addProgressBar("Progress", 1);
        RemoveResult result = removeAccessible(grid);
        terminal.updateProgressBar(1);

        terminal.println("Rolls that can be acsessed: " + result.count);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String[][] stringGrid = ReadInput.stringArrayToStringGrid(input, "", false);
        Boolean[][] grid = ReadInput.parseStringGrid(stringGrid, s -> s.equals("@"), Boolean.class);

        int count = 0;
        int steps = 10000;

        terminal.addProgressBar("Progress", steps);
        for (int i = 0; i < 10000; i++)
        {
            terminal.updateProgressBar(i);
            RemoveResult result = removeAccessible(grid);

            if (result.count == 0)
            {
                steps = i;
                break;
            }

            count += result.count;
            grid = result.grid;
        }

        terminal.updateProgressBar(1f);
        terminal.println("Rolls that can be acsessed: " + count + " (in " + steps + " iterations)");
    }

    private RemoveResult removeAccessible(Boolean[][] grid)
    {
        Boolean[][] newGrid = new Boolean[grid.length][grid[0].length];
        
        for (int i = 0; i < newGrid.length; i++)
        {
            for (int j = 0; j < newGrid[i].length; j++)
            {
                newGrid[i][j] = false;
            }
        }
        
        int count = 0;

        for (int i = 0; i < grid.length; i++)
        {
            for (int j = 0; j < grid[i].length; j++)
            {
                if (grid[i][j])
                {
                    if (canBeAccessed(grid, i, j))
                        count++;
                    else
                        newGrid[i][j] = true;
                }
            }
        }

        return new RemoveResult(newGrid, count);
    }

    private boolean canBeAccessed(Boolean[][] grid, int x, int y)
    {
        int count = 0;

        for (int i = -1; i < 2; i++)
        {
            for (int j = -1; j < 2; j++)
            {
                int newX = x + i;
                int newY = y + j;

                if (i == 0 && j == 0)
                    continue;

                if (isInBounds(grid, newX, newY))
                {
                    if (grid[newX][newY])
                        count++;
                }
            }
        }

        return count < 4;
    }

    private boolean isInBounds(Boolean[][] grid, int x, int y)
    {
        if (x < 0 || y < 0)
            return false;
        if (x >= grid.length || y >= grid[0].length)
            return false;

        return true;
    }
}
