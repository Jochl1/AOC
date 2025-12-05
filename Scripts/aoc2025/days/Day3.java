package aoc2025.days;

import java.math.BigInteger;

import jochli.terminal.TerminalManager;

public class Day3 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {

        BigInteger total = BigInteger.ZERO;
        terminal.addProgressBar("Progress", input.length - 1);

        for (int i = 0; i < input.length; i++)
        {
            terminal.updateProgressBar(i);

            String[] cells = input[i].split("(?<=\\G.)");
            int[] bank = new int[cells.length];

            for (int j = 0; j < bank.length; j++)
                bank[j] = Integer.parseInt(cells[j]);

            int firstIndex = indexOfLargestDigit(bank, 0, 1);
            int secondIndex = indexOfLargestDigit(bank, firstIndex + 1, 0);
            BigInteger joltage = mergeNumbers(BigInteger.valueOf(bank[firstIndex]), BigInteger.valueOf(bank[secondIndex]));

            total = total.add(joltage);
        }

        terminal.println("Cobined max joltage is: " + total);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {

        BigInteger total = BigInteger.ZERO;
        terminal.addProgressBar("Progress", input.length - 1);

        for (int i = 0; i < input.length; i++)
        {
            terminal.updateProgressBar(i);

            String[] cells = input[i].split("(?<=\\G.)");
            int[] bank = new int[cells.length];
            int[] indexes = new int[12];

            for (int j = 0; j < bank.length; j++)
                bank[j] = Integer.parseInt(cells[j]);

            indexes[0] = indexOfLargestDigit(bank, 0, 11);
            BigInteger joltage = BigInteger.valueOf(bank[indexes[0]]);

            for (int j = 1; j < 12; j++)
            {
                indexes[j] = indexOfLargestDigit(bank, indexes[j - 1] + 1, 11 - j);
                joltage = mergeNumbers(joltage, BigInteger.valueOf(bank[indexes[j]]));
            }

            total = total.add(joltage);
        }

        terminal.println("Cobined max joltage is: " + total);
    }

    private int indexOfLargestDigit(int[] bank, int start, int ignore)
    {
        int index = -1;
        int largest = -1;

        if (bank.length <= start)
            return -1;

        for (int i = start; i < bank.length - ignore; i++)
        {
            if (bank[i] > largest)
            {
                largest = bank[i];
                index = i;
            }
        }

        return index;
    }

    public BigInteger mergeNumbers(BigInteger... digits)
    {
        StringBuilder sb = new StringBuilder(digits.length);
        for (BigInteger digit : digits)
            sb.append(digit);
        return new BigInteger(sb.toString());
    }

}
