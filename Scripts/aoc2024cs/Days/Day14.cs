using AoC.Core;
using AoC.Helpers;

namespace AoC.Days;

public class Day14 : IDay
{
    public int Day => 14;
    public string Title => "Restroom Redoubt";

    private bool[,] map;

    public object? Part1(Input input)
    {
        Vector2Int space = new Vector2Int(101, 103);
        int[] quadrants = new int[4];
        map = new bool[space.y, space.x];

        using var bar = Terminal.Progress("Progress", input.Count);
        foreach (var line in input.Lines)
        {
            bar.Step();
            var ints = Input.ExtractInts(line);
            Vector2Int position = new Vector2Int(ints[0], ints[1]);
            Vector2Int velocity = new Vector2Int(ints[2], ints[3]);
            Robot robot = new Robot(position, velocity, space);
            robot.Simulate(100);
            map[robot.GetPosition().y, robot.GetPosition().x] = true;
            int quadrant = robot.CheckQuadrant();
            if (quadrant != -1) quadrants[quadrant]++;
        }

        //Terminal.WriteGrid(map, b => b ? '#' : '.');

        return quadrants[0] * quadrants[1] * quadrants[2] * quadrants[3];
    }

    public object? Part2(Input input)
    {
        Vector2Int space = new Vector2Int(101, 103);
        List<Robot> robots = new();

        foreach (var line in input.Lines)
        {
            var ints = Input.ExtractInts(line);
            Vector2Int position = new Vector2Int(ints[0], ints[1]);
            Vector2Int velocity = new Vector2Int(ints[2], ints[3]);
            Robot robot = new Robot(position, velocity, space);
            robots.Add(robot);
        }

        int answer = int.MaxValue;
        var bar = Terminal.Progress("Progress", space.x * space.y);

        for (int step = 0; step < space.x * space.y; step++)
        {
            bar.Step();
            map = new bool[space.y, space.x];

            foreach (Robot robot in robots)
            {
                map[robot.GetPosition().y, robot.GetPosition().x] = true;
                robot.Simulate(1);
            }

            if (CheckMapForTree(map))
            {
                if (answer > step) answer = step;
                Terminal.WriteLine($"Grid after {step} steps:");
                Terminal.WriteGrid(map, b => b ? '#' : '.');
            }
        }

        return answer;
    }

    private bool CheckMapForTree(bool[,] map)
    {
        for (int y = 0; y < map.GetLength(0); y++)
        {
            for (int x = 0; x < map.GetLength(1); x++)
            {
                if (map[y, x])
                {
                    bool found = true;

                    for (int step = 0; step < 15; step++)
                    {
                        if (x + step >= map.GetLength(1))
                        {
                            found = false;
                            break;
                        }

                        if (!map[y, x + step])
                        {
                            found = false;
                            break;
                        }
                    }

                    if (found) return true;
                }
            }
        }

        return false;
    }

}

public class Robot
{
    private Vector2Int position;
    private Vector2Int velocity;
    private Vector2Int space;

    public Robot(Vector2Int position, Vector2Int velocity, Vector2Int space)
    {
        this.position = position;
        this.velocity = velocity;
        this.space = space;
    }

    public void Simulate(int steps)
    {
        for (int i = 0; i < steps; i++)
        {
            position += velocity;
            position = new Vector2Int(position.x % space.x, position.y % space.y);
            if (position.x < 0) position += new Vector2Int(space.x, 0);
            if (position.y < 0) position += new Vector2Int(0, space.y);
        }
    }

    public int CheckQuadrant()
    {
        int halfWidth = (space.x - 1) / 2;
        int halfHeight = (space.y - 1) / 2;

        if (position.x == halfWidth || position.y == halfHeight) return -1;
        if (position.x > halfWidth)
        {
            if (position.y > halfHeight) return 0;
            else return 1;
        }
        else
        {
            if (position.y > halfHeight) return 2;
            else return 3;
        }
    }

    public Vector2Int GetPosition()
    {
        return position;
    }
}