package helpers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class MachineState 
{
    private boolean[] lights;
    private int[][] buttons;
    public int[] joltages;

    private HashMap<String, Integer> visited;

    public MachineState(boolean[] lights, int[][] buttons, int[] joltages) 
    {
        this.lights = lights;
        this.buttons = buttons;
        this.joltages = joltages;
    }

    /* Part 1 */

    public int stepsToState() 
    {
        //figure out how many steps it takes to get the lights from all off (false) to the requestet patern with the available buttons
        //return the number of steps

        boolean[] state = new boolean[lights.length];
        for (int i = 0; i < state.length; i++) state[i] = false;

        visited = new HashMap<>();
        ArrayList<Integer> pressedButtons = new ArrayList<>();

        int minDepth = exploreLightState(0, state, pressedButtons, Integer.MAX_VALUE);

        return minDepth;
    }

    private int exploreLightState(int depth, boolean[] state, ArrayList<Integer> pressedButtons, int minDepth) 
    {
        if (Arrays.equals(state, lights)) return depth;
        if (depth >= minDepth) return Integer.MAX_VALUE;

        String hashValue = Arrays.toString(state);
        Integer stored = visited.get(hashValue);

        if (stored != null) 
        {
            // if we got here before with the same or even lower depth then prune this branch
            if (stored <= depth) return Integer.MAX_VALUE;
        }

        visited.put(hashValue, depth);

        for (int i = 0; i < buttons.length; i++) 
        {
            if (pressedButtons.contains(i)) continue;

            boolean[] newState = state.clone();
            ArrayList<Integer> newPressedButtons = new ArrayList<Integer>(pressedButtons);
            newPressedButtons.add(i);
            newState = applyLightButton(newState, i);
            int solutionDepth = exploreLightState(depth + 1, newState, newPressedButtons, minDepth);

            if (solutionDepth < minDepth) minDepth = solutionDepth;
        }

        return minDepth;
    }

    private boolean[] applyLightButton(boolean[] state, int buttonIndex) 
    {
        int[] button = buttons[buttonIndex];

        for (int i = 0; i < button.length; i++) 
        {
            state[button[i]] = !state[button[i]];
        }

        return state;
    }

    /* Part 2 */

    public int stepsToJoltage() 
    {
        // figure out how many buttons we need to press in order to reach the required joltage levels

        int[] state = new int[joltages.length];
        for (int i = 0; i < state.length; i++) state[i] = 0;

        visited = new HashMap<>();
        int minDepth = exploreJoltageState(0, state, Integer.MAX_VALUE);

        return minDepth;
    }

    private int exploreJoltageState(int depth, int[] state, int minDepth)
    {
        if (depth % 10 == 0) System.out.println(depth);

        if (Arrays.equals(state, joltages)) return depth;
        if (depth >= minDepth) return Integer.MAX_VALUE;

        String hashValue = Arrays.toString(state);
        Integer stored = visited.get(hashValue);

        if (stored != null) 
        {
            // if we got here before with the same or even lower depth then prune this branch
            if (stored <= depth) return Integer.MAX_VALUE;
        }

        visited.put(hashValue, depth);

        for (int i = 0; i < joltages.length; i++)
        {
            //we can't go back so if we increased a button too far then prune this branch
            if (joltages[i] < state[i]) return Integer.MAX_VALUE;
        }

        
        for (int i = 0; i < buttons.length; i++) 
        {
            int[] newState = state.clone();
            newState = applyJoltageButton(newState, i);
            int solutionDepth = exploreJoltageState(depth + 1, newState, minDepth);

            if (solutionDepth < minDepth) minDepth = solutionDepth;
        }

        return minDepth;
    }

    private int[] applyJoltageButton(int[] state, int buttonIndex)
    {
        int[] button = buttons[buttonIndex];

        for (int i = 0; i < button.length; i++) 
        {
            state[button[i]]++;
        }

        return state;
    }
}