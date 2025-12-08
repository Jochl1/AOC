package aoc2025;

import java.util.Timer;

import aoc2025.days.*;
import jochli.terminal.TerminalManager;
import helpers.ReadInput;

public class App
{
    private static TerminalManager terminal = new TerminalManager();
    private static Problem[] problems = { new Day1(), new Day2(), new Day3(), new Day4(), new Day5(), new Day6(), new Day7(), new Day8(), new Day9(), new Day10(), new Day11(), new Day12() };
    private static String[] titels = { "Secret Entrance", "Gift Shop", "Lobby", "Printing Department", "Cafeteria", "Trash Compactor", "Laboratories", "Playground", "", "", "", "" };
    private static ReadInput readInput;

    public static void main(String[] args)
    {
        terminal.println(getTitel("Advent of Code 2025"));
        run();
    }

    private static void run()
    {
        int day = terminal.readInt("Which day do you want to load: ", 1, 12);
        int part = terminal.readInt("Which part do you want to solve: ", 1, 2);
        readInput = new ReadInput(2025, day, terminal);

        terminal.clear();
        terminal.println(getTitel("Day " + day + ": " + titels[day - 1] + " part " + part));

        long startTime = System.nanoTime();

        if (part == 1)
            problems[day - 1].solvePart1(readInput.readInputAsStringArray(), terminal);
        else
            problems[day - 1].solvePart2(readInput.readInputAsStringArray(), terminal);

        long endTime = System.nanoTime();
        long durationMS = (endTime - startTime) / 1000000;
        terminal.println(getTitel("Finished in " + durationMS + "ms"));

        boolean again = terminal.readString("Do you want to load another day: ", new String[] { "yes", "no", "y", "n" }) % 2 == 0;

        if (again)
            run();
        else
            terminal.println("Good bye!");
    }

    private static String getTitel(String text)
    {
        int maxLength = 60;
        StringBuilder sb = new StringBuilder();
        double delta = (maxLength - text.length()) / 2f;

        for (int i = 0; i < Math.floor(delta); i++)
        {
            sb.append("-");
        }

        sb.append("{ " + text + " }");

        for (int i = 0; i < Math.ceil(delta); i++)
        {
            sb.append("-");
        }

        return sb.toString();
    }
}
