public class PetMachine {

    private int water = 30;
    private boolean clean = true;
    private int shampoo = 10;

    private Pet pet;

    public void takeAShower(){
        if(this.pet == null){
            System.out.println("Coloque o pet na máquina para iniciar o banho.");
            return;
        }
        if (!this.clean) {
            System.out.println("A máquina está suja. Limpe antes de usar novamente.");
            return;
        }
        if(this.water >= 10 && this.clean){

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        this.clean = false;
        System.out.println("O pet " + this.pet.getName() + " está limpo.");

        } else {

            System.out.println("Agua insuficiente, Adicionar mais agua.");
        }

    }

    public void addWater() {
        if (water == 30) {
            System.out.println("Quantidade de água da máquina está no máximo.");
            return;
        }
        water += 2;
        System.out.println("Água adicionada: " + water + " litros. Total: " + this.water + " litros.");
    }
   public void addShampoo() {
        if (shampoo == 30) {
            System.out.println("Quantidade de Shampoo da máquina está no máximo.");
            return;
        }
        shampoo += 2;
        System.out.println("Shampoo adicionada: " + shampoo + " litros. Total: " + this.shampoo + " litros.");
    }

    public int getWater() {
        return water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public void setShampoo(int shampoo) {
        this.shampoo = shampoo;
    }

    public boolean hasPet(){
        return pet != null;
    }

    public void setPet(Pet pet) {
        if(!this.clean){
            System.out.println("A máquina não está limpa. Por favor, limpe a máquina antes de adicionar um pet.");
            return;
        }
       if(hasPet()){
           System.out.println("O pet " + this.pet.getName() + " está na máquina neste momento.");
       }

       this.pet = pet;
    }

    public void setClean(Pet pet) {
        this.clean = true;

        System.out.println("Pet " + this.clean + " adicionado à máquina.");
    }

    public void removePet(){
        this.clean = this.pet.isClean();
        System.out.println("O pet "+ this.pet.getName() +" está limpo.");
        this.pet = null;
    }

    public void wash(){
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;

        System.out.println("A máquina está limpa.");
    }

}
