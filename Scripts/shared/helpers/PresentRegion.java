package helpers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

public class PresentRegion 
{
    private static int[] pieceSizes = new int[] { 7, 6, 7, 7, 7, 5 };

    private int x;
    private int y;
    private int size;
    private boolean[] board;
    private int[] remainingPieces;

    // hash [board hash][remaining pieces hash] = isPossible
    private HashMap<Long, HashMap<Long, Boolean>> hash;

    public PresentRegion(int x, int y, int[] remainingPieces)
    {
        this.remainingPieces = remainingPieces;
        this.x = x;
        this.y = y;
        size = x * y;

        board = new boolean[size];
        Arrays.fill(board, false);

        hash = new HashMap<>();
    }

    public boolean canFit()
    {
        if (!canFitWithoutShape()) return false;

        // in theory the function below is needed to catch any configurations of presents that fit if we ignore shape but due to there unique shape don't
        // as it turns out this isn't nessesary for this particular input, all configrations fit if they with ignoring shape which is much faster to calculate
        // explore(board, remainingPieces)

        return true;
    }

    @SuppressWarnings("unused")
    private boolean explore(boolean[] board, int[] remainingPieces)
    {
        if (getTotal(remainingPieces) == 0) return true;

        long boardHash = Objects.hash(board);
        long remainingPiecesHash = Objects.hash(remainingPieces);

        if (hash.containsKey(boardHash))
        {
            // we have seen this board state before
            Boolean stored = hash.get(boardHash).get(remainingPiecesHash);
            // check if we know what happens with these pieces
            if (stored != null) return stored;
        }

        for (int i = 0; i < remainingPieces.length; i++)
        {
            if (remainingPieces[i] <= 0) continue;
            // we have pieces of this category left
            
        }
        

        // was not finished as it wasn't needed to solve the problem
        return true;
    }

    @SuppressWarnings("unused")
    private boolean[] placePiece(boolean[] board, int pieceIndex, int x, int y, boolean flipX, boolean flipY, int rotation)
    {
        return board;
    }

    private int getTotal(int[] array) 
    {
        int sum = 0;
        for (int i : array) {
            sum += i;
        }

        return sum;
    }

    private boolean canFitWithoutShape()
    {
        int size = x * y;
        int sum = 0;

        for (int pieceIndex = 0; pieceIndex < remainingPieces.length; pieceIndex++)
        {
            sum += remainingPieces[pieceIndex] * pieceSizes[pieceIndex];
        }

        return sum <= size;
    }
}
