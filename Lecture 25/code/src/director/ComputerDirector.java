package director;

public class ComputerDirector {

    private final ComputerBuilder builder;

    public ComputerDirector(ComputerBuilder builder) {
        this.builder = builder;
    }

    public Computer buildGamingPC() {
        return builder
                .setProcessor("Intel Core i7")
                .setRam(32)
                .setStorage(1000)
                .setGraphicsCard("NVIDIA RTX 5070")
                .build();
    }

    public Computer buildOfficePC() {
        return builder
                .setProcessor("Intel Core i3")
                .setRam(8)
                .setStorage(256)
                .setGraphicsCard("Integrated")
                .build();
    }

    public Computer buildDeveloperPC() {
        return builder
                .setProcessor("Intel Core i9")
                .setRam(32)
                .setStorage(1000)
                .setGraphicsCard("Integrated")
                .build();
    }
}
