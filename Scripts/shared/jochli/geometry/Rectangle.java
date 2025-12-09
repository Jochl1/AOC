package jochli.geometry;

public class Rectangle
{
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;

    public Rectangle(int x, int y, int width, int height)
    {
        minX = x;
        minY = y;
        maxX = minX + width;
        maxY = minY + height;
    }

    public Rectangle(Vector2Int pointA, Vector2Int pointB)
    {
        int maxX = pointA.x;
        int minX = pointB.x;

        if (maxX < minX)
        {
            int temp = maxX;
            maxX = minX;
            minX = temp;
        }

        int maxY = pointA.y;
        int minY = pointB.y;

        if (maxY < minY)
        {
            int temp = maxY;
            maxY = minY;
            minY = temp;
        }

        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
    }

    public boolean isPointInRectangle(Vector2Int point)
    {
        if (minX > point.x || maxX < point.x)
            return false;

        if (minY > point.y || maxY < point.y)
            return false;

        return true;
    }

    public boolean overlaps(Rectangle other)
    {
        return minX < other.maxX && maxX > other.minX && minY < other.maxY && maxY > other.minY;
    }

    public long getArea()
    {
        return (long) (maxX - minX + 1) * (long) (maxY - minY + 1);
    }
}
