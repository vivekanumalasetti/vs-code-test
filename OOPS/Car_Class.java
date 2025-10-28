package OOPS;
import java.util.*;

public class Car_Class {
    public static void main(String[] args){
        Car c1 = new Car();

        c1.display();

        Car.Engine e1 = c1.new Engine();

        e1.startEngine();

    }
    
}

class Car{
    void display(){
        System.out.println("Display the car");
    }

    class Engine{
        void startEngine(){
            System.out.println("Start the Car engine");
        }
    }
}
