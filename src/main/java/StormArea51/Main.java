package StormArea51;

import java.util.ArrayList;

public class Main {

    static void main(String[] args) {
        // часть 1
        ArrayList<Alien> aliens = new ArrayList<>();

        Alien alien1 = new Alien("Siegfried", "Aldebaran", 4);
        Alien alien2 = new Alien("Siegfried", "Aldebaran", 8);
        Alien alien3 = new Alien("Khristofor", "Alpha Centauri", 4);
        Alien alien4 = new Alien("Varfolomei", "Barsum", 4);
        Alien alien5 = new Alien("Mstislav", "Shelezyaka", 4);

        aliens.add(alien1);
        aliens.add(alien2);
        aliens.add(alien3);
        aliens.add(alien4);
        aliens.add(alien5);

//        System.out.println(aliens); - просто для наглядности

        for (int i = 0; i < aliens.size(); i++) {
            for (int j = i + 1; j < aliens.size(); j++) {
                if (aliens.get(i).equals(aliens.get(j))) {
                    System.out.println("Duplicate is found: \n" + aliens.get(i) + " " + aliens.get(j));
                }
                }
            }

        //часть 2
        SquadManager manager = new SquadManager();
        manager.demonstrateListCreations();

        //часть 3
        ArrayList<String> squad = new ArrayList<>();
        squad.add("Brave Carl");
        squad.add("Coward Innokentiy");
        squad.add("Coward Archibald");


        manager.filterOutCowards(squad);
//        manager.filterRemoveIf(squad); - бонус через removeIf

        //часть 4
        AssaultQueue queue = new AssaultQueue();
        queue.addRecruit("Batman");
        queue.addRecruit("Robin");
        queue.addRecruit("Aquaman");
        queue.addRecruit("Wonder Woman");
        queue.addRecruit("Flash");

        System.out.println("Recruit has been removed from the front of the queue: " + queue.retreatCoward());
        System.out.println("Recruit has been removed from the front of the queue: " + queue.retreatCoward());
        queue.addRecruit("Joker");
        queue.addRecruit("Harley Queen");
        queue.addRecruit("Penguin");

        System.out.println(queue);
        queue.printQueue();

        //часть 5
        ArrayList<Alien> capturedAliens = new ArrayList<>();
        Alien capturedAliens1 = new Alien("Gromozeka", "Shelezyka", 3);
        Alien capturedAliens2 = new Alien("Spock", "Vulcan", 9);
        Alien capturedAliens3 = new Alien("Alf", "Melmack", 2);

        capturedAliens.add(capturedAliens1);
        capturedAliens.add(capturedAliens2);
        capturedAliens.add(capturedAliens3);

        System.out.println(capturedAliens);

        MissionReport firstReport = new MissionReport("Storm Area 51", capturedAliens, 5);
        System.out.println("Report 1: " + firstReport);

        MissionReport secondReport = new MissionReport("Storm Area 51", capturedAliens, 5);
        System.out.println("Report 2: " + secondReport);

        System.out.println(firstReport == secondReport);
        System.out.println(firstReport.equals(secondReport));
    }
    }

