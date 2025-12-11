package aoc2024.days;
import jochli.terminal.TerminalManager;

public class Day4 implements Problem 
{

    static int[] dx = {1, -1, 0, 0,  1, 1, -1, -1};
    static int[] dy = {0, 0, 1, -1,  1,-1,  1, -1};

    static String target = "XMAS";


    public void solvePart1(String[] input, TerminalManager terminal) 
    {
        int n = input.length;
        int m = input[0].length();
        int total = 0;

        for (int y = 0; y < n; y++)
        {
            for (int x = 0; x < m; x++)
            {
                for (int d = 0; d < 8; d++)
                {
                    if (check(input, x, y, dx[d], dy[d])) total++;
                }
            }
        }

        terminal.println(total);
    }

    public void solvePart2(String[] input, TerminalManager terminal) 
    {
        int n = input.length;
        int m = input[0].length();
        int result = 0;

        for (int y = 1; y < n-1; y++) {
            for (int x = 1; x < m-1; x++) {
                if (input[y].charAt(x) != 'A') continue;

                // diagonal 1: (x-1,y-1), (x,y), (x+1,y+1)
                String d1 = "" + input[y-1].charAt(x-1) + input[y].charAt(x) + input[y+1].charAt(x+1);

                // diagonal 2: (x+1,y-1), (x,y), (x-1,y+1)
                String d2 = "" + input[y-1].charAt(x+1) + input[y].charAt(x) + input[y+1].charAt(x-1);

                boolean ok1 = d1.equals("MAS") || d1.equals("SAM");
                boolean ok2 = d2.equals("MAS") || d2.equals("SAM");

                if (ok1 && ok2) result++;
            }
        }

        terminal.println(result);
    }

    static boolean check(String[] g, int x, int y, int dx, int dy)
    {
        for (int i = 0; i < 4; i++)
        {
            int xx = x + dx * i;
            int yy = y + dy * i;
            if (yy <0 || yy >= g.length || xx < 0 || xx >= g[0].length()) return false;
            if (g[yy].charAt(xx) != target.charAt(i)) return false;
        }

        return true;
    }


}
