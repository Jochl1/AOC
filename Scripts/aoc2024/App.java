package aoc2024;

import aoc2024.days.*;
import helpers.ReadInput;
import jochli.terminal.TerminalManager;

public class App
{
    private static TerminalManager terminal = new TerminalManager();
    private static Problem[] problems = { new Day1(), new Day2(), new Day3(), new Day4(), new Day5(), new Day6(), new Day7(), new Day8(), new Day9(), new Day10(), new Day11(), new Day12() };

    public static void main(String[] args)
    {
        terminal.println("-----{ Advent of Code 2024 }-----");
        run();
    }

    private static void run()
    {
        int day = terminal.readInt("Which day do you want to load: ", 1, 12);
        int part = terminal.readInt("Which part do you want to solve: ", 1, 2);
        ReadInput readInput = new ReadInput(2024, day, terminal);

        if (part == 1)
            problems[day - 1].solvePart1(readInput.readInputAsStringArray(), terminal);
        else
            problems[day - 1].solvePart2(readInput.readInputAsStringArray(), terminal);

        boolean again = terminal.readString("Do you want to load another day: ", new String[] { "yes", "no", "y", "n" }) % 2 == 0;

        if (again)
            run();
        else
            terminal.println("Good bye!");
    }
}
