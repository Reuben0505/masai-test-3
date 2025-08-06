public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog("Dog",4);
        dog.makeSound();
        dog.fetch();
        dog.sleep();
        System.out.println();

        Fish fish = new Fish("Fish",2);
        fish.makeSound();
        fish.sleep();
        fish.swim();
        System.out.println();

        Cat cat = new Cat("Cat",4);
        cat.makeSound();
        cat.sleep();
        cat.scratch();
        System.out.println();

        Bat bat = new Bat("Bat",0);
        bat.makeSound();
        bat.sleep();
        bat.fly();
        System.out.println();

        Ostrich ostrich = new Ostrich("Ostrich",2);
        ostrich.makeSound();
        ostrich.sleep();
        ostrich.fly();
        System.out.println();

        Parrot parrot = new Parrot("Parrot",2);
        parrot.makeSound();
        parrot.sleep();
        parrot.eat();
        parrot.fly();

    }
}