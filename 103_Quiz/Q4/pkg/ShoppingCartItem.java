package pkg;
import java.util.*;

public class ShoppingCartItem {
    String name;
    double price;
    int quantity;

public ShoppingCartItem(){
        name = "unknown";
        price = 0.0;
        quantity = 0;
    }
public ShoppingCartItem(String name, double price, int quantity){
        this.name = name;
        this.price  = price;
        this.quantity = quantity;
    }
    
    
public void cartToString(){
    System.out.println("You have "+quantity+" of "+name+" for $"+price+" each");
    return;
}
public String getItemName(){
    return name;
}
public double getPrice(){
    return price;
}
public int getQuantity(){
    return quantity;
}
public double getTotalCost(){
    double x = quantity * price;
    return x;
}
public double getTotalWithTax(){
    
    double x = quantity * price;
    double y = x * 0.12;
    double z = x + y;
    return z;
}
public double quantityToCostCalculator(int n){
    double x = n * price;
    return x;
    
}
public boolean compareItemCost(ShoppingCartItem n){
    if(n.getPrice() < price){
        return false;
    }
    else{
        return true;
    }
}



    
}
    
    
    
