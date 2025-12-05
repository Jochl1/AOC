package helpers;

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
}
