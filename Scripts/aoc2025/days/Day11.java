package aoc2025.days;

import java.util.Arrays;
import jochli.terminal.TerminalManager;

public class Day11 implements Problem
{
    private String[] devices;
    private int[][] links;

    private int indexDAC;
    private int indexFFT;

    private long[][] hash;

    public void solvePart1(String[] input, TerminalManager terminal)
    {
        devices = new String[input.length];
        links = new int[input.length][];

        for (int i = 0; i < input.length; i++) 
        {
            devices[i] = input[i].split(":")[0];
        }

        for (int i = 0; i < input.length; i++) 
        {
            String[] links = input[i].split(":")[1].trim().split(" ");
            this.links[i] = new int[links.length]; 
            for (int j = 0; j < links.length; j++) {
                this.links[i][j] = getDeviceIndex(links[j]);
            }
        }

        int startIndex = getDeviceIndex("you");
        terminal.println("Paths: " + search(startIndex));
    }

    public void solvePart2(String[] input, TerminalManager terminal)
    {
        devices = new String[input.length];
        links = new int[input.length][];

        for (int i = 0; i < input.length; i++) 
        {
            devices[i] = input[i].split(":")[0];
        }

        for (int i = 0; i < input.length; i++) 
        {
            String[] links = input[i].split(":")[1].trim().split(" ");
            this.links[i] = new int[links.length]; 
            for (int j = 0; j < links.length; j++) {
                this.links[i][j] = getDeviceIndex(links[j]);
            }
        }

        int indexSVR = getDeviceIndex("svr");
        indexDAC = getDeviceIndex("dac");
        indexFFT = getDeviceIndex("fft");

        hash = new long[devices.length][4];

        for (int i = 0; i < hash.length; i++) Arrays.fill(hash[i], -1);
            
        long paths = searchWithCondition(indexSVR, 0);

        terminal.println("Paths: " + paths);

        terminal.println(hash);
    }

    private int search(int index)
    {
        if (index == -1) return 1;

        int sumOfPaths = 0;

        for (int i = 0; i < links[index].length; i++)
        {
            sumOfPaths += search(links[index][i]);
        }

        return sumOfPaths;
    }


    // DFS with hashing and conditions as bitmask
    private long searchWithCondition(int node, int mask)
    {
        int newMask = mask;

        // update mask to include current state
        // bitwise OR to include state if not already
        if (node == indexDAC) newMask |= 1;
        if (node == indexFFT) newMask |= 2;

        // check if we reached OUT
        // if so return 1 (valid path) if bitmask is 3 (bit 1 (visited dac) and bit 2 (visited fft) is 1) 
        // if not then return 0 (no valid path)
        if (node == -1) return (newMask == 3) ? 1 : 0;

        // have we reached this position before with the same mask? then we can reuse that calculation
        if (hash[node][newMask] != -1) return hash[node][newMask];
            
        long sumOfPaths = 0;

        // explore links
        for (int link = 0; link < links[node].length; link++)
        {
            // recursive search (DF) to explore all links from here, sum up all the found paths
            sumOfPaths += searchWithCondition(links[node][link], newMask);
        }

        // store number of paths from this node with this mask to OUT while reaching DAC and FFT
        hash[node][newMask] = sumOfPaths;
        return sumOfPaths;
    }

    private int getDeviceIndex(String device) 
    {
        for (int i = 0; i < devices.length; i++) 
        {
            if (devices[i].equals(device)) return i;
        }

        return -1;
    }

}
