package aoc2025.days;

import java.util.ArrayList;
import java.util.*;

import helpers.ReadInput;
import jochli.geometry.Vector2Int;
import jochli.terminal.TerminalManager;

public class Day7 implements Problem
{
    private String[][] GRID;
    private Hashtable<Vector2Int, Long> hashMap = new Hashtable<>();

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        String[][] grid = ReadInput.stringArrayToStringGrid(input, "", false);

        ArrayList<Integer> beams = new ArrayList<Integer>();
        ArrayList<Integer> oldBeams = new ArrayList<Integer>();

        terminal.addProgressBar("Progress", grid.length - 1);
        for (int j = 0; j < grid[0].length; j++)
        {
            if (grid[0][j].equals("S"))
            {
                // found start
                grid[0][j] = ".";
                beams.add(j);
            }
        }

        int splits = 0;

        for (int i = 0; i < grid.length; i++)
        {
            terminal.stepProgressBar();
            oldBeams = deepCopy(beams);
            beams.clear();

            for (int j = 0; j < oldBeams.size(); j++)
            {
                int index = oldBeams.get(j);
                if (grid[i][index].equals("."))
                {
                    grid[i][index] = "|";
                    beams.add(index);
                }

                if (grid[i][index].equals("^"))
                {
                    splits++;

                    if (grid[i][index - 1].equals("."))
                    {
                        grid[i][index - 1] = "|";
                        beams.add(index - 1);
                    }

                    if (grid[i][index + 1].equals("."))
                    {
                        grid[i][index + 1] = "|";
                        beams.add(index + 1);
                    }
                }
            }
        }

        terminal.println("Number of splits: " + splits);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String[][] grid = ReadInput.stringArrayToStringGrid(input, "", false);
        int start = -1;

        GRID = grid;

        for (int j = 0; j < grid[0].length; j++)
        {
            if (grid[0][j].equals("S"))
            {
                start = j;
                grid[0][start] = ".";
            }
        }

        terminal.addProgressBar("Progress", grid[0].length / 2);
        long states = getPaths(grid, start, 0);
        // terminal.println(GRID);
        // if you want to look at the tree with the
        // number of paths marked at each splitter
        terminal.updateProgressBar(1.0);
        terminal.println("Possible paths: " + states);
    }

    private long getPaths(String[][] grid, int x, int y)
    {
        Vector2Int position = new Vector2Int(x, y);
        Long stored = hashMap.get(position);

        if (stored != null)
            return stored;

        for (int newY = y; newY < grid.length; newY++)
        {
            if (grid[newY][x].equals("^"))
            {
                long states = getPaths(grid, x - 1, newY + 1);
                states += getPaths(grid, x + 1, newY + 1);
                GRID[position.y][position.x] = states + "";
                hashMap.put(position, states);
                return states;
            }
        }

        GRID[position.y][position.x] = 1 + "";
        hashMap.put(position, 1L);
        ReadInput.active.getTerminal().stepProgressBar();
        return 1;
    }

    private ArrayList<Integer> deepCopy(ArrayList<Integer> target)
    {
        ArrayList<Integer> result = new ArrayList<Integer>();

        for (int i = 0; i < target.size(); i++)
        {
            result.add(Integer.valueOf(target.get(i)));
        }

        return result;
    }

}
