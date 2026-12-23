package locker;

import java.security.SecureRandom;
import java.util.Set;

public class PickupCodeGenerator {

    private final SecureRandom random = new SecureRandom();

    public String generateCode(Set<String> usedCodes) {
        if (usedCodes.size() >= 900000) {
            throw new IllegalStateException("No pickup codes available");
        }

        String code;
        do {
            code = String.valueOf(100000 + random.nextInt(900000));
        } while (usedCodes.contains(code));

        return code;
    }
}
