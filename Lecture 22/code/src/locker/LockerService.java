package locker;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class LockerService {

    private final LockerStation station;
    private final LockerSelectionStrategy strategy;
    private final PickupCodeGenerator codeGenerator;

    private final Map<String, LockerAssignment> assignmentsById;
    private final Map<String, LockerAssignment> assignmentsByCode;

    private final Supplier<Instant> timeProvider;

    public LockerService(LockerStation station, LockerSelectionStrategy strategy) {
        this(station, strategy, Instant::now);
    }

    public LockerService(LockerStation station, LockerSelectionStrategy strategy,
                         Supplier<Instant> timeProvider) {
        this.station = station;
        this.strategy = strategy;
        this.timeProvider = timeProvider;
        this.codeGenerator = new PickupCodeGenerator();
        this.assignmentsById = new HashMap<>();
        this.assignmentsByCode = new HashMap<>();
    }

    // Deposit a package and create a pickup code.
    public synchronized LockerAssignment depositPackage(Package pkg) {

        // Prevent duplicate ongoing assignments.
        for (LockerAssignment assignment : assignmentsById.values()) {
            if (assignment.getPackage().getPackageId().equals(pkg.getPackageId()) &&
                (assignment.getStatus() == AssignmentStatus.ACTIVE ||
                 assignment.getStatus() == AssignmentStatus.EXPIRED)) {
                throw new IllegalStateException("Package is already assigned");
            }
        }

        Locker locker = strategy.selectLocker(station.getLockers(), pkg);

        if (locker == null) {
            throw new IllegalStateException("No suitable locker available");
        }

        String code = codeGenerator.generateCode(assignmentsByCode.keySet());
        String assignmentId = "A" + (assignmentsById.size() + 1);

        LockerAssignment assignment = new LockerAssignment(
                assignmentId, pkg, locker, code, timeProvider.get()
        );

        locker.occupy();

        // Store two references to the same assignment object.
        assignmentsById.put(assignmentId, assignment);
        assignmentsByCode.put(code, assignment);

        return assignment;
    }

    // Collect a package using its pickup code.
    public synchronized boolean collectPackage(String pickupCode) {
        LockerAssignment assignment = assignmentsByCode.get(pickupCode);

        if (assignment == null) {
            System.out.println("Invalid pickup code");
            return false;
        }

        // Validate expiration even if the background job has not run.
        assignment.expireIfDue(timeProvider.get());

        if (assignment.getStatus() == AssignmentStatus.EXPIRED) {
            System.out.println("Pickup code has expired");
            return false;
        }

        if (assignment.getStatus() != AssignmentStatus.ACTIVE) {
            System.out.println("Pickup code is no longer valid");
            return false;
        }

        Locker locker = assignment.getLocker();

        // Simulate opening the locker and successful physical removal.
        System.out.println("Opening locker: " + locker.getLockerId());
        assignment.markCollected();
        locker.release();

        System.out.println("Package collected successfully");
        return true;
    }

    // Expiration invalidates pickup, but does not free the occupied locker.
    public synchronized int processExpiredAssignments() {
        Instant now = timeProvider.get();
        int expiredCount = 0;

        for (LockerAssignment assignment : assignmentsById.values()) {
            if (assignment.expireIfDue(now)) {
                expiredCount++;
                System.out.println("Assignment expired: " + assignment.getAssignmentId());
            }
        }

        return expiredCount;
    }

    // Assumes an authorized delivery agent;
    public synchronized boolean returnPackage(String assignmentId) {
        LockerAssignment assignment = assignmentsById.get(assignmentId);

        if (assignment == null) {
            System.out.println("Invalid assignment ID");
            return false;
        }

        assignment.expireIfDue(timeProvider.get());

        if (assignment.getStatus() != AssignmentStatus.EXPIRED) {
            System.out.println("Package is not eligible for return");
            return false;
        }

        Locker locker = assignment.getLocker();

        // Simulate successful removal by the delivery agent.
        System.out.println("Agent retrieving package from " + locker.getLockerId());
        assignment.markReturned();
        locker.release();

        System.out.println("Package retrieved for return");
        return true;
    }
}
