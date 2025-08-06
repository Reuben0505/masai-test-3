public class Parrot extends Bird{
    public Parrot(){
        super();
    }
    public Parrot(String name, int noOfLegs){
        super(name,noOfLegs);
    }
    @Override
    public void makeSound() {
        System.out.println(this.name + " is copying the person " + " it has " + this.noOfLegs+ " legs");
    }

    @Override
    public void fly() {
        System.out.println("The parrot can fly");
    }
    public void eat(){
        System.out.println("The parrot loves to eat guavas");
    }
}
