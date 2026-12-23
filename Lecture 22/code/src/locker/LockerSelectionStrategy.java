package locker;

import java.util.List;

public interface LockerSelectionStrategy {
    Locker selectLocker(List<Locker> lockers, Package pkg);
}
