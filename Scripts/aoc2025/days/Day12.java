package aoc2025.days;

import java.util.ArrayList;
import java.util.Objects;

import helpers.PresentRegion;
import jochli.terminal.TerminalManager;

public class Day12 implements Problem
{
    // a shape is stored as bitmasks from LSB to MSB in the first 9 bits
    @SuppressWarnings("unused")
    private Short[] shapes;
    // a regions is stored as its own class
    private PresentRegion[] regions;


    public void solvePart1(String[] input, TerminalManager terminal)
    {
        getShapesAndRegions(input);

        int counter = 0;

        for (PresentRegion region : regions)
        {
            if (region.canFit()) counter++;
        }

        terminal.println(counter);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {  
        terminal.println("There is no part 2!");
    }

    private void getShapesAndRegions(String[] input)
    {
        int biggestX = 0;
        int biggestY = 0;

        boolean isShape = false;
        boolean isRegion = false;

        short shape = 0;
        int shapeIndex = 0;

        ArrayList<Short> shapes = new ArrayList<>();
        ArrayList<PresentRegion> regions = new ArrayList<>();

        for (int i = 0; i < input.length; i++)
        {
            String line = input[i];

            if (isShape) 
            {
                for (int j = 0; j < line.length(); j++) 
                {
                    if (Objects.equals(line.charAt(j), '#')) 
                    {
                        shape |= (int)Math.pow(2, shapeIndex);
                    }

                    shapeIndex++;
                }
            }

            if (line.matches("\\d+:")) isShape = true;
            if (line.matches("\\d+x\\d+:.*")) isRegion = true;
            if (Objects.equals(line, ""))
            {
                isShape = false;
                isRegion = false;

                shapeIndex = 0;
                shapes.add(shape);
                shape = 0;
            }

            if (isRegion)
            {
                
                int[] region = new int[6];

                String[] parts = line.split(": ");
                String[] dimensions = parts[0].split("x");
                String[] amounts = parts[1].split(" ");

                int x = Integer.parseInt(dimensions[0]);
                int y = Integer.parseInt(dimensions[1]);

                if (x > biggestX) biggestX = x;
                if (y > biggestY) biggestY = y;

                for (int j = 0; j < amounts.length; j++) 
                {
                    region[j] = Integer.parseInt(amounts[j]);
                }

                regions.add(new PresentRegion(x, y, region));
            }
        }

        PresentRegion[] finalRegions = new PresentRegion[regions.size()];
        for (int i = 0; i < finalRegions.length; i++) finalRegions[i] = regions.get(i);

        this.shapes = shapes.toArray(new Short[0]);
        this.regions = finalRegions;

        System.out.println(biggestX + ", " + biggestY);
    }

}
