package aoc2024.days;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import helpers.ReadInput;
import jochli.terminal.TerminalManager;

public class Day3 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        String memory = ReadInput.mergeArray(input);
        Pattern pattern = Pattern.compile("mul\\((\\d{1,3}),(\\d{1,3})\\)");
        Matcher matcher = pattern.matcher(memory);

        terminal.addProgressBar("Progress", 690);
        int sum = 0;
        while (matcher.find())
        {
            terminal.stepProgressBar();
            int x = Integer.parseInt(matcher.group(1));
            int y = Integer.parseInt(matcher.group(2));
            sum += x * y;
        }

        terminal.println("Sum of correct mul operations: " + sum);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String memory = ReadInput.mergeArray(input);
        Pattern pattern = Pattern.compile("mul\\((\\d{1,3}),(\\d{1,3})\\)" + // mul(X,Y)
                "|do\\(\\)" + // do()
                "|don't\\(\\)" // don't()
        );
        Matcher matcher = pattern.matcher(memory);

        terminal.addProgressBar("Progress", 760);
        boolean enabled = true;
        int sum = 0;

        while (matcher.find())
        {
            terminal.stepProgressBar();
            if (matcher.group().startsWith("do()"))
            {
                enabled = true;
            } else if (matcher.group().startsWith("don't()"))
            {
                enabled = false;
            } else if (matcher.group(1) != null)
            {
                if (enabled)
                {
                    int x = Integer.parseInt(matcher.group(1));
                    int y = Integer.parseInt(matcher.group(2));
                    sum += x * y;
                }
            }
        }

        terminal.println("Sum of correct and enabled mul operations: " + sum);
    }
}
