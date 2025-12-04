package helpers;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadInput 
{
    public static String[] readInputAsStringArray(int year, int day)
    {
        String path = System.getProperty("user.dir") + "/Inputs/" + year + "/day" + day + ".txt";

        File file = new File(path);
        ArrayList<String> rawData = new ArrayList<String>();

        try (Scanner reader = new Scanner(file))
        {
            while (reader.hasNextLine())
                rawData.add(reader.nextLine());
        } 
        catch (FileNotFoundException e)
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
}
