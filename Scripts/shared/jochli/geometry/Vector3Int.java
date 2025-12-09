package jochli.geometry;

public class Vector3Int
{
    public static Vector3Int ONE = new Vector3Int(1, 1, 1);
    public static Vector3Int ZERO = new Vector3Int(0, 0, 0);

    public static Vector3Int UP = new Vector3Int(0, 1, 0);
    public static Vector3Int DOWN = new Vector3Int(0, -1, 0);
    public static Vector3Int LEFT = new Vector3Int(-1, 0, 0);
    public static Vector3Int RIGHT = new Vector3Int(1, 0, 0);
    public static Vector3Int FORWARD = new Vector3Int(0, 0, 1);
    public static Vector3Int BACKWARD = new Vector3Int(0, 0, -1);

    public int x;
    public int y;
    public int z;

    public Vector3Int()
    {
        x = 0;
        y = 0;
        z = 0;
    }

    public Vector3Int(int x, int y, int z)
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

        if (!(o instanceof Vector3Int))
            return false;

        Vector3Int v = (Vector3Int) o;
        return x == v.x && y == v.y && z == v.z;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(x) * 31 + Integer.hashCode(y) * 17 + Integer.hashCode(z);
    }

    @Override
    public String toString()
    {
        return "(" + x + ", " + y + ", " + z + ")";
    }

    public Vector3Int skalar(int a)
    {
        x *= a;
        y *= a;
        z *= a;

        return this;
    }

    public Vector3Int add(Vector3Int other)
    {
        x += other.x;
        y += other.y;
        z += other.z;

        return this;
    }

    public Vector3Int sub(Vector3Int other)
    {
        x -= other.x;
        y -= other.y;
        z -= other.z;

        return this;
    }

    public int dotProduct(Vector3Int other)
    {
        return x * other.x + y * other.y + z * other.z;
    }

    public double distance(Vector3Int other)
    {
        double squared = Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2) + Math.pow(z - other.z, 2);
        return Math.sqrt(squared);
    }

    public double magnitude()
    {
        return Math.sqrt(x * x + y * y + z * z);
    }
}
