package locker;

public class Locker {

    private final String lockerId;
    private final LockerSize size;
    private LockerStatus status;

    public Locker(String lockerId, LockerSize size) {
        this.lockerId = lockerId;
        this.size = size;
        this.status = LockerStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        return status == LockerStatus.AVAILABLE;
    }

    public boolean canFit(Package pkg) {
        return isAvailable() &&
               size.ordinal() >= pkg.getSize().ordinal();
    }

    void occupy() {
        if (!isAvailable()) {
            throw new IllegalStateException("Locker already occupied");
        }
        status = LockerStatus.OCCUPIED;
    }

    void release() {
        status = LockerStatus.AVAILABLE;
    }

    public String getLockerId() {
        return lockerId;
    }

    public LockerSize getSize() {
        return size;
    }

    public LockerStatus getStatus() {
        return status;
    }
}
