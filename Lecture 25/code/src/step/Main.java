package step;

public class Main {

    public static void main(String[] args) {
//
//        Computer gamingPC = Computer.builder()
//                .processor("i7")
//                .
//


        // Graphics card is optional.
        Computer officePC = Computer.builder()
                .processor("Intel Core i3")
                .ram(8)
                .storage(256)
                .build();

        //System.out.println(gamingPC);
        System.out.println(officePC);
    }
}
