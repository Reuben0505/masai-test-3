public class Dog extends Animal{
    public  Dog(){
        super();
    }
    public Dog(String name, int noOfLegs){
        super(name,noOfLegs);
    }
    @Override
    public void makeSound() {
        System.out.println(this.name + " is Barking woof woof " + " it has " + this.noOfLegs+ " legs");
    }
    public void fetch(){
        System.out.println("Dogs love to fetch");
    }
}
