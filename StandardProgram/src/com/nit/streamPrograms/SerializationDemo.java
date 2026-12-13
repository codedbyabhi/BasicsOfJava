package com.nit.streamPrograms;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerializationDemo {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		 
		File f = new File("C:\\This PC\\NareshIT\\CoreJava\\Something\\Dog.ser");
		Dog d1 = new Dog();
		FileOutputStream fos = new FileOutputStream(f);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(d1);
		oos.close();
		
		
	}
}

class Dog implements Serializable {
	public int i = 10;
	public int j = 20;

}