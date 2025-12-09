package helpers;

import jochli.geometry.Vector2Int;

public class Range
{
    public long min;
    public long max;

    public Range()
    {
        min = 0;
        max = 0;
    }

    public Range(long min, long max)
    {
        this.min = min;
        this.max = max;
    }

    public static Range parseRange(String s)
    {
        String[] rawIDs = s.split("-");
        return new Range(Long.parseLong(rawIDs[0]), Long.parseLong(rawIDs[1]));
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;

        if (!(o instanceof Vector2Int))
            return false;

        Range r = (Range) o;
        return r.min == this.min && r.max == this.max;
    }

    @Override
    public String toString()
    {
        return "(" + min + "-" + max + ")";
    }
}
