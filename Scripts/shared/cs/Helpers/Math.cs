using AoC.Core;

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



public class Matrix
{
    public const double EPSILON = 1e-9;

    /// <summary> 
    /// Expects a double[n][n+1] array, where 0..n are the coefficients and n+1 is the result
    /// Solves until it is a reduced row echelo form so undertemined systems work too.
    /// </summary>
    public double[][] GaussJordanElimination(double[][] matrix)
    {
        int height = matrix.Length;
        if (height == 0)
        {
            Terminal.WriteLine("Matrix is empty!"); 
            return matrix;
        }
        int width = matrix[0].GetLength(0);
        int pivotRow = 0;

        for (int collum = 0; collum < width - 1; collum++)
        {
            // find largest coefficient
            double largestCoefficient = 0;
            int largestCoefficientRowIndex = -1;

            for (int row = pivotRow; row < height; row++)
            {
                double coefficient = matrix[row][collum];
                double coefficientAbs = Math.Abs(coefficient);
                if (coefficientAbs > Math.Abs(largestCoefficient) && coefficientAbs > EPSILON)
                {
                    largestCoefficient = coefficient;
                    largestCoefficientRowIndex = row;
                }
            }

            // no non zero coefficient found skip this collum and try the next
            if (largestCoefficientRowIndex == -1) continue;
            
            // swap rows with largest coefficient
            var temp = matrix[largestCoefficientRowIndex];
            matrix[largestCoefficientRowIndex] = matrix[pivotRow];
            matrix[pivotRow] = temp;

            // normalize pivotRow
            for (int element = 0; element < width; element++)
            {
                matrix[pivotRow][element] /= largestCoefficient;
            }

            // clean up the other rows
            for (int row = 0; row < height; row++)
            {
                // skip the pivot row
                if (row == pivotRow) continue;

                double factor = matrix[row][collum];
                for (int element = 0; element < width; element++)
                {
                    matrix[row][element] -= factor * matrix[pivotRow][element];
                }
            }

            pivotRow++;
        }

        return matrix;
    }
}