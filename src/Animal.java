public abstract class Animal {
    String name;
    int noOfLegs;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNoOfLegs() {
        return noOfLegs;
    }

    public void setNoOfLegs(int noOfLegs) {
        this.noOfLegs = noOfLegs;
    }
    public Animal(){

    }

    public Animal(String name, int noOfLegs) {
        this.name = name;
        this.noOfLegs = noOfLegs;
    }

    public abstract void makeSound();

    public void sleep(){
        System.out.println(this.getName() + " is sleeping.");
    }
}
