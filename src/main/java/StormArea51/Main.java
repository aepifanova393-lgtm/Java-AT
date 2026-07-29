package StormArea51;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main(String[] args) {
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

        SquadManager manager = new SquadManager();
        manager.demonstrateListCreations();


        ArrayList<String> squad = new ArrayList<>();
        squad.add("Brave Carl");
        squad.add("Coward Innokentiy");
        squad.add("Coward Archibald");


        manager.filterOutCowards(squad);
//        manager.filterRemoveIf(squad); - бонус через removeIf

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
    }
    }

