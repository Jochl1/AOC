package helpers;
public class AppManager 
{
    public void loadYear(int year)
    {
        switch (year) {
            case 2025:
                aoc2025.App.main(null);
                break;
            case 2024:
                aoc2024.App.main(null);
                break;
        }
    }
}
