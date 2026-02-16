package lab3;

public class Task3 {
    static class Player {
        String name;
        String position;
        int number;
        boolean isInjured;

        // Default constructor
        public Player() {
            this.name = "Unknown";
            this.position = "Unknown";
            this.number = 0;
            this.isInjured = false;
        }

        // Parameterized constructor
        public Player(String name, String position, int number, boolean isInjured) {
            this.name = name;
            this.position = position;
            this.number = number;
            this.isInjured = isInjured;
        }

        public String getPlayerData() {
            return "Player: " + number + " " + name + ", Position: "
                    + position + ", Injured: " + isInjured;
        }
    }

    // ===== Club Class =====
    static class Club {
        String name;
        Player[] players;

        // Default constructor
        public Club() {
            this.name = "Unknown Club";
            this.players = new Player[0];
        }

        // Parameterized constructor
        public Club(String name, Player[] players) {
            this.name = name;
            this.players = players;
        }

        public void printClubData() {
            System.out.println("Club: " + name);
            for (Player player : players) {
                System.out.println(player.getPlayerData());
            }
        }

        public void printSquad() {
            System.out.println("Squad (not injured players):");
            for (Player player : players) {
                if (!player.isInjured) {
                    System.out.println(player.number + " "
                            + player.name + " "
                            + player.position);
                }
            }
        }
    }

    // ===== Main method =====
    public static void main(String[] args) {

        Player[] teamPlayers = {
                new Player("Neuer", "GK", 1, false),
                new Player("Carvajal", "RB", 2, false),
                new Player("Ramos", "CDF", 4, false),
                new Player("Kante", "CB", 6, false),
                new Player("Griezmann", "FWD", 7, false),
                new Player("Pedri", "CM", 8, true) // injured
        };

        Club club = new Club("Champions FC", teamPlayers);

        club.printClubData();

        System.out.println("------------");

        club.printSquad();
    }
}
