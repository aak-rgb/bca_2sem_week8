
package com.mycompany.mavenproject6;

class Car{
    private String model;
    private String color;
    private double price;
    
    void setDetails(String model, String color, double price){
        this.model=model;
        this.color=color;
        this.price=price;
    }
    
    String getDetails(){
        return ("The model is: "+ model + " The color is "+ color+" the price is "+price);
    }
    
    void display(){
        System.out.println("The model number is: "+model);
        System.out.println("The color is: "+color);
        System.out.println("The price is: "+ price);
        System.out.println();
    }
    
    Car(){
        this("unknown", "unknown", 0);
    }
    
    Car(String model){
        this(model,"unknown" ,0);
    }
    
    Car(String model, String color){
        this(model, color, 0);
    }
    
    Car(String model, String color, double price){
        this.model=model;
        this.color=color;
        this.price=price;
    }
    void setColor(String color){
        this.color=color;
    }
    void setPrice(double price){
        this.price=price;
    }
}
public class Q6 {

    public static void main(String[] args) {
        Car c1= new Car();
        c1.setDetails("lambo", "yellow", 15000000);
        System.out.println(c1.getDetails());
        
        
        Car c2= new Car("honda");
        c2.setColor("blue");
        c2.setPrice(1000000);
        System.out.println(c2.getDetails());
        
        Car c3= new Car("bulero", "red");
        c3.setPrice(69000000);
        c3.display();
    }
}
