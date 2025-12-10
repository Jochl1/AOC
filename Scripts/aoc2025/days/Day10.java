package aoc2025.days;

import helpers.MachineState;
import jochli.terminal.TerminalManager;

public class Day10 implements Problem
{
    public void solvePart1(String[] input, TerminalManager terminal)
    {
        MachineState[] machines = new MachineState[input.length];

        for (int i = 0; i < input.length; i++) 
        {
            machines[i] = lineToMachineState(input[i]);
        }

        long sum = 0;
        terminal.addProgressBar("Progress", machines.length - 1);

        for (MachineState machine : machines) 
        {
            terminal.stepProgressBar();
            sum += machine.stepsToState();
        }

        terminal.println("Sum of button presses needed: " + sum);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        MachineState[] machines = new MachineState[input.length];

        for (int i = 0; i < input.length; i++) 
        {
            machines[i] = lineToMachineState(input[i]);
        }

        long sum = 0;
        terminal.addProgressBar("Progress", machines.length - 1);

        for (MachineState machine : machines) 
        {
            terminal.stepProgressBar();
            int maxSteps = 0;
            for (int i = 0; i < machine.joltages.length; i++) {
                maxSteps += machine.joltages[i];
            }
            terminal.println("Max steps: " + maxSteps);

            int steps = machine.stepsToJoltage();
            sum += steps;
            //terminal.println(steps);
        }

        terminal.println("Sum of button presses needed: " + sum);
    }


    private MachineState lineToMachineState(String line) 
    {
        String[] parts = line.split(" ");

        boolean[] lights = new boolean[0];
        int[][] buttons = new int[parts.length - 2][];
        int[] joltages = new int[0];

        int buttonsFound = 0;

        for (String string : parts) 
        {
            if (string.matches("\\[.*\\]"))
            {
                String[] state = string.replaceAll("[\\[\\]]", "").split("");
                lights = new boolean[state.length];

                for (int i = 0; i < state.length; i++) lights[i] = state[i].equals("#");    
            }
            if (string.matches("\\(.*\\)")) 
            {
                String[] numbers = string.replaceAll("[\\(\\)]", "").split("[^0-9]");
                int[] indexes = new int[numbers.length];

                for (int i = 0; i < numbers.length; i++) indexes[i] = Integer.parseInt(numbers[i]);

                buttons[buttonsFound] = indexes;
                buttonsFound++;
            }
            if (string.matches("\\{.*\\}")) 
            {
                String[] numbers = string.replaceAll("[\\{\\}]", "").split("[^0-9]");
                joltages = new int[numbers.length];

                for (int i = 0; i < numbers.length; i++) joltages[i] = Integer.parseInt(numbers[i]);
            }
        }

        return new MachineState(lights, buttons, joltages);
    }
}
