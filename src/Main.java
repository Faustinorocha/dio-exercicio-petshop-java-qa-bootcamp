import java.util.Scanner;

public class Main {

    public final static Scanner scan = new Scanner(System.in);
    public final static MaquinaPet maquinaPet = new MaquinaPet();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcao = 0;
        do {
            menu();
            opcao = scan.nextInt();

            switch (opcao) {
                case 1 -> maquinaPet.banho();
                case 2 -> colocarAgua();
                case 3 -> colocarShampoo();
                case 4 -> verificarAgua();
                case 5 -> verificarShampoo();
                case 6 -> verificarSeTemPetNaMaquina();
                case 7 -> inserirPetMaquina();
                case 8 -> maquinaPet.removePet();
                case 9 -> maquinaPet.lavarMaquina();
                case 0 -> System.exit(0);
                default -> System.out.println("Opoção inválida");


            }
        } while (true);
    }

    private static void verificarSeTemPetNaMaquina() {
        boolean temPet = maquinaPet.temPet();
        System.out.println(temPet ? "Tem pet na máquina" : "não tem pet na máquina");
    }

    public static void verificarShampoo() {
        int quantidade = maquinaPet.getShampoo();
        System.out.println("A máquina está no momento com " + quantidade + " litro(s) de shampoo");
    }

    public static void verificarAgua() {
        int quantidade = maquinaPet.getAgua();
        System.out.println("A máquina está no momento com " + quantidade + " litro(s) de água");
    }

    public static void colocarAgua() {
        System.out.println("Tentando colocar água na máquina");
        maquinaPet.addAgua();
        System.out.println("Colocando...");
        System.out.println("Foi colocado 5L de água, total máquina " + maquinaPet.getAgua() + "L");
    }

    public static void colocarShampoo() {
        System.out.println("Tentando colocar shampoo na máquina");
        maquinaPet.addShampoo();
        System.out.println("Colocando...");
        System.out.println("Foi colocado 2L de água, total máquina " + maquinaPet.getShampoo() + "L");
    }

    public static void inserirPetMaquina() {
        String nome = "";
        while (nome == null || nome.isEmpty() && !maquinaPet.temPet()) {
            System.out.println("Informe o nome do pet");
            nome = scan.nextLine();
        }
        Pet pet = new Pet(nome);
        maquinaPet.setPet(pet);
    }


    public static void menu() {
        String menu = """
                =======Escolha uma das opçãoes=======
                1 - Dar banho no pet
                2 - Abastecer a máquina com água
                3 - Abastecer a máquina com shampoo
                4 - Verificar água da páquina
                5 - Verficar shampoo da máquina
                6 - Verificadr se tem pet no nanho
                7 - Colocar pet na máquina
                8 - Retirar pet da máquina
                9 - Limpar a máquina
                0 - Sair
                """;
        System.out.print(menu);
    }
}
