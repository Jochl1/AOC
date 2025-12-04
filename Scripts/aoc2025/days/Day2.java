package aoc2025.days;

import jochli.terminal.TerminalManager;

public class Day2 implements Problem
{
    public void solvePart1(String[] input, TerminalManager terminal)
    {
        long[][] ids = inputToIDs(input);
        long total = 0;

        terminal.addProgressBar("Progress", ids.length - 1);

        for (int i = 0; i < ids.length; i++)
        {
            terminal.updateProgressBar(i);
            total += checkDuplicate(ids[i], false);
        }

        terminal.println("Sum of invalid IDs: " + total);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        long[][] ids = inputToIDs(input);
        long total = 0;

        terminal.addProgressBar("Progress", ids.length - 1);

        for (int i = 0; i < ids.length; i++)
        {
            terminal.updateProgressBar(i);
            total += checkDuplicate(ids[i], true);
        }

        terminal.println("Sum of invalid IDs: " + total);
    }

    private long[][] inputToIDs(String[] input)
    {
        StringBuilder data = new StringBuilder();

        for (int i = 0; i < input.length; i++)
        {
            data.append(input[i]);
        }

        input = data.toString().split(",");
        long[][] ids = new long[input.length][2];

        for (int i = 0; i < input.length; i++)
        {
            String[] rawIDs = input[i].split("-");
            for (int j = 0; j < rawIDs.length; j++)
            {
                ids[i][j] = Long.parseLong(rawIDs[j]);
            }
        }

        return ids;
    }

    private long checkDuplicate(long[] input, boolean checkNParts)
    {
        long results = 0;

        for (long i = input[0]; i < input[1] + 1; i++)
        {
            if (checkNParts)
            {
                if (isMadeOfNParts(Long.toString(i)) != 0)
                {
                    results += i;
                }
            } else
            {
                if (isMadeOfTwoParts(Long.toString(i)))
                {
                    results += i;
                }
            }
        }

        return results;
    }

    private boolean isMadeOfTwoParts(String input)
    {
        if (input.length() % 2 == 1)
            return false;

        int halfIndex = input.length() / 2;
        String part1 = input.substring(0, halfIndex);
        String part2 = input.substring(halfIndex);

        return part1.equals(part2);
    }

    private int isMadeOfNParts(String input)
    {
        for (int i = 1; i < input.length(); i++)
        {
            String[] parts = splitString(input, i);
            if (parts.length == 0)
                continue;

            if (areEqual(parts, i) != 0)
                return i;
        }

        return 0;
    }

    private String[] splitString(String input, int width)
    {
        int length = input.length();
        boolean divisible = length % width == 0;
        int parts = divisible ? length / width : 0;
        String[] result = new String[parts];

        for (int i = 0; i < parts; i++)
        {
            int startIndex = i * width;
            int endIndex = startIndex + width;
            result[i] = input.substring(startIndex, endIndex);
        }

        return result;
    }

    private int areEqual(String[] input, int parts)
    {
        if (input.length == 0)
            return 0;

        for (int i = 0; i < input.length; i++)
        {
            if (!input[0].equals(input[i]))
                return 0;
        }

        return parts;
    }

}
