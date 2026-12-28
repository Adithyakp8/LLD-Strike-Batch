package step;

public class Computer {

    private final String processor;
    private final int ram;
    private final int storage;
    private final String graphicsCard;

    private Computer(Builder builder) {
        this.processor = builder.processor;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }

    // Step 1: Processor is mandatory
    public interface ProcessorStep {
        RamStep processor(String processor);
    }

    // Step 2: RAM is mandatory
    public interface RamStep {
        StorageStep ram(int ram);
    }

    // Step 3: Storage is mandatory
    public interface StorageStep {
        OptionalStep storage(int storage);
    }

    // Optional configuration and final construction
    public interface OptionalStep {

        OptionalStep graphicsCard(String graphicsCard);

        Computer build();
    }

    // The client can initially access only ProcessorStep.
    public static ProcessorStep builder() {
        return new Builder();
    }

    // The same builder object is returned through different interface types.
    private static class Builder implements
            ProcessorStep,
            RamStep,
            StorageStep,
            OptionalStep {

        private String processor;
        private int ram;
        private int storage;
        private String graphicsCard = "Integrated";

        @Override
        public RamStep processor(String processor) {
            if (processor == null || processor.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid processor");
            }

            this.processor = processor;
            return this;
        }

        @Override
        public StorageStep ram(int ram) {
            if (ram <= 0) {
                throw new IllegalArgumentException("Invalid RAM");
            }

            this.ram = ram;
            return this;
        }

        @Override
        public OptionalStep storage(int storage) {
            if (storage <= 0) {
                throw new IllegalArgumentException("Invalid storage");
            }

            this.storage = storage;
            return this;
        }

        @Override
        public OptionalStep graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        @Override
        public Computer build() {
            // Defensive validation in case a caller bypasses the staged API
            // with an explicit cast.
            if (processor == null || ram <= 0 || storage <= 0) {
                throw new IllegalStateException("Mandatory components are missing");
            }
            return new Computer(this);
        }
    }

    @Override
    public String toString() {
        return "Computer{" +
                "processor='" + processor + '\'' +
                ", ram=" + ram + " GB" +
                ", storage=" + storage + " GB" +
                ", graphicsCard='" + graphicsCard + '\'' +
                '}';
    }
}
