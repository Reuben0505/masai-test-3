public class Ostrich extends Bird{
    public Ostrich(){
        super();
    }
    public Ostrich(String name, int noOfLegs){
        super(name,noOfLegs);
    }
    @Override
    public void makeSound() {
        System.out.println(this.name + " is Booming" + " it has " + this.noOfLegs+ " legs");
    }
    public void run(){
        System.out.println("The ostrich is the fastest bird which cant fly");
    }

    @Override
    public void fly() {
        System.out.println("The ostrich doesn't fly");
    }
}
