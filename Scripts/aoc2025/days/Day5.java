package aoc2025.days;

import java.util.ArrayList;
import java.util.Arrays;

import helpers.RangeIdResult;
import jochli.terminal.TerminalManager;

public class Day5 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {

        RangeIdResult result = splitInputIntoRangeId(input);
        int counter = 0;
        result.ranges = mergeRanges(result.ranges);
        terminal.addProgressBar("Progress", result.ids.length - 1);

        for (int i = 0; i < result.ids.length; i++)
        {
            terminal.updateProgressBar(i);
            for (int j = 0; j < result.ranges.length; j++)
            {
                if (isIdInRange(result.ranges[j][0], result.ranges[j][1], result.ids[i]))
                {
                    counter++;
                    break;
                }
            }
        }

        terminal.println("Sum of fresh product ids: " + counter);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        RangeIdResult result = splitInputIntoRangeId(input);

        long[][] mergedRanges = mergeRanges(result.ranges);
        long count = 0;

        terminal.addProgressBar("Progress", mergedRanges.length - 1);

        for (int i = 0; i < mergedRanges.length; i++)
        {
            terminal.updateProgressBar(i);
            count += mergedRanges[i][1] - mergedRanges[i][0] + 1;
        }

        terminal.println("Sum of fresh product ids: " + count);
    }

    private boolean isIdInRange(long min, long max, long id)
    {
        if (min > id)
            return false;
        if (max < id)
            return false;

        return true;
    }

    private long[][] mergeRanges(long[][] ranges)
    {
        if (ranges.length == 0)
            return ranges;

        // Sort by start so we can get every overlap
        Arrays.sort(ranges, (a, b) -> Long.compare(a[0], b[0]));

        ArrayList<long[]> merged = new ArrayList<>();

        long start = ranges[0][0];
        long end = ranges[0][1];

        for (int i = 1; i < ranges.length; i++)
        {
            long[] r = ranges[i];

            if (r[0] <= end + 1)
            {
                // Overlapping or touching → extend window an continue searching
                end = Math.max(end, r[1]);
            } else
            {
                // outside of current range, add old range to result and start
                // new search
                merged.add(new long[] { start, end });
                start = r[0];
                end = r[1];
            }
        }

        merged.add(new long[] { start, end });

        return merged.toArray(new long[0][0]);
    }

    private RangeIdResult splitInputIntoRangeId(String[] input)
    {
        boolean appendToIds = false;

        ArrayList<String> rawRanges = new ArrayList<String>();
        ArrayList<String> rawIds = new ArrayList<String>();

        for (int i = 0; i < input.length; i++)
        {
            if (input[i].equals(""))
            {
                appendToIds = true;
                continue;
            }

            if (appendToIds)
                rawIds.add(input[i]);
            else
                rawRanges.add(input[i]);
        }

        long[][] ranges = new long[rawRanges.size()][2];
        long[] ids = new long[rawIds.size()];

        for (int i = 0; i < rawRanges.size(); i++)
        {
            String[] parts = rawRanges.get(i).split("-");

            ranges[i][0] = Long.parseLong(parts[0]);
            ranges[i][1] = Long.parseLong(parts[1]);
        }

        for (int i = 0; i < rawIds.size(); i++)
        {
            ids[i] = Long.parseLong(rawIds.get(i));
        }

        /*
         * Arrays.sort(ranges, (a, b) -> { return Long.compare(a[1], b[1]); });
         */

        return new RangeIdResult(ranges, ids);
    }
}
