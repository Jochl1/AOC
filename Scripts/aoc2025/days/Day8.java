package aoc2025.days;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

import helpers.DSU;
import helpers.Edge;
import helpers.ReadInput;
import helpers.viewer.Graph3DViewer;
import jochli.geometry.Vector3Int;
import jochli.terminal.TerminalManager;

public class Day8 implements Problem
{
    public void solvePart1(String[] input, TerminalManager terminal)
    {
        int iterations = 1000;

        String[][] grid = ReadInput.stringArrayToStringGrid(input, ",", false);
        Vector3Int[] positions = new Vector3Int[grid.length];

        for (int i = 0; i < positions.length; i++)
        {
            positions[i] = new Vector3Int(Integer.parseInt(grid[i][0]), Integer.parseInt(grid[i][1]), Integer.parseInt(grid[i][2]));
        }

        terminal.addProgressBar("Progress", positions.length - 1);

        ArrayList<Edge> allEdges = computeEdges(positions);
        ArrayList<Edge> usedEdges = new ArrayList<>();
        DSU dsu = new DSU(positions.length);

        for (int i = 0; i < iterations; i++)
        {
            Edge edge = allEdges.get(i);
            dsu.union(edge.a, edge.b);
            usedEdges.add(edge);
        }

        ArrayList<Integer> networkSizes = new ArrayList<>();
        for (int i = 0; i < positions.length; i++)
        {
            if (dsu.find(i) == i)
            {
                // is a root
                networkSizes.add(dsu.size(i));
            }
        }

        networkSizes.sort((a, b) -> b - a);

        long product = 1;

        for (int i = 0; i < 3; i++)
        {
            long boxes = networkSizes.get(i);
            terminal.println("Network #" + (i + 1) + ": " + boxes);
            product *= boxes;
        }

        terminal.println("Product of 3 largest Networks: " + product);

        // Show visualization
        Graph3DViewer.show(positions, allEdges, usedEdges);
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        String[][] grid = ReadInput.stringArrayToStringGrid(input, ",", false);
        Vector3Int[] positions = new Vector3Int[grid.length];

        for (int i = 0; i < positions.length; i++)
        {
            positions[i] = new Vector3Int(Integer.parseInt(grid[i][0]), Integer.parseInt(grid[i][1]), Integer.parseInt(grid[i][2]));
        }

        terminal.addProgressBar("Progress", positions.length - 1);

        ArrayList<Edge> allEdges = computeEdges(positions);
        ArrayList<Edge> usedEdges = new ArrayList<>();
        DSU dsu = new DSU(positions.length);

        for (int i = 0; i < allEdges.size(); i++)
        {
            Edge edge = allEdges.get(i);
            dsu.union(edge.a, edge.b);
            usedEdges.add(edge);

            if (dsu.getSets() == 1)
            {
                Vector3Int posA = positions[edge.a];
                Vector3Int posB = positions[edge.b];
                terminal.println("Last connection: " + posA + ", " + posB);
                terminal.println("Product of x components from last connection: " + (posA.x * posB.x));
                break;
            }
        }

        Graph3DViewer.show(positions, usedEdges);
    }

    private ArrayList<Edge> computeEdges(Vector3Int[] positions)
    {
        ArrayList<Edge> edges = new ArrayList<>();

        for (int i = 0; i < positions.length; i++)
        {
            ReadInput.active.getTerminal().stepProgressBar();
            for (int j = i + 1; j < positions.length; j++)
            {
                edges.add(new Edge(i, j, positions[i].distance(positions[j])));
            }
        }

        long[][] connection = new long[120][10];

        Arrays.sort(connection, (a, b) -> {
            if (a[2] < b[2])
                return -1;
            if (a[2] > b[2])
                return 1;
            return 0;
        });

        edges.sort(Comparator.comparingDouble(e -> e.distance));

        return edges;
    }
}
