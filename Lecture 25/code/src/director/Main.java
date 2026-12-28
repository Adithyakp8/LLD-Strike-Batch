package director;

public class Main {

    public static void main(String[] args) {

        ComputerBuilder builder = new StandardComputerBuilder();
        ComputerDirector director = new ComputerDirector(builder);

        Computer gamingPC = director.buildGamingPC();
        Computer officePC = director.buildOfficePC();
        Computer developerPC = director.buildDeveloperPC();

        System.out.println(gamingPC);
        System.out.println(officePC);
        System.out.println(developerPC);

        // Custom configuration without using the Director
        Computer customPC = new StandardComputerBuilder()
                .setProcessor("Intel Core i9")
                .setRam(64)
                .setStorage(2000)
                .setGraphicsCard("NVIDIA RTX 5070")
                .build();

        System.out.println(customPC);
    }
}
