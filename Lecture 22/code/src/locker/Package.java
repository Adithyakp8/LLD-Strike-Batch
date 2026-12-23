package locker;

public class Package {

    private final String packageId;
    private final LockerSize size;
    private final String recipientEmail;

    public Package(String packageId, LockerSize size, String recipientEmail) {
        this.packageId = packageId;
        this.size = size;
        this.recipientEmail = recipientEmail;
    }

    public String getPackageId() {
        return packageId;
    }

    public LockerSize getSize() {
        return size;
    }

    public String getRecipientEmail() {
        return recipientEmail;
    }
}
