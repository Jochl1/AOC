package aoc2024.days;

import java.util.ArrayList;

import helpers.ReadInput;
import jochli.terminal.TerminalManager;

public class Day2 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        String[][] stringGrid = ReadInput.stringArrayToStringGrid(input, " ", false);
        Long[][] grid = ReadInput.parseStringGrid(stringGrid, Long::parseLong, Long.class);

        terminal.addProgressBar("Progress", grid.length - 1);
        int count = 0;

        for (int i = 0; i < grid.length; i++)
        {
            terminal.updateProgressBar(i);
            if (isReportSafe(grid[i]))
            {
                count++;
            }
        }

        terminal.println("Safe reports: " + count);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String[][] stringGrid = ReadInput.stringArrayToStringGrid(input, " ", false);
        Long[][] grid = ReadInput.parseStringGrid(stringGrid, Long::parseLong, Long.class);

        terminal.addProgressBar("Progress", grid.length - 1);
        int count = 0;

        for (int i = 0; i < grid.length; i++)
        {
            terminal.updateProgressBar(i);
            if (isReportSafe(grid[i]))
            {
                count++;
            } else
            {
                if (isReportSafeWithDamper(grid[i]))
                {
                    count++;
                }
            }
        }

        terminal.println("Safe reports: " + count);
    }

    private boolean isReportSafe(Long[] report)
    {
        int rising = 0;

        for (int i = 1; i < report.length; i++)
        {
            long delta = report[i] - report[i - 1];

            if (delta == 0)
                return false;

            if (Math.abs(delta) > 3)
                return false;

            if (delta > 0)
            {
                if (rising == -1)
                    return false;

                rising = 1;
            }

            if (delta < 0)
            {
                if (rising == 1)
                    return false;

                rising = -1;
            }
        }

        return true;
    }

    private boolean isReportSafeWithDamper(Long[] report)
    {
        for (int i = 0; i < report.length; i++)
        {
            Long[] newReport = copyExcept(report, i);
            if (isReportSafe(newReport))
                return true;
        }

        return false;
    }

    private Long[] copyExcept(Long[] input, int exept)
    {
        ArrayList<Long> result = new ArrayList<Long>();

        for (int i = 0; i < input.length; i++)
        {
            if (i == exept)
                continue;

            result.add(input[i]);
        }

        return result.toArray(new Long[0]);
    }
}
