package StormArea51;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SquadManager {

    public void demonstrateListCreations() {
        ArrayList<String> mainSquad = new ArrayList<>();

        mainSquad.add("Mike Wasovsky");
        mainSquad.add("John mcLane");
        mainSquad.add("Max Rockatansky");
        mainSquad.add("T-800");

        List<String> supportSquad = Arrays.asList("Jackie Chan", "Chuck Norris", "Jean-Claude Van Damme");

        List<String> eliteSquad = List.of("Dolph Lundgren", "Bruce Willis");

        try {
            mainSquad.add("Batman");
            System.out.println("Main squad member added.");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }
        try {
            mainSquad.remove("Batman");
            System.out.println("Main squad member removed.");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }

        try {
            supportSquad.add("Batman");
            System.out.println("Support squad member added.");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }
        try {
            supportSquad.remove("Jackie Chan");
            System.out.println("Support squad member removed.");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }

        try {
            eliteSquad.add("Batman");
            System.out.println("An elite squad member has been added.");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }
        try {
            eliteSquad.remove("Batman");
            System.out.println("Elite squad member removed");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
    }


    }
}
