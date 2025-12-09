package jochli.geometry;

import java.util.Objects;

public class Vector4Int
{
    public static Vector4Int ONE = new Vector4Int(1, 1, 1, 1);
    public static Vector4Int ZERO = new Vector4Int(0, 0, 0, 0);

    public static Vector4Int UP = new Vector4Int(0, 1, 0, 0);
    public static Vector4Int DOWN = new Vector4Int(0, -1, 0, 0);
    public static Vector4Int LEFT = new Vector4Int(-1, 0, 0, 0);
    public static Vector4Int RIGHT = new Vector4Int(1, 0, 0, 0);
    public static Vector4Int FORWARD = new Vector4Int(0, 0, 1, 0);
    public static Vector4Int BACKWARD = new Vector4Int(0, 0, -1, 0);
    public static Vector4Int W_POSITIVE = new Vector4Int(0, 0, 0, 1);
    public static Vector4Int W_NEGATIVE = new Vector4Int(0, 0, 0, -1);

    public int x;
    public int y;
    public int z;
    public int w;

    public Vector4Int()
    {
        x = 0;
        y = 0;
        z = 0;
        w = 0;
    }

    public Vector4Int(int x, int y, int z, int w)
    {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;

        if (!(o instanceof Vector4Int))
            return false;

        Vector4Int v = (Vector4Int) o;
        return x == v.x && y == v.y && z == v.z && w == v.w;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(x, y, z, w);
    }

    @Override
    public String toString()
    {
        return "(" + x + ", " + y + ", " + z + ", " + w + ")";
    }

    public Vector4Int skalar(int a)
    {
        x *= a;
        y *= a;
        z *= a;
        w *= a;

        return this;
    }

    public Vector4Int add(Vector4Int other)
    {
        x += other.x;
        y += other.y;
        z += other.z;
        w += other.w;

        return this;
    }

    public Vector4Int sub(Vector4Int other)
    {
        x -= other.x;
        y -= other.y;
        z -= other.z;
        w -= other.w;

        return this;
    }

    public int dotProduct(Vector4Int other)
    {
        return x * other.x + y * other.y + z * other.z + w * other.w;
    }

    public double distance(Vector4Int other)
    {
        double squared = Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2) + Math.pow(z - other.z, 2) + Math.pow(w - other.w, 2);
        return Math.sqrt(squared);
    }

    public double magnitude()
    {
        return Math.sqrt(x * x + y * y + z * z + w * w);
    }
}
