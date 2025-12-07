package helpers;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.function.Function;

import jochli.terminal.TerminalManager;

public class ReadInput
{
    public static ReadInput active;

    /*
     * Grids are two dimensional arrays like String[][] they are
     * String[row][colum] eg String[0] is an array containing all the values of
     * the first row or the first element of each colum
     * 
     * the method transposeGrid flips this structure now they are
     * String[colum][row] making it easy to only get certain colums eg String[0]
     * is an array containing all the values of the first colum or the first
     * element of each row
     */

    private int year;
    private int day;
    private TerminalManager terminal;

    public ReadInput(int year, int day, TerminalManager terminal)
    {
        this.year = year;
        this.day = day;
        this.terminal = terminal;

        if (active == null)
            active = this;
    }

    public String[] readInputAsStringArray()
    {
        String path = System.getProperty("user.dir") + "/Inputs/" + year + "/day" + day + ".txt";

        File file = new File(path);
        ArrayList<String> rawData = new ArrayList<String>();

        try (Scanner reader = new Scanner(file))
        {
            while (reader.hasNextLine())
                rawData.add(reader.nextLine());
        } catch (FileNotFoundException e)
        {
            System.err.println(e);
        }

        String[] data = new String[rawData.size()];

        for (int i = 0; i < data.length; i++)
        {
            data[i] = rawData.get(i);
        }

        return data;
    }

    public TerminalManager getTerminal()
    {
        return terminal;
    }

    public static String[] splitStringArray(String[] input, String regexSplit)
    {
        return mergeArray(input).split(regexSplit);
    }

    public static String mergeArray(String[] input)
    {
        StringBuilder data = new StringBuilder();

        for (int i = 0; i < input.length; i++)
        {
            data.append(input[i]);
        }

        return data.toString();
    }

    // #region ArrayParsing

    @SuppressWarnings("unchecked")
    public static <T> T[] parseStringArray(String[] input, Function<String, T> parser, Class<T> classOfType)
    {
        T[] result = (T[]) java.lang.reflect.Array.newInstance(classOfType, input.length);

        for (int i = 0; i < input.length; i++)
        {
            result[i] = parser.apply(input[i]);
        }

        return result;
    }

    // #endregion

    // #region Grids

    public static String[][] stringArrayToStringGrid(String[] input, String regexSplit, boolean trim)
    {
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
        {
            String line = input[i];
            if (trim)
                line.trim();
            grid[i] = line.split(regexSplit);
        }
        return grid;
    }

    public static String[][] transposeStringGrid(String[][] input)
    {
        ArrayList<ArrayList<String>> temp = new ArrayList<>();
        for (int i = 0; i < input.length; i++)
        {
            for (int j = 0; j < input[i].length; j++)
            {
                while (temp.size() <= j)
                    temp.add(new ArrayList<>());
                temp.get(j).add(input[i][j]);
            }
        }

        // convert ArrayList<ArrayList<String>> to String[][]
        String[][] transposed = new String[temp.size()][];
        for (int i = 0; i < temp.size(); i++)
        {
            transposed[i] = temp.get(i).toArray(new String[0]);
        }

        return transposed;
    }

    @SuppressWarnings("unchecked")
    public static <T> T[][] parseStringGrid(String[][] input, Function<String, T> parser, Class<T> clazz)
    {
        T[][] result = (T[][]) java.lang.reflect.Array.newInstance(clazz, input.length, 0);

        for (int i = 0; i < input.length; i++)
        {
            result[i] = (T[]) java.lang.reflect.Array.newInstance(clazz, input[i].length);
            for (int j = 0; j < input[i].length; j++)
            {
                result[i][j] = parser.apply(input[i][j]);
            }
        }

        return result;
    }

    // #endregion
}
