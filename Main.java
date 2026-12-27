public class Main
{
    public static void main(String[] args)
    {
        Scoreboard scoreboard = new Scoreboard();
        scoreboard.process("Scoreboard.txt");
        scoreboard.printResults();
    }
}