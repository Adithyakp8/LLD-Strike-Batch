package locker;

import java.util.List;

public class BestFitStrategy implements LockerSelectionStrategy {

    @Override
    public Locker selectLocker(List<Locker> lockers, Package pkg) {
        Locker bestLocker = null;

        for (Locker locker : lockers) {
            if (!locker.canFit(pkg)) {
                continue;
            }

            if (bestLocker == null || locker.getSize().ordinal() < bestLocker.getSize().ordinal()) {
                bestLocker = locker;
            }
        }

        return bestLocker;
    }
}
