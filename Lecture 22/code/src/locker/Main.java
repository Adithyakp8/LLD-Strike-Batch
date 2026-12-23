package locker;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicReference;

public class Main {

    public static void main(String[] args) {

        LockerStation station = new LockerStation("STATION-01");

        station.addLocker(new Locker("L1", LockerSize.LARGE));
        station.addLocker(new Locker("L2", LockerSize.MEDIUM));
        station.addLocker(new Locker("L3", LockerSize.SMALL));

        // A controllable clock lets us demonstrate expiration instantly.
        AtomicReference<Instant> clock = new AtomicReference<>(Instant.now());

        LockerSelectionStrategy strategy = new BestFitStrategy();

        LockerService lockerService = new LockerService(station, strategy, clock::get);

        Package package1 = new Package("P101", LockerSize.SMALL, "user1@example.com");
        Package package2 = new Package("P102", LockerSize.MEDIUM, "user2@example.com");

        System.out.println("\n--- Package Delivery ---");
        LockerAssignment assignment1 = lockerService.depositPackage(package1);
        LockerAssignment assignment2 = lockerService.depositPackage(package2);

        printAssignment(assignment1);
        printAssignment(assignment2);

        System.out.println("\n--- Invalid Pickup ---");
        lockerService.collectPackage("000000");

        System.out.println("\n--- Successful Pickup ---");
        lockerService.collectPackage(assignment1.getPickupCode());

        System.out.println("\n--- Reusing Pickup Code ---");
        lockerService.collectPackage(assignment1.getPickupCode());

        System.out.println("\n--- Simulating Expiration ---");
        clock.set(clock.get().plus(Duration.ofHours(73)));

        lockerService.processExpiredAssignments();
        lockerService.collectPackage(assignment2.getPickupCode());

        System.out.println(
            "Locker " + assignment2.getLocker().getLockerId() +
            " status: " + assignment2.getLocker().getStatus()
        );

        System.out.println("\n--- Returning Expired Package ---");
        lockerService.returnPackage(assignment2.getAssignmentId());

        System.out.println("\n--- Final Locker Status ---");
        for (Locker locker : station.getLockers()) {
            System.out.println(locker.getLockerId() + " : " + locker.getStatus());
        }
    }

    private static void printAssignment(LockerAssignment assignment) {
        System.out.println(
            "Package: " + assignment.getPackage().getPackageId() +
            " | Locker: " + assignment.getLocker().getLockerId() +
            " | Code: " + assignment.getPickupCode()
        );
    }
}
