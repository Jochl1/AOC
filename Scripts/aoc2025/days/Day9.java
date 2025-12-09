package aoc2025.days;

import java.util.ArrayList;
import java.util.Comparator;

import jochli.geometry.Polygon2DInt;
import jochli.geometry.Rectangle;
import jochli.geometry.Vector2Int;
import jochli.terminal.TerminalManager;

public class Day9 implements Problem
{
    public void solvePart1(String[] input, TerminalManager terminal)
    {
        Vector2Int[] positions = new Vector2Int[input.length];

        for (int i = 0; i < input.length; i++)
        {
            String[] parts = input[i].split(",");
            positions[i] = new Vector2Int(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }

        ArrayList<Long> areas = new ArrayList<>();
        terminal.addProgressBar("Progress", positions.length - 1);

        for (int a = 0; a < positions.length; a++)
        {
            terminal.stepProgressBar();
            for (int b = a + 1; b < positions.length; b++)
            {
                Rectangle rectangle = new Rectangle(positions[a], positions[b]);
                areas.add(rectangle.getArea());
            }
        }

        areas.sort(Comparator.comparingLong(a -> a));
        terminal.println("Largest area possible: " + areas.get(areas.size() - 1));
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        Vector2Int[] positions = new Vector2Int[input.length];

        for (int i = 0; i < input.length; i++)
        {
            String[] parts = input[i].split(",");
            positions[i] = new Vector2Int(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }

        Polygon2DInt polygon = new Polygon2DInt(positions);
        ArrayList<Long> areas = new ArrayList<>();

        terminal.addProgressBar("Progress", positions.length - 1);

        for (int a = 0; a < positions.length; a++)
        {
            terminal.stepProgressBar();
            for (int b = a + 1; b < positions.length; b++)
            {
                Rectangle rectangle = new Rectangle(positions[a], positions[b]);
                if (polygon.isRectangeInsidePolygon(rectangle))
                    areas.add(rectangle.getArea());
            }
        }

        areas.sort(Comparator.comparingLong(x -> x));
        terminal.println("Largest area inside polygon: " + areas.get(areas.size() - 1));
    }

}
