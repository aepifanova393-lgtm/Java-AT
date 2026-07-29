package StormArea51;

import java.util.List;
import java.util.Objects;

public class MissionReport {

    private String missionName;
    private List<Alien> capturedAliens;
    private int squadSize;


    public MissionReport(String missionName, List<Alien> capturedAliens, int squadSize) {
        this.missionName = missionName;
        this.capturedAliens = capturedAliens;
        this.squadSize = squadSize;
    }

    @Override
    public String toString() {
        return "Mission: " + missionName +
                "\n" + "Aliens captured: " + capturedAliens.size() +
                "\n" + "Squad size: " + squadSize;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MissionReport report = (MissionReport) o;
        return Objects.equals(missionName, report.missionName)
                && Objects.equals(capturedAliens, report.capturedAliens)
                && squadSize == report.squadSize;
    }
}
