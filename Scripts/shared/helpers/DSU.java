package helpers;


///
/// Disjoint Set Union
///

public class DSU
{
    private int[] parents;
    private int[] sizes;
    private int sets;

    public DSU(int n)
    {
        parents = new int[n];
        sizes = new int[n];
        sets = n;

        for (int i = 0; i < n; i++)
        {
            parents[i] = i;
            sizes[i] = 1;
        }
    }

    public int find(int x)
    {
        if (parents[x] != x)
            parents[x] = find(parents[x]);

        return parents[x];
    }

    public boolean union(int a, int b)
    {
        a = find(a);
        b = find(b);

        if (a == b)
            return false;

        if (sizes[a] < sizes[b])
        {
            int temp = a;
            a = b;
            b = temp;
        }

        parents[b] = a;
        sizes[a] += sizes[b];

        sets--;
        return true;
    }

    public int size(int x)
    {
        x = find(x);
        return sizes[x];
    }

    public int getSets()
    {
        return sets;
    }
}
