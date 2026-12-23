package locker;

import java.time.Duration;
import java.time.Instant;

public class LockerAssignment {

    private final String assignmentId;
    private final Package pkg;
    private final Locker locker;
    private final String pickupCode;
    private final Instant assignedAt;
    private final Instant expiresAt;

    private AssignmentStatus status;

    public LockerAssignment(String assignmentId, Package pkg,
                            Locker locker, String pickupCode,
                            Instant assignedAt) {
        this.assignmentId = assignmentId;
        this.pkg = pkg;
        this.locker = locker;
        this.pickupCode = pickupCode;
        this.assignedAt = assignedAt;
        this.expiresAt = assignedAt.plus(Duration.ofHours(72));
        this.status = AssignmentStatus.ACTIVE;
    }

    boolean expireIfDue(Instant now) {
        if (status == AssignmentStatus.ACTIVE &&
            !now.isBefore(expiresAt)) {
            status = AssignmentStatus.EXPIRED;
            return true;
        }
        return false;
    }

    void markCollected() {
        if (status != AssignmentStatus.ACTIVE) {
            throw new IllegalStateException("Assignment is not active");
        }
        status = AssignmentStatus.COLLECTED;
    }

    void markReturned() {
        if (status != AssignmentStatus.EXPIRED) {
            throw new IllegalStateException("Assignment is not expired");
        }
        status = AssignmentStatus.RETURNED;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public Package getPackage() {
        return pkg;
    }

    public Locker getLocker() {
        return locker;
    }

    public String getPickupCode() {
        return pickupCode;
    }

    public Instant getAssignedAt() {
        return assignedAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public AssignmentStatus getStatus() {
        return status;
    }
}
