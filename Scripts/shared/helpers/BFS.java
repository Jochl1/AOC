package helpers;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Function;

public class BFS<State>
{
    /*
        General Breadth First Search
        great for finding the shortest path in a graph 
    */

    public List<State> search(State start, Function<State, Boolean> isTarget, Function<State, Iterable<State>> expand, int maxDepth) 
    {
        ArrayDeque<State> queue = new ArrayDeque<>();
        ArrayDeque<Integer> depths = new ArrayDeque<>();
        HashMap<State, State> parent = new HashMap<>();
        HashMap<State, Boolean> visited = new HashMap<>();  // Changed to HashMap for O(1) lookup

        queue.add(start);
        depths.add(0);
        parent.put(start, null);
        visited.put(start, true);  // Mark start as visited immediately

        while (!queue.isEmpty())
        {
            State current = queue.remove();
            int depth = depths.remove();
            
            // Check if we've reached the target
            if (isTarget.apply(current)) return buildPath(current, parent);

            // Don't expand beyond max depth
            if (depth >= maxDepth) continue;

            // Expand neighbors
            for (State next : expand.apply(current)) 
            {
                // Only process unvisited states
                if (!visited.containsKey(next))
                {
                    visited.put(next, true);
                    parent.put(next, current);
                    queue.add(next);
                    depths.add(depth + 1);
                }
            }
        }

        return null;
    }

    private List<State> buildPath(State target, HashMap<State, State> parent) 
    {
        LinkedList<State> path = new LinkedList<>();
        State current = target;

        while (current != null)
        {
            path.addFirst(current);
            current = parent.get(current);
        }

        return path;
    }
}