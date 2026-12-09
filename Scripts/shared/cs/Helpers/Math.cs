namespace AoC.Helpers;

public class Vector2Int
{
    public static Vector2Int Up = new Vector2Int(0, 1);
    public static Vector2Int Down = new Vector2Int(0, -1);
    public static Vector2Int Left = new Vector2Int(-1, 0);
    public static Vector2Int Right = new Vector2Int(1, 0);
    public static Vector2Int Zero = new Vector2Int(0, 0);
    public static Vector2Int One = new Vector2Int(1, 1);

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

    // Vektor + Vektor
    public static Vector2Int operator +(Vector2Int a, Vector2Int b)
        => new(a.x + b.x, a.y + b.y);

    public static Vector2Int operator -(Vector2Int a, Vector2Int b)
        => new(a.x - b.x, a.y - b.y);

    // unäres Minus: -v
    public static Vector2Int operator -(Vector2Int a)
        => new(-a.x, -a.y);

    // Vektor * Skalar und Skalar * Vektor (beide Richtungen einzeln definieren)
    public static Vector2Int operator *(Vector2Int a, int k)
        => new(a.x * k, a.y * k);
    public static Vector2Int operator *(int k, Vector2Int a)
        => a * k;

    public static Vector2Int operator /(Vector2Int a, int k)
        => new(a.x / k, a.y / k);

    public static Vector2Int operator %(Vector2Int a, int k)
        => new(a.x % k, a.y % k);

    public bool Equals(Vector2Int? other)
        => other is not null && x == other.x && y == other.y;

    public override bool Equals(object? obj)
        => Equals(obj as Vector2Int);

    public override int GetHashCode()
        => HashCode.Combine(x, y);

    // optional: damit auch == und != value-basiert funktionieren
    public static bool operator ==(Vector2Int? a, Vector2Int? b)
        => a is null ? b is null : a.Equals(b);
    public static bool operator !=(Vector2Int? a, Vector2Int? b)
        => !(a == b);

    public override string ToString()
    {
        return "(" + x + "," + y + ")";
    }

    public Vector2Int RotateLeft()
    {
        return new Vector2Int(-y, x);
    }

    public Vector2Int RotateRight()
    {
        return new Vector2Int(y, -x);
    }
}

public class Vector3Int
{
    public static Vector3Int Up = new Vector3Int(0, 1, 0);
    public static Vector3Int Down = new Vector3Int(0, -1, 0);
    public static Vector3Int Left = new Vector3Int(-1, 0, 0);
    public static Vector3Int Right = new Vector3Int(1, 0, 0);
    public static Vector3Int Forward = new Vector3Int(0, 0, 1);
    public static Vector3Int Back = new Vector3Int(0, 0, -1);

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

    // Vector2Int -> Vector3Int (z = 0)
    public static implicit operator Vector3Int(Vector2Int v)
        => new(v.x, v.y, 0);

    // Vektor + Vektor
    public static Vector3Int operator +(Vector3Int a, Vector3Int b)
        => new(a.x + b.x, a.y + b.y, a.z + b.z);

    public static Vector3Int operator -(Vector3Int a, Vector3Int b)
        => new(a.x - b.x, a.y - b.y, a.z - b.z);

    // unäres Minus: -v
    public static Vector3Int operator -(Vector3Int a)
        => new(-a.x, -a.y, -a.z);

    // Vektor * Skalar und Skalar * Vektor
    public static Vector3Int operator *(Vector3Int a, int k)
        => new(a.x * k, a.y * k, a.z * k);
    public static Vector3Int operator *(int k, Vector3Int a)
        => a * k;

    public static Vector3Int operator /(Vector3Int a, int k)
        => new(a.x / k, a.y / k, a.z / k);

    public static Vector3Int operator %(Vector3Int a, int k)
        => new(a.x % k, a.y % k, a.z % k);

    public bool Equals(Vector3Int? other)
        => other is not null && x == other.x && y == other.y && z == other.z;

    public override bool Equals(object? obj)
        => Equals(obj as Vector3Int);

    public override int GetHashCode()
        => HashCode.Combine(x, y, z);

    public static bool operator ==(Vector3Int? a, Vector3Int? b)
        => a is null ? b is null : a.Equals(b);
    public static bool operator !=(Vector3Int? a, Vector3Int? b)
        => !(a == b);

    public override string ToString()
    {
        return "(" + x + "," + y + "," + z + ")";
    }

    // Rotation um die Z-Achse (wie Vector2Int, z bleibt)
    public Vector3Int RotateLeft()
    {
        return new Vector3Int(-y, x, z);
    }

    public Vector3Int RotateRight()
    {
        return new Vector3Int(y, -x, z);
    }
}

public class Vector2Long
{
    public static Vector2Long Up = new Vector2Long(0, 1);
    public static Vector2Long Down = new Vector2Long(0, -1);
    public static Vector2Long Left = new Vector2Long(-1, 0);
    public static Vector2Long Right = new Vector2Long(1, 0);

    public long x;
    public long y;

    public Vector2Long()
    {
        x = 0;
        y = 0;
    }

    public Vector2Long(long x, long y)
    {
        this.x = x;
        this.y = y;
    }

    // Vector2Int -> Vector2Long ohne Datenverlust
    public static implicit operator Vector2Long(Vector2Int v)
        => new(v.x, v.y);

    // Vektor + Vektor
    public static Vector2Long operator +(Vector2Long a, Vector2Long b)
        => new(a.x + b.x, a.y + b.y);

    public static Vector2Long operator -(Vector2Long a, Vector2Long b)
        => new(a.x - b.x, a.y - b.y);

    // unäres Minus: -v
    public static Vector2Long operator -(Vector2Long a)
        => new(-a.x, -a.y);

    // Vektor * Skalar und Skalar * Vektor
    public static Vector2Long operator *(Vector2Long a, long k)
        => new(a.x * k, a.y * k);
    public static Vector2Long operator *(long k, Vector2Long a)
        => a * k;

    public static Vector2Long operator /(Vector2Long a, long k)
        => new(a.x / k, a.y / k);

    public static Vector2Long operator %(Vector2Long a, long k)
        => new(a.x % k, a.y % k);

    public bool Equals(Vector2Long? other)
        => other is not null && x == other.x && y == other.y;

    public override bool Equals(object? obj)
        => Equals(obj as Vector2Long);

    public override int GetHashCode()
        => HashCode.Combine(x, y);

    public static bool operator ==(Vector2Long? a, Vector2Long? b)
        => a is null ? b is null : a.Equals(b);
    public static bool operator !=(Vector2Long? a, Vector2Long? b)
        => !(a == b);

    public override string ToString()
    {
        return "(" + x + "," + y + ")";
    }

    public Vector2Long RotateLeft()
    {
        return new Vector2Long(-y, x);
    }

    public Vector2Long RotateRight()
    {
        return new Vector2Long(y, -x);
    }
}