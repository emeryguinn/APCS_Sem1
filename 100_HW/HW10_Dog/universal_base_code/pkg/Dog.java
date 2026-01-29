package pkg;
import java.util.Scanner;
import java.util.Random;


public class Dog {
	String name;
	int age;
	String breed;
	
	public Dog() {
		name = "Clifford";
		age = 3;
		breed = "Big Red Dog";
	}
	public Dog(String n){
		name = n;
		age = 1;
		breed = "dog dog";
	}
	public Dog(String n, String b){
		name = n;
		age = 1;
		breed = b;
	}
	public Dog(String n, int a){
		name = n;
		age = a;
		breed = "dog dog";
	}
	public Dog(String n, int a, String b){
		name = n;
		age = a;
		breed = b;
	}
	
	
	
	
	public void setName(String n){
		name = n;
		return;
	}
	public void setAge(int a){
		age = a;
		return;
	}
	public String getName(){
		return name;
	}
	public int getAge(){
		return age;
	}
	public String getBreed(){
		return breed;
	}
	public boolean isSleeping(){
		int x = (int) (Math.random());
		if(x == 0){
			return true;
		}
		else if(x == 1){
			return false;
		}
		return false;
	}
	public void bark(){
		System.out.println(name+" barked");
		return;
	}
	

}

