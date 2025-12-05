package aoc2024.days;

import java.util.Arrays;

import helpers.ReadInput;
import jochli.terminal.TerminalManager;

public class Day1 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        String[][] lists = ReadInput.stringArrayToStringGrid(input, "   ");
        lists = ReadInput.transposeStringGrid(lists);
        terminal.println(lists[0].length);

        Long[] listA = ReadInput.parseStringArray(lists[0], Long::parseLong, Long.class);
        Long[] listB = ReadInput.parseStringArray(lists[1], Long::parseLong, Long.class);

        Arrays.sort(listA);
        Arrays.sort(listB);

        terminal.addProgressBar("Progress", listA.length - 1);
        long sum = 0;

        for (int i = 0; i < listA.length; i++)
        {
            terminal.updateProgressBar(i);
            sum += Math.abs(listB[i] - listA[i]);
        }

        terminal.println("Sum of distances: " + sum);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String[][] lists = ReadInput.stringArrayToStringGrid(input, "   ");
        terminal.println(lists[0].length);

        Long[] listA = ReadInput.parseStringArray(lists[0], Long::parseLong, Long.class);
        Long[] listB = ReadInput.parseStringArray(lists[1], Long::parseLong, Long.class);

        Arrays.sort(listA);
        Arrays.sort(listB);

        terminal.addProgressBar("Progress", listA.length - 1);
        long sum = 0;

        for (int i = 0; i < listA.length; i++)
        {
            terminal.updateProgressBar(i);
            sum += listA[i] * countAppearences(listB, listA[i]);
        }

        terminal.println("Similarity score: " + sum);
    }

    private long countAppearences(Long[] list, Long target)
    {
        int count = 0;

        for (int i = 0; i < list.length; i++)
        {
            if (list[i] == target)
                count++;
        }

        return count;
    }

}
