import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import days.*;
import jochli.terminal.TerminalManager;
import jochli.terminal.TerminalManager.Color;

public class App
{
    private static TerminalManager terminal = new TerminalManager();
    private static Problem[] problems = { new Day1(), new Day2(), new Day3(), new Day4(), new Day5(), new Day6(), new Day7(), new Day8(), new Day9(), new Day10(), new Day11(), new Day12() };

    public static void main(String[] args)
    {
        terminal.println("-----{ Advent of Code 2025 }-----");
        run();
    }

    private static void run()
    {
        terminal.setTextColor(Color.Green);

        int day = terminal.readInt("Which day do you want to load: ", 1, 12);
        int part = terminal.readInt("Which part do you want to solve: ", 1, 2);
        String[] input = readInput(System.getProperty("user.dir") + "/2025/Inputs/day" + day + ".txt");

        if (part == 1)
            problems[day - 1].solvePart1(input, terminal);
        else
            problems[day - 1].solvePart2(input, terminal);

        boolean again = terminal.readString("Do you want to load another day: ", new String[] { "yes", "no", "y", "n" }) % 2 == 0;

        if (again)
            run();
        else
            terminal.println("Good bye!");
    }

    private static String[] readInput(String path)
    {
        File file = new File(path);
        ArrayList<String> rawData = new ArrayList<String>();

        try (Scanner reader = new Scanner(file))
        {
            while (reader.hasNextLine())
                rawData.add(reader.nextLine());
        } catch (FileNotFoundException e)
        {
            terminal.println(e);
        }

        String[] data = new String[rawData.size()];

        for (int i = 0; i < data.length; i++)
        {
            data[i] = rawData.get(i);
        }

        return data;
    }

}
