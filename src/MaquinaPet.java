public class MaquinaPet {

    private boolean limpo = true;

    private int agua = 30;

    private int shampoo = 10;

    private Pet pet;


    public void banho() {
        if (this.pet == null) {
            System.out.println("Primeiro coloque o pet na máquina para íniciar o banho");
            return;
        }else if(this.agua < 10){
            System.out.println("Água insuficiente tem " + this.getAgua() + "L para a lavagem e precisa de 10L");
            System.out.println("Abasteça o reservatório de água");
        } else if (this.shampoo < 2) {
            System.out.println("Shampoo insuficiente tem " + this.getShampoo() + "L  para lavagem e precisa de 2L");
            System.out.println("Abasteça o reservatório de água");
        } else {
            this.agua -= 10;
            this.shampoo -= 2;
            pet.setLimpo(true);
            System.out.println("O pet " + pet.getNome() + " Está limpo");
            System.out.println("Pode retirar da máquina");
        }
    }

    public void addAgua() {
        if (this.agua == 30) {
            System.out.println("A capacidade de água da máquina está no máximo");
            return;
        }
        System.out.println("Colocando...");
        this.agua += 5;
        System.out.println("Foi colocado 5L de água, total máquina " + this.agua + "L");
    }

    public void addShampoo() {
        if (this.shampoo == 10) {
            System.out.println("A capacidade do shampoo da máquina está no máximo");
            return;
        }
        System.out.println("Colocando...");
        this.shampoo += 2;
        System.out.println("Foi colocado 2L de água, total máquina " + this.shampoo + "L");
    }

    public int getAgua() {
        return this.agua;
    }

    public int getShampoo() {
        return this.shampoo;
    }

    public boolean temPet() {
        return this.pet != null;
    }

    public void setPet(Pet pet) {
        if (!this.limpo) {
            System.out.println("A máquina está suja, para colocar o pet é necessário limpa-la");
            return;
        } else if (temPet()) {
            System.out.println("O pet " + this.pet.getNome() + " já está na máquina nesse momento");
            return;
        } else {

            System.out.println("O pet " + pet.getNome() + " foi colocado na máquina");
            this.pet = pet;
        }
    }

    public void removePet() {

        if (this.pet != null){
            this.limpo = this.pet.estaLimpo();
            System.out.println("O pet " + this.pet.getNome() + " foi tirado da máquina");
            this.pet = null;
        } else {
            System.out.println("Não tem pet na máquina");
        }
    }

    public void lavarMaquina() {
        this.agua -= 10;
        this.shampoo -= 2;
        this.limpo = true;
        System.out.println("A maquina está limpa");
    }

}
