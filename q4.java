
package com.mycompany.mavenproject4;
class FRUIT{
    String color;
    String taste;
    int price;
    
    FRUIT(String color, String taste, int price){
        this.color=color;
        this.taste=taste;
        this.price=price;
    }
    
    FRUIT(String color, String taste){
        this.color=color;
        this.taste=taste;
        this.price=0;
    }
    
    FRUIT(String color){
        this.color=color;
        this.taste="unknown";
        this.price=0;
    }
    
    FRUIT(){
        color="unknown";
        taste="unknown";
        price=0;
    }
    
    
    void display(){
        System.out.println("The color of the friut is: "+ color);
        System.out.println("The taste of the fruit is: "+ taste);
        System.out.println("The price of the friut is: "+ price);
        System.out.println();
    }
}
public class q4 {
    
    public static void main(String[] args) {
        FRUIT f1=new FRUIT("red", "sweet", 10);
        f1.display();
        
        FRUIT f2=new FRUIT("red", "sweet");
        f2.display();
        
        FRUIT f3=new FRUIT("red");
        f3.display();
        
        FRUIT f4=new FRUIT();
        f4.display();
        
    }
}
