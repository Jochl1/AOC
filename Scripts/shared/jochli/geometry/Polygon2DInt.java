package jochli.geometry;

import helpers.viewer.Graph2DViewer;

public class Polygon2DInt
{
    private Vector2Int[] vertecies;
    private Rectangle[] edges;

    public Polygon2DInt(Vector2Int[] vertecies)
    {
        // build edges from vertecies
        Rectangle[] edges = new Rectangle[vertecies.length];

        for (int i = 0; i < vertecies.length - 1; i++)
            edges[i] = new Rectangle(vertecies[i], vertecies[i + 1]);

        edges[vertecies.length - 1] = new Rectangle(vertecies[vertecies.length - 1], vertecies[0]);

        this.vertecies = vertecies;
        this.edges = edges;
    }

    public boolean isRectangeInsidePolygon(Rectangle rectangle)
    {
        for (Rectangle edge : edges)
        {
            if (edge.overlaps(rectangle))
            {
                return false;
            }
        }

        return true;
    }

    public void showInBrowser()
    {
        try
        {
            Graph2DViewer.show(this.vertecies);
        } catch (Exception e)
        {
            // silently ignore viewer errors
        }
    }

}