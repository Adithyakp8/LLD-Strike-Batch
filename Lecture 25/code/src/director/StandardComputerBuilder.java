package director;

public class StandardComputerBuilder implements ComputerBuilder {

    private String processor;
    private int ram;
    private int storage;
    private String graphicsCard = "Integrated";

    @Override
    public ComputerBuilder setProcessor(String processor) {
        this.processor = processor;
        return this;
    }

    @Override
    public ComputerBuilder setRam(int ram) {
        this.ram = ram;
        return this;
    }

    @Override
    public ComputerBuilder setStorage(int storage) {
        this.storage = storage;
        return this;
    }

    @Override
    public ComputerBuilder setGraphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
        return this;
    }

    @Override
    public Computer build() {
        if (processor == null || processor.trim().isEmpty()
                || ram <= 0 || storage <= 0) {
            throw new IllegalStateException("Invalid computer configuration");
        }

        Computer computer = new Computer(
                processor, ram, storage, graphicsCard
        );

        reset();
        return computer;
    }

    private void reset() {
        processor = null;
        ram = 0;
        storage = 0;
        graphicsCard = "Integrated";
    }
}
