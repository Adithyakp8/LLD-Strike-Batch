package director;

public interface ComputerBuilder {

    ComputerBuilder setProcessor(String processor);

    ComputerBuilder setRam(int ram);

    ComputerBuilder setStorage(int storage);

    ComputerBuilder setGraphicsCard(String graphicsCard);

    Computer build();
}
