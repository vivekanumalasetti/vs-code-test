package OOPS;

public class Animal {
    void showType() {
        System.out.println("I am an animal.");
    }
}

interface Herbivore {
    String eat = "only eats Veg";
}

interface Carnivore {
    String eat = "Only eats Non-veg";
}

class Bear extends Animal implements Herbivore, Carnivore {
    
    void bearDiet() {
        System.out.println("Bear is an Omnivore.");
        System.out.println("As Herbivore: " + Herbivore.eat);
        System.out.println("As Carnivore: " + Carnivore.eat);
    }
}

class Main {
    public static void main(String[] args) {
        Bear b = new Bear();
        b.showType();        
        b.bearDiet();     
    }
}

