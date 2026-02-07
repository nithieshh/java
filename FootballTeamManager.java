package adonproject;

import java.util.ArrayList;
import java.util.Scanner;

public class FootballTeamManager {
    static ArrayList<Player> team = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Football Team Manager ---");
            System.out.println("1. Add Player");
            System.out.println("2. Remove Player");
            System.out.println("3. Update Player Position");
            System.out.println("4. View Team");
            System.out.println("5. Count Players");
            System.out.println("6. Search Player");
            System.out.println("7. Change Captain");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addPlayer();
                case 2 -> removePlayer();
                case 3 -> updatePosition();
                case 4 -> viewTeam();
                case 5 -> countPlayers();
                case 6 -> searchPlayer();
                case 7 -> changeCaptain();
                case 8 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 8);
    }

    static void addPlayer() {
        System.out.print("Enter player name: ");
        String name = sc.nextLine();
        System.out.print("Enter position: ");
        String position = sc.nextLine();

        team.add(new Player(name, position));
        System.out.println("Player added successfully.");
    }

    static void removePlayer() {
        System.out.print("Enter player name to remove: ");
        String name = sc.nextLine();

        for (Player p : team) {
            if (p.name.equalsIgnoreCase(name)) {
                team.remove(p);
                System.out.println("Player removed.");
                return;
            }
        }
        System.out.println("Player not found.");
    }

    static void updatePosition() {
        System.out.print("Enter player name: ");
        String name = sc.nextLine();

        for (Player p : team) {
            if (p.name.equalsIgnoreCase(name)) {
                System.out.print("Enter new position: ");
                p.position = sc.nextLine();
                System.out.println("Position updated.");
                return;
            }
        }
        System.out.println("Player not found.");
    }

    static void viewTeam() {
        if (team.isEmpty()) {
            System.out.println("No players in the team.");
            return;
        }

        for (Player p : team) {
            System.out.println(
                "Name: " + p.name +
                ", Position: " + p.position +
                (p.isCaptain ? " (Captain)" : "")
            );
        }
    }

    static void countPlayers() {
        System.out.println("Total players: " + team.size());
    }

    static void searchPlayer() {
        System.out.print("Enter player name to search: ");
        String name = sc.nextLine();

        for (Player p : team) {
            if (p.name.equalsIgnoreCase(name)) {
                System.out.println("Player found:");
                System.out.println("Name: " + p.name);
                System.out.println("Position: " + p.position);
                System.out.println("Captain: " + (p.isCaptain ? "Yes" : "No"));
                return;
            }
        }
        System.out.println("Player not found.");
    }

    static void changeCaptain() {
        System.out.print("Enter new captain name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Player p : team) {
            p.isCaptain = false;
            if (p.name.equalsIgnoreCase(name)) {
                p.isCaptain = true;
                found = true;
            }
        }

        if (found) {
            System.out.println("Captain changed successfully.");
        } else {
            System.out.println("Player not found.");
        }
    }
}
