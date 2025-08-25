package mypac1;

class Car {
    String brand;
    String model;
    int year;
    double engineCapacity;

   
    Car(String brand, String model,int year, double engineCapacity) {  // Hint 1
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.engineCapacity = engineCapacity;
    }


    public void displaySpecifications() {
        System.out.println("Brand: " +brand );  // Hint 2
        System.out.println("Model: " + model );  // Hint 2
        System.out.println("Year: " +year);   // Hint 2
        System.out.println("Engine Capacity: " + engineCapacity+ " liters");  // Hint 2
        System.out.println("---------------------------");
    }
}
public class ShiftDemo{
    public static void main(String[] args) {
        
        Car car1 = new Car("Toyota", "Camry", 2021, 10);  // Hint 3
        Car car2 = new Car("Honda", "Civic", 2020, 15);  // Hint 3
        Car car3 = new Car("Ford", "Mustang", 2022,20);  // Hint 3

        
        System.out.println("Car 1 Specifications:");
        car1.displaySpecifications();  // Hint 3
        System.out.println("Car 2 Specifications:");
        car2.displaySpecifications();  // Hint 3
        System.out.println("Car 3 Specifications:");
        car3.displaySpecifications();  // Hint 3
    }
}

