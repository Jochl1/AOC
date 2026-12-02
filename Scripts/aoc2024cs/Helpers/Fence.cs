namespace AoC.Helpers;

public class Fence
{
    public List<Vector2Int> positions = new ();
    private Vector2Int direction;

    public Fence(Vector2Int position, Vector2Int direction)
    {
        positions.Add(position);
        this.direction = direction;
    }

    public void Add(Vector2Int position)
    {
        positions.Add(position);
    }

    public void Add(Fence fence)
    {
        foreach (Vector2Int position in fence.positions) positions.Add(position);
    }

    public bool Join(Fence fence)
    {
        if (fence.direction != direction) return false;

        Vector2Int left = direction.RotateLeft();
        Vector2Int right = direction.RotateRight();

        foreach (Vector2Int position in positions)
        {
            foreach (Vector2Int otherPosition in fence.positions)
            {
                if (position + left == otherPosition) return true;
                if (position + right == otherPosition) return true;
            }
        }

        return false;
    }
}