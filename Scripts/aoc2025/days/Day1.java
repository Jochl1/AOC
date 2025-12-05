package aoc2025.days;

import jochli.terminal.TerminalManager;

public class Day1 implements Problem
{

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        int state = 50;
        int counter = 0;

        terminal.addProgressBar("Progress", input.length - 1);

        for (int i = 0; i < input.length; i++)
        {
            terminal.updateProgressBar(i);
            int distance = Integer.parseInt(input[i].substring(1)) % 100;

            if (input[i].substring(0, 1).equals("L"))
            {
                state -= distance;
                if (state < 0)
                    state = 100 - Math.abs(state);
            } else
            {
                state += distance;
                if (state > 99)
                    state = state - 100;
            }

            if (state == 0)
                counter++;
        }

        terminal.println("Password: " + counter);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {

        int state = 50;
        int counter = 0;

        terminal.addProgressBar("Progress", input.length - 1);

        for (int i = 0; i < input.length; i++)
        {
            terminal.updateProgressBar(i);
            int distance = Integer.parseInt(input[i].substring(1));

            counter += (int) Math.floor((double) distance / (double) 100);
            distance %= 100;
            // max 99

            if (input[i].substring(0, 1).equals("L"))
            {
                // 0 - 99
                // 0 - 99
                // -99 - 99
                if (state == 0)
                    counter--;

                state -= distance;
                if (state < 0)
                {
                    counter++;
                    state = 100 - Math.abs(state);
                    // 1 - 99
                }
            } else
            {
                // 99 + 99 = 189
                state += distance;
                if (state > 99)
                {
                    state = state - 100;
                    // 0 - 89
                    if (state != 0)
                        counter++;
                }
            }

            if (state == 0)
                counter++;
        }

        terminal.println("Password: " + counter);
    }

}
