public class Cat extends Animal{
    public Cat(){
        super();
    }
    public Cat(String name, int noOfLegs){
        super(name,noOfLegs);
    }
    @Override
    public void makeSound() {
        System.out.println(this.name + " is meowing" + " it has " + this.noOfLegs+ " legs");
    }
    public void scratch(){
        System.out.println("Beware the cat might scratch");
    }
}
