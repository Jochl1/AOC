package jochli.geometry;

public class Vector2Int
{
    public static Vector2Int ONE = new Vector2Int(1, 1);
    public static Vector2Int ZERO = new Vector2Int(0, 0);

    public static Vector2Int UP = new Vector2Int(0, 1);
    public static Vector2Int DOWN = new Vector2Int(0, -1);
    public static Vector2Int LEFT = new Vector2Int(-1, 0);
    public static Vector2Int RIGHT = new Vector2Int(1, 0);

    public int x;
    public int y;

    public Vector2Int()
    {
        x = 0;
        y = 0;
    }

    public Vector2Int(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;

        if (!(o instanceof Vector2Int))
            return false;

        Vector2Int v = (Vector2Int) o;
        return x == v.x && y == v.y;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(x) * 31 + Integer.hashCode(y);
    }

    @Override
    public String toString()
    {
        return "(" + x + ", " + y + ")";
    }

    public Vector2Int skalar(int a)
    {
        x *= a;
        y *= a;

        return this;
    }

    public Vector2Int add(Vector2Int other)
    {
        x += other.x;
        y += other.y;

        return this;
    }

    public Vector2Int sub(Vector2Int other)
    {
        x -= other.x;
        y -= other.y;

        return this;
    }

    public int dotProduct(Vector2Int other)
    {
        return x * other.x + y * other.y;
    }

    public double distance(Vector2Int other)
    {
        double squared = Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2);
        return Math.sqrt(squared);
    }

    public double magnitude()
    {
        return Math.sqrt(x * x + y * y);
    }
}
