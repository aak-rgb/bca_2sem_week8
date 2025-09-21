
package com.mycompany.mavenproject3;

import java.util.Scanner;

class FRUIT{
    String color;
    String taste;
    int price;
    
    FRUIT(String color, String taste, int price){
        this.color=color;
        this.taste=taste;
        this.price=price;
    }
    
    void display(){
        System.out.println("The color of the friut is: "+ color);
        System.out.println("The taste of the fruit is: "+ taste);
        System.out.println("The price of the friut is: "+ price);
        System.out.println();
    }
}
public class q3 {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        System.out.println("ENTER DETAILS: ");
        
        System.out.println("enter color: ");
        String c=sc.next();
        
        System.out.println("enter taste: ");
        String t=sc.next();
        
        System.out.println("enter price: ");
        int p=sc.nextInt();
        
                
        FRUIT f=new FRUIT(c, t, p);
        
        f.display();
        
    }
}
