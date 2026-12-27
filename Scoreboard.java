import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Scoreboard
{
    private String[] teams = {"Red", "Orange", "Yellow", "Green", "Blue", "Indigo", "Violet"};
    private int[] wins;
    private int ties;

    public Scoreboard()
    {
        wins = new int[teams.length];
        ties = 0;
    }

    public void process(String fileName)
    {
        try
        {
            Scanner file = new Scanner(new File(fileName));

            while (file.hasNextLine())
            {
                String line = file.nextLine();
                if (line.length() > 0)
                {
                    processCompetition(line);
                }
            }

            file.close();
        }
        catch (FileNotFoundException error)
        {
            System.out.println("File not found: " + fileName);
        }
    }

    private void processCompetition(String line)
    {
        Scanner input = new Scanner(line);
        String firstTeam = input.next();
        String secondTeam = input.next();

        int firstIndex = teamIndex(firstTeam);
        int secondIndex = teamIndex(secondTeam);
        int firstScore = 0;
        int secondScore = 0;
        int currentTeam = 0;

        while (input.hasNextInt())
        {
            int points = input.nextInt();

            if (points == 0)
            {
                if (currentTeam == 0)
                {
                    currentTeam = 1;
                }
                else
                {
                    currentTeam = 0;
                }
            }
            else if (currentTeam == 0)
            {
                firstScore += points;
            }
            else
            {
                secondScore += points;
            }
        }

        input.close();

        if (firstScore > secondScore)
        {
            wins[firstIndex]++;
        }
        else if (secondScore > firstScore)
        {
            wins[secondIndex]++;
        }
        else
        {
            ties++;
        }
    }

    private int teamIndex(String teamName)
    {
        for (int i = 0; i < teams.length; i++)
        {
            if (teams[i].equals(teamName))
            {
                return i;
            }
        }
        return -1;
    }

    public void printResults()
    {
        int mostWins = wins[0];
        int winningTeam = 0;

        for (int i = 1; i < wins.length; i++)
        {
            if (wins[i] > mostWins)
            {
                mostWins = wins[i];
                winningTeam = i;
            }
        }

        System.out.println(teams[winningTeam] + " " + mostWins);
        System.out.println(ties);
    }
}
