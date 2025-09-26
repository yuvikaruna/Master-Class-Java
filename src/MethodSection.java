public class MethodSection {
    public static void main(String[] args) {
        int highScorePosition = calculateHighScorePosition(1500);
        displayHighScorePosition("A", highScorePosition);

        highScorePosition = calculateHighScorePosition(999);
        displayHighScorePosition("B", highScorePosition);

        highScorePosition = calculateHighScorePosition(499);
        displayHighScorePosition("C", highScorePosition);

        highScorePosition = calculateHighScorePosition(99);
        displayHighScorePosition("D", highScorePosition);

        highScorePosition = calculateHighScorePosition(-1000);
        displayHighScorePosition("E", highScorePosition);


    }


    public static void displayHighScorePosition(String playerName,int position) {
        System.out.println(playerName + " managed to get into position "+ position+ " on the high score list");
    }

    public static int calculateHighScorePosition(int score) {
        if (score >= 1000) {
            return 1;
        } else if (score >= 500) {
            return 2;
        } else if (score >= 100) {
            return 3;
        }

            return 4;
        }
}
