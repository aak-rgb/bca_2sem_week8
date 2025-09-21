package com.mycompany.mavenproject1;
class FRUIT{
    String color;
    String taste;
    Double price;
    
    void display(){
        System.out.println("The color of the friut is: "+ color);
        System.out.println("The taste of the fruit is: "+ taste);
        System.out.println("The price of the friut is: "+ price);
        System.out.println();
    }
}
public class q1 {
    
    public static void main(String[] args) {
        FRUIT f1= new FRUIT();
        f1.color="orange";
        f1.taste="sour";
        f1.price=10.0;
        f1.display();
        
        FRUIT f2= new FRUIT();
        f2.color="yellow";
        f2.taste="sweet";
        f2.price=5.0;
        f2.display();
        
        FRUIT f3= new FRUIT();
        f3.color="red";
        f3.taste="sweet and sour";
        f3.price=15.0;
        f3.display();
    }
}



