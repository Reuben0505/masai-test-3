public class Fish extends Animal{
    public Fish(){
        super();
    }
    public Fish(String name, int noOfLegs){
        super(name,noOfLegs);
    }
    @Override
    public void makeSound() {
        System.out.println(this.name + " is Bubbling" + " it has " + this.noOfLegs+ " legs");
    }
    public void swim(){
        System.out.println("The Fish is known swimming");
    }
}
