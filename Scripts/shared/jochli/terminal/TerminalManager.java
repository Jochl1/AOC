package jochli.terminal;

import java.util.Objects;

public class TerminalManager
{
    public enum Color
    {
        None, Black, Red, Green, Yellow, Blue, Purple, Cyan, White
    };

    private ProgressBar progressBar = null;
    private Print printer;

    public TerminalManager()
    {
        printer = new Print();

        Print.clear();
    }

    public TerminalManager(Color textColor)
    {
        printer = new Print();
        printer.setTextColor(textColor);

        Print.clear();
    }

    public TerminalManager(Color textColor, Color backgroundColor, boolean bold, boolean italic, boolean underline, boolean strikethrough)
    {
        printer = new Print();
        printer.setTextColor(textColor);
        printer.setBackgroundColor(backgroundColor);
        printer.setStyle(bold, italic, underline, strikethrough);

        Print.clear();
    }

    // #region Print

    public void print(Object message)
    {
        if (!Objects.isNull(progressBar))
        {
            progressBar = null;
            print("\n");
        }

        printer.print(message);
    }

    public void println(Object message)
    {
        print(message);
        print("\n");
    }

    public void setStyle(boolean bold, boolean italic, boolean underline, boolean strikethrough)
    {
        printer.setStyle(bold, italic, underline, strikethrough);
    }

    public void setTextColor(Color color)
    {
        printer.setTextColor(color);
    }

    public void setBackgroundColor(Color color)
    {
        printer.setBackgroundColor(color);
    }

    public void clear()
    {
        Print.clear();
    }

    // #endregion

    // #region ProgressBar

    public void addProgressBar(String name)
    {
        addProgressBar(name, 100, 25, '=', ' ', false);
    }

    public void addProgressBar(String name, int steps)
    {
        addProgressBar(name, steps, 25, '=', ' ', false);
    }

    public void addProgressBar(String name, boolean decimal)
    {
        addProgressBar(name, 10000, 25, '=', ' ', decimal);
    }

    public void addProgressBar(String name, int steps, boolean decimal)
    {
        addProgressBar(name, steps, 25, '=', ' ', decimal);
    }

    public void addProgressBar(String name, int steps, int barLength, char fillChar, char emptyChar, boolean decimal)
    {
        if (!Objects.isNull(progressBar))
        {
            print("");
        }

        ProgressBar bar = new ProgressBar(name, steps, barLength, fillChar, emptyChar, decimal);
        progressBar = bar;
        printer.print(bar.buildLine());
    }

    public void updateProgressBar(double percent)
    {
        if (progressBar == null)
            return;

        updateProgressBar((int) Math.round(progressBar.total * percent));
    }

    public void updateProgressBar(int value)
    {
        if (progressBar == null)
            return;

        progressBar.setValue(value);
        printer.print("\r" + progressBar.buildLine());
    }

    public void stepProgressBar()
    {
        if (progressBar == null)
            return;

        progressBar.setValue(progressBar.getCurrent() + 1);
        printer.print("\r" + progressBar.buildLine());
    }

    // #endregion

    // #region Keyboard

    public String readString()
    {
        return readString("");
    }

    public String readString(String prompt)
    {
        print(prompt);
        String input = Keyboard.readString();
        return input;
    }

    public int readString(String prompt, String[] answers)
    {
        print(prompt);
        String input = Keyboard.readString();
        int answer = -1;

        for (int i = 0; i < answers.length; i++)
        {
            if (answers[i].toLowerCase().equals(input.toLowerCase()))
            {
                answer = i;
                break;
            }
        }

        if (answer == -1)
        {

            String error = "Invalid input. Please enter an allowed answer (";
            for (int i = 0; i < answers.length - 1; i++)
            {
                error += answers[i] + ", ";
            }
            error += answers[answers.length - 1] + ")";

            println(error);
            return readString(prompt, answers);
        }
        return answer;
    }

    public int readInt()
    {
        return readInt("", Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int readInt(String prompt)
    {
        return readInt(prompt, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int readInt(String prompt, int min, int max)
    {
        print(prompt);
        String input = Keyboard.readString();
        try
        {
            int result = Integer.parseInt(input);
            if (result < min || result > max)
            {
                println("Invalid input. Please enter a integer between " + min + " and " + max + ".");
                return readInt(prompt, min, max);
            } else
                return result;
        } catch (NumberFormatException e)
        {

            println("Invalid input. Please enter a valid integer.");
            return readInt(prompt, min, max);
        }
    }

    public double readDouble()
    {
        return readDouble("", Double.MIN_VALUE, Double.MAX_VALUE);
    }

    public double readDouble(String prompt)
    {
        return readDouble(prompt, Double.MIN_VALUE, Double.MAX_VALUE);
    }

    public double readDouble(String prompt, double min, double max)
    {
        print(prompt);
        String input = Keyboard.readString();
        try
        {
            double result = Double.parseDouble(input);
            if (result < min || result > max)
            {
                println("Invalid input. Please enter a double between " + min + " and " + max + ".");
                return readDouble(prompt, min, max);
            } else
                return result;
        } catch (NumberFormatException e)
        {

            println("Invalid input. Please enter a valid double. ('.' for decimal)");
            return readDouble(prompt, min, max);
        }
    }

    // #endregion

}
