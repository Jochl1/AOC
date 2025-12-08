package helpers;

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

}
