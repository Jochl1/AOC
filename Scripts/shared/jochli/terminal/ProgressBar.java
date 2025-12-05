package jochli.terminal;

class ProgressBar
{
    private final String prefix;
    final int total;
    private final int barLength;
    private final char fillChar;
    private final char emptyChar;
    private final boolean decimal;

    private int current = 0;

    ProgressBar(String prefix, int total, int barLength, char fillChar, char emptyChar, boolean decimal)
    {
        this.prefix = prefix;
        this.total = total;
        this.barLength = barLength;
        this.fillChar = fillChar;
        this.emptyChar = emptyChar;
        this.decimal = decimal;
    }

    String setValue(int value)
    {
        current = Math.max(0, Math.min(value, total));
        return buildLine();
    }

    String buildLine()
    {
        double progress = (double) current / (double) total;
        int filled = (int) Math.round(progress * barLength);
        StringBuilder sb = new StringBuilder();
        if (prefix != null && !prefix.isEmpty())
            sb.append(prefix).append(" ");
        sb.append("[");
        for (int i = 0; i < barLength; i++)
            sb.append(i < filled ? fillChar : emptyChar);
        sb.append("] ");

        if (decimal)
            sb.append(String.format("%5.2f%%", progress * 100));
        else
            sb.append(String.format("%3d%%", (int) (progress * 100)));
        return sb.toString();
    }

    public int getCurrent()
    {
        return current;
    }
}
