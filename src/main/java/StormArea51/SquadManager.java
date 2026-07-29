package StormArea51;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class SquadManager {

    public void demonstrateListCreations() {
        ArrayList<String> mainSquad = new ArrayList<>();

        mainSquad.add("Mike Wasovsky");
        mainSquad.add("John McClane");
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
            eliteSquad.remove("Bruce Willis");
            System.out.println("Elite squad member removed");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }
    }

    public void filterOutCowards(List<String> squad) {
        System.out.println(squad);
        Iterator<String> iterator = squad.iterator();
            while (iterator.hasNext()) {
                String name = iterator.next();
                if (name.startsWith("Coward")) {
                    iterator.remove();
                }
        }
        System.out.println(squad);

    }

    public void filterRemoveIf (List<String> squad) {
        System.out.println(squad);
        squad.removeIf(name -> name.startsWith("Coward"));
        System.out.println(squad);
    }
}
