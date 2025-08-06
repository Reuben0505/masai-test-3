public class Bat extends Animal{
    public Bat(){
        super();
    }
    public Bat(String name, int noOfLegs){
        super(name,noOfLegs);
    }
    @Override
    public void makeSound() {
        System.out.println(this.name + " Bat screeches " + " it has " + this.noOfLegs+ " legs");
    }
    public void fly(){
        System.out.println("The bat can fly");
    }
}
