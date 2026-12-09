using System.Numerics;
using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day06 : IDay
{
    public int Day => 6;
    public string Title => "Obscured Airfield";


    Dictionary<int, List<int>> connections = new();
    Dictionary<int, int> graph = new();
    int[,] grid;
    int size = -1;
    public object? Part1(Input input)
    {
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            var ints = Input.ExtractInts(line);
            if (!connections.ContainsKey(ints[0])) connections.Add(ints[0], new List<int>());
            // add all connections stored behind the lamp 
            for (int i = 1; i < ints.Length; i++) connections[ints[0]].Add(Math.Abs(ints[i]));
            // all connections get added this lamp
            for (int i = 1; i < ints.Length; i++)
            {
                if (!connections.ContainsKey(Math.Abs(ints[i]))) connections.Add(Math.Abs(ints[i]), new List<int>());
                connections[Math.Abs(ints[i])].Add(ints[0]);
            }
        }

        int firstCorner = -1;

        foreach (int key in connections.Keys)
        {
            if (connections[key].Count == 2)
            {
                // found corner, start here
                search(key);
                firstCorner = key;
                break;
            }
        }

        var secondGraph = graph;
        graph = new();

        foreach (var kv in secondGraph.OrderBy(kv => kv.Value))
        {
            if (connections[kv.Key].Count == 2 && kv.Key != firstCorner)
            {
                // found second, close corner, start here
                search(kv.Key);
                size = graph[firstCorner];
                break;
            }
        }

        // distances from 2 corners that are close by -> enough to build the grid
        Terminal.WriteLine(size + " x " + size);
        int[,] grid = new int[size + 1, size + 1];

        foreach (int node in graph.Keys)
        {
            int dist1 = graph[node];
            int dist2 = secondGraph[node];

            int sum = dist1 + dist2;
            int row = (sum - size) / 2;
            int column = graph[node] - row;

            Terminal.WriteLine(column + ", " + row);
            grid[column, row] = node;
        }

        //Terminal.WriteLine(connections.Count);
        return grid[size / 2, size / 2];
    }

    private void search(int startNode)
    {
        Queue<int> nodes = new();
        graph.Add(startNode, 0);
        nodes.Enqueue(startNode);

        while (nodes.Count > 0)
        {
            int node = nodes.Dequeue();
            foreach (int connection in connections[node])
            {
                if (!graph.ContainsKey(connection))
                {
                    graph.Add(connection, graph[node] + 1);
                    nodes.Enqueue(connection);
                }
            }
        }
    }

    public object? Part2(Input input)
    {
        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            var ints = Input.ExtractInts(line);
            if (!connections.ContainsKey(ints[0])) connections.Add(ints[0], new List<int>());
            // add all connections stored behind the lamp 
            for (int i = 1; i < ints.Length; i++) connections[ints[0]].Add(Math.Abs(ints[i]));
            // all connections get added this lamp
            for (int i = 1; i < ints.Length; i++)
            {
                if (!connections.ContainsKey(Math.Abs(ints[i]))) connections.Add(Math.Abs(ints[i]), new List<int>());
                connections[Math.Abs(ints[i])].Add(ints[0]);
            }
        }

        int firstCorner = -1;

        foreach (int key in connections.Keys)
        {
            if (connections[key].Count == 2)
            {
                // found corner, start here
                search(key);
                firstCorner = key;
                break;
            }
        }

        var secondGraph = graph;
        graph = new();


        foreach (var kv in secondGraph.OrderBy(kv => kv.Value))
        {
            if (connections[kv.Key].Count == 2 && kv.Key != firstCorner)
            {
                // found second, close corner, start here
                search(kv.Key);
                size = graph[firstCorner];
                break;
            }
        }

        // distances from 2 corners that are close by -> enough to build the grid
        Terminal.WriteLine(size + " x " + size);
        grid = new int[size + 1, size + 1];

        foreach (int node in graph.Keys)
        {
            int dist1 = graph[node];
            int dist2 = secondGraph[node];

            int sum = dist1 + dist2;
            int row = (sum - size) / 2;
            int column = graph[node] - row;

            //Terminal.WriteLine(column + ", " + row);
            grid[column, row] = node;
        }

        for (int rotation = 0; rotation < 4; rotation++)
        {
            for (int mirrored = 0; mirrored < 2; mirrored++)
            {
                var result = CheckGridVariation(rotation, mirrored == 1);
                if (result.Item1)
                {
                    Terminal.WriteLine(rotation + ", " + mirrored);
                    return result.Item2;
                }
            }
        }

        return grid[size / 2, size / 2];
    }

    private (bool, Vector2Int) CheckGridVariation(int rotation, bool mirrored)
    {
        Vector2Int lampA = new Vector2Int(47, 30);
        Vector2Int lampB = new Vector2Int(29, 59);
        Vector2Int lampC = new Vector2Int(56, 35);

        Vector2Int aTob = lampB - lampA;
        Vector2Int aToc = lampC - lampA;

        Vector2Int realA = FindLampWithId(1);
        Vector2Int target = FindLampWithId(2026);

        Vector2Int aTotarget = target - realA;

        bool b = false;
        bool c = false;

        for (int i = 0; i < rotation; i++)
        {
            aTob = new Vector2Int(aTob.y, -aTob.x);
            aToc = new Vector2Int(aToc.y, -aToc.x);
        }

        if (mirrored)
        {
            aTob = new Vector2Int(-aTob.x, aTob.y);
            aToc = new Vector2Int(-aToc.x, aToc.y);
        }

        Vector2Int realB = realA + aTob;
        Vector2Int realC = realA + aToc;

        if (realB.x < 0 || realB.y < 0 || realB.x >= grid.GetLength(0) || realB.y >= grid.GetLength(0)) return (false, Vector2Int.Zero);
        if (realC.x < 0 || realC.y < 0 || realC.x >= grid.GetLength(0) || realC.y >= grid.GetLength(0)) return (false, Vector2Int.Zero);

        if (grid[realB.y, realB.x] == 2) b = true;
        if (grid[realC.y, realC.x] == 3) c = true;

        aTotarget = TransformPoint(aTotarget, rotation, mirrored);

        return (b == true && b == c, lampA + aTotarget);
    }

    private Vector2Int TransformPoint(Vector2Int point, int rotation, bool mirrored)
    {
        if (mirrored) point = new Vector2Int(-point.x, point.y);
        for (int i = 0; i < rotation; i++) point = new Vector2Int(-point.y, point.x);
        return point;
    }

    private Vector2Int FindLampWithId(int id)
    {
        for (int y = 0; y < grid.GetLength(0); y++)
        {
            for (int x = 0; x < grid.GetLength(1); x++)
            {
                if (grid[y, x] == id) return new Vector2Int(x, y);
            }
        }

        return new Vector2Int(-1, -1);
    }

}

