import java.util.Arrays;

public class Game2 {

    public static void rankPlayers(String[] players, int[] scores) {

        Integer[] index = new Integer[players.length];

        for (int i = 0; i < players.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, (a, b) -> {
            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }
            return players[a].compareToIgnoreCase(players[b]);
        });

        for (int i : index) {
            System.out.println(players[i] + " - " + scores[i]);
        }
    }

    public static void main(String[] args) {

        String[] players = {"Abi", "John", "Kumar", "abi"};
        int[] scores = {90, 100, 90, 90};

        rankPlayers(players, scores);
    }
}