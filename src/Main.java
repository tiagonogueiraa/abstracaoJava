import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    private final static PetMachine petMachine = new PetMachine();

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        var option = -1;
        do {
            System.out.println("### Escolha uma Opção ###");
            System.out.println("# 1 - Dar Banho no Pet");
            System.out.println("# 2 - Abastecer a máquina com água");
            System.out.println("# 3 - Abastecer a máquina com shampoo");
            System.out.println("# 4 - Verificar água da máquina");
            System.out.println("# 5 - Verificar shampoo da máquina");
            System.out.println("# 6 - Verificar Pet na máquina");
            System.out.println("# 7 - Colocar Pet na máquina");
            System.out.println("# 8 - Retirar Pet da máquina");
            System.out.println("# 9 - Limpar a máquina");
            System.out.println("# 0 - Sair");

            option = scanner.nextInt();

            switch (option){
                case 1 -> petMachine.takeAShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIhHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> petMachine.removePet();
                case 9 -> petMachine.wash();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida");
            }

        } while(option != 0);

    }

    private static void verifyShampoo() {
        var amount = petMachine.getShampoo();
        System.out.println("Quantidade de shampoo na máquina: " + amount + " litros.");
    }

    public static void verifyWater() {
        var amount = petMachine.getWater();
        System.out.println("Quantidade de água na máquina: " + amount + " litros.");
    }

    public static void setPetInPetMachine(){
        var name = "";
        while(name == null || name.isEmpty()){
            System.out.println("Informe o nome do Pet:");
//          System.out.println("Nome inválido. Por favor, informe um nome válido para o Pet:");
            name = scanner.next();
        }
//        name = scanner.next();
        var pet = new Pet(name);

        petMachine.setPet(pet);
        System.out.println("Pet " + pet.getName() + " adicionado à máquina.");


    }

    public static void checkIhHasPetInMachine(){
//        var pet = new Pet(name);
        if(petMachine.hasPet()){
            System.out.println("O Pet está na máquina.");
        } else {
            System.out.println("Não há Pet na máquina.");
        }
    }

    public static void setWater() {
        System.out.println("Adicionando água na máquina: " + petMachine.getWater() + " litros.");
        petMachine.addWater();
        System.out.println("Nível de água na máquina: " + petMachine.getWater() + " litros.");
    }

    public static void setShampoo() {
        System.out.println("Adicionando shampoo na máquina: " + petMachine.getShampoo() + " litros.");
        petMachine.addShampoo();
        System.out.println("Nível de shampoo na máquina: " + petMachine.getShampoo() + " litros.");
    }



}