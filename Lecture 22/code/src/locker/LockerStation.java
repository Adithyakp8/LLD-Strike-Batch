package locker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LockerStation {

    private final String stationId;
    private final List<Locker> lockers;

    public LockerStation(String stationId) {
        this.stationId = stationId;
        this.lockers = new ArrayList<>();
    }

    public void addLocker(Locker locker) {
        for (Locker existing : lockers) {
            if (existing.getLockerId().equals(locker.getLockerId())) {
                throw new IllegalArgumentException("Duplicate locker ID");
            }
        }
        lockers.add(locker);
    }

    public List<Locker> getLockers() {
        return Collections.unmodifiableList(lockers);
    }

    public String getStationId() {
        return stationId;
    }
}
