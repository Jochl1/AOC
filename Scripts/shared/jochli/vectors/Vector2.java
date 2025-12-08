package jochli.vectors;

public class Vector2
{
    public static Vector2 ONE = new Vector2(1, 1);
    public static Vector2 ZERO = new Vector2(0, 0);

    public static Vector2 UP = new Vector2(0, 1);
    public static Vector2 DOWN = new Vector2(0, -1);
    public static Vector2 LEFT = new Vector2(-1, 0);
    public static Vector2 RIGHT = new Vector2(1, 0);

    public double x;
    public double y;

    public Vector2()
    {
        x = 0;
        y = 0;
    }

    public Vector2(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof Vector2))
            return false;
        Vector2 v = (Vector2) o;
        return x == v.x && y == v.y;
    }

    @Override
    public int hashCode()
    {
        return Double.hashCode(x) * 31 + Double.hashCode(y);
    }

    @Override
    public String toString()
    {
        return "(" + x + ", " + y + ")";
    }

    public Vector2 skalar(double a)
    {
        x *= a;
        y *= a;

        return this;
    }

    public Vector2 add(Vector2 other) 
    {
        x += other.x;
        y += other.y;

        return this;
    }

    public Vector2 sub(Vector2 other) 
    {
        x -= other.x;
        y -= other.y;

        return this;
    }

    public double dotProduct(Vector2 other) 
    {
        return x * other.x + y * other.y;
    }

    public double distance(Vector2 other)
    {
        double squared = Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2);
        return Math.sqrt(squared);
    }

    public double magnitude() 
    {
        return Math.sqrt(x*x + y*y);
    }

    public Vector2 normalize() 
    {
        double magnitude = magnitude();
        skalar(1 / magnitude);
        return this;
    }
}
