package director;

public class Computer {

    private final String processor;
    private final int ram;
    private final int storage;
    private final String graphicsCard;

    Computer(String processor, int ram, int storage, String graphicsCard) {
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.graphicsCard = graphicsCard;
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
