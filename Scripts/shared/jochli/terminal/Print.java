package jochli.terminal;

import jochli.terminal.TerminalManager.Color;

class Print
{

    private boolean normal = true;
    private boolean bold = false;
    private boolean italic = false;
    private boolean underline = false;
    private boolean strikethrough = false;

    private Color textColor = Color.White;
    private Color backgroundColor = Color.None;
    private static final String reset = "\u001B[0m";

    public void setTextColor(Color color)
    {
        textColor = color;
    }

    public void setBackgroundColor(Color color)
    {
        backgroundColor = color;
    }

    public String print(Object message)
    {
        String text;

        if (message != null && message.getClass().isArray())
        {
            text = renderArray(message);
        } 
        else
        {
            text = String.valueOf(message);
        }

        System.out.print(getAnsiCode() + text + reset);
        return text;
    }

    private String renderArray(Object array)
    {
        int length = java.lang.reflect.Array.getLength(array);
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < length; i++)
        {
            Object element = java.lang.reflect.Array.get(array, i);

            if (element != null && element.getClass().isArray())
            {
                // recurse if nested array
                sb.append("\n" + renderArray(element));
            } else
            {
                sb.append(String.valueOf(element));
            }

            if (i < length - 1)
            {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }

    static void clear() 
    {
        try 
        {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) 
            {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } 
            else 
            {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } 
        catch (Exception e) 
        {
            // fallback
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    public void setStyle(boolean bold, boolean italic, boolean underline, boolean strikethrough)
    {
        normal = !bold && !italic && !underline && !strikethrough;
        this.bold = bold;
        this.italic = italic;
        this.underline = underline;
        this.strikethrough = strikethrough;
    }

    private String getAnsiCode()
    {
        return getAnsiCode(textColor);
    }

    private String getAnsiCode(Color color)
    {
        String code = "\u001B[";

        if (normal)
            code += "0;";
        if (bold)
            code += "1;";
        if (italic)
            code += "3;";
        if (underline)
            code += "4;";
        if (strikethrough)
            code += "9;";

        code += getColorCode(color) + ";";
        code += (getColorCode(backgroundColor) + 10);

        return code + "m";
    }

    private int getColorCode(Color color)
    {
        int code = 0;

        switch (color)
        {
        case None:
            return 0;
        case Black:
            code += 30;
            break;
        case Red:
            code += 31;
            break;
        case Green:
            code += 32;
            break;
        case Yellow:
            code += 33;
            break;
        case Blue:
            code += 34;
            break;
        case Purple:
            code += 35;
            break;
        case Cyan:
            code += 36;
            break;
        case White:
            code += 37;
            break;
        }

        return code;
    }

}
