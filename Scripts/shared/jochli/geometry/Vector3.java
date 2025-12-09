package jochli.geometry;

public class Vector3
{
    public static Vector3 ONE = new Vector3(1, 1, 1);
    public static Vector3 ZERO = new Vector3(0, 0, 0);

    public static Vector3 UP = new Vector3(0, 1, 0);
    public static Vector3 DOWN = new Vector3(0, -1, 0);
    public static Vector3 LEFT = new Vector3(-1, 0, 0);
    public static Vector3 RIGHT = new Vector3(1, 0, 0);
    public static Vector3 FORWARD = new Vector3(0, 0, 1);
    public static Vector3 BACKWARD = new Vector3(0, 0, -1);

    public double x;
    public double y;
    public double z;

    public Vector3()
    {
        x = 0;
        y = 0;
        z = 0;
    }

    public Vector3(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof Vector3))
            return false;
        Vector3 v = (Vector3) o;
        return x == v.x && y == v.y && z == v.z;
    }

    @Override
    public int hashCode()
    {
        return Double.hashCode(x) * 31 + Double.hashCode(y) * 17 + Double.hashCode(z);
    }

    @Override
    public String toString()
    {
        return "(" + x + ", " + y + ", " + z + ")";
    }

    public Vector3 skalar(double a)
    {
        x *= a;
        y *= a;
        z *= a;

        return this;
    }

    public Vector3 add(Vector3 other)
    {
        x += other.x;
        y += other.y;
        z += other.z;

        return this;
    }

    public Vector3 sub(Vector3 other)
    {
        x -= other.x;
        y -= other.y;
        z -= other.z;

        return this;
    }

    public double dotProduct(Vector3 other)
    {
        return x * other.x + y * other.y + z * other.z;
    }

    public double distance(Vector3 other)
    {
        double squared = Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2) + Math.pow(z - other.z, 2);
        return Math.sqrt(squared);
    }

    public double magnitude()
    {
        return Math.sqrt(x * x + y * y + z * z);
    }

    public Vector3 normalize()
    {
        double magnitude = magnitude();
        skalar(1 / magnitude);
        return this;
    }
}
