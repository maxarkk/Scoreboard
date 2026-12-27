import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Scoreboard
{
    private String[] teams = {"Red", "Orange", "Yellow", "Green", "Blue", "Indigo", "Violet"};
    private int[] wins = new int[7];
    private int ties;

    public void process(String fileName)
    {
        try
        {
            Scanner file = new Scanner(new File(fileName));

            while (file.hasNextLine())
            {
                Scanner line = new Scanner(file.nextLine());
                int first = index(line.next());
                int second = index(line.next());
                int firstScore = 0;
                int secondScore = 0;
                int turn = 0;

                while (line.hasNextInt())
                {
                    int points = line.nextInt();
                    if (points == 0)
                        turn = 1 - turn;
                    else if (turn == 0)
                        firstScore += points;
                    else
                        secondScore += points;
                }

                if (firstScore > secondScore)
                    wins[first]++;
                else if (secondScore > firstScore)
                    wins[second]++;
                else
                    ties++;

                line.close();
            }

            file.close();
        }
        catch (FileNotFoundException error)
        {
            System.out.println("File not found: " + fileName);
        }
    }

    private int index(String name)
    {
        for (int i = 0; i < teams.length; i++)
            if (teams[i].equals(name))
                return i;
        return -1;
    }

    public void printResults()
    {
        int winner = 0;

        for (int i = 1; i < wins.length; i++)
            if (wins[i] > wins[winner])
                winner = i;

        System.out.println(teams[winner] + " " + wins[winner]);
        System.out.println(ties);
    }
}
