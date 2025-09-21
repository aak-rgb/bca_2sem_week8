
package com.mycompany.mavenproject2;

import java.util.Scanner;

class FRUIT{
    String color;
    String taste;
    int price;
    
    void setDetails(String c, String t, int p){
        color=c;
        taste=t;
        price=p;
    }
    
    void display(){
        System.out.println("The color of the friut is: "+ color);
        System.out.println("The taste of the fruit is: "+ taste);
        System.out.println("The price of the friut is: "+ price);
        System.out.println();
    }
}
public class q2 {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        FRUIT f=new FRUIT();
        System.out.println("ENTER DETAILS: ");
        
        System.out.println("enter color: ");
        String c=sc.next();
        
        System.out.println("enter taste: ");
        String t=sc.next();
        
        System.out.println("enter price: ");
        int p=sc.nextInt();
        
        f.setDetails(c, t, p);
        f.display();
        
    }
}
