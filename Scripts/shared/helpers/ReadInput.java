package helpers;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadInput
{
    private int year;
    private int day;

    public ReadInput(int year, int day)
    {
        this.year = year;
        this.day = day;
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

    public static Range[] stringArrayToRangeArray(String[] input)
    {
        return stringArrayToRangeArray(input, "-");
    }

    public static Range[] stringArrayToRangeArray(String[] input, String regexSplit)
    {
        Range[] ranges = new Range[input.length];

        for (int i = 0; i < input.length; i++)
        {
            String[] rawIDs = input[i].split(regexSplit);
            ranges[i] = new Range(Long.parseLong(rawIDs[0]), Long.parseLong(rawIDs[1]));
        }

        return ranges;
    }

    public static String[] splitStringArray(String[] input)
    {
        return splitStringArray(input, ",");
    }

    public static String[] splitStringArray(String[] input, String regexSplit)
    {
        StringBuilder data = new StringBuilder();

        for (int i = 0; i < input.length; i++)
        {
            data.append(input[i]);
        }

        return data.toString().split(",");
    }

    public static boolean[][] stringArrayToBooleanGrid(String[] input, Character match)
    {
        boolean[][] grid = new boolean[input.length][input[0].length()];

        for (int i = 0; i < input.length; i++)
        {
            for (int j = 0; j < input[0].length(); j++)
            {
                grid[i][j] = match.equals(input[i].charAt(j));
            }
        }

        return grid;
    }

    public static String[][] stringArrayToNArrays(String[] input, String regexSplit)
    {
        if (input.length == 0)
            return null;

        ArrayList<ArrayList<String>> result = new ArrayList<ArrayList<String>>();
        int n = input[0].split(regexSplit).length;

        result.clear();
        for (int i = 0; i < n; i++)
        {
            result.add(new ArrayList<>());
        }

        for (int i = 0; i < input.length; i++)
        {
            String[] parts = input[i].split(regexSplit);
            for (int j = 0; j < parts.length; j++)
            {
                result.get(j).add(parts[j]);
            }
        }

        String[][] array = new String[n][];
        for (int i = 0; i < n; i++)
            array[i] = result.get(i).toArray(new String[0]);

        return array;
    }

    public static long[] stringArrayToLongArray(String[] input)
    {
        long[] result = new long[input.length];

        for (int i = 0; i < input.length; i++)
        {
            result[i] = Long.parseLong(input[i]);
        }

        return result;
    }
}
