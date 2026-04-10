package assignment;

import java.io.IOException;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileI03 {
public static void main(String[] args)throws IOException {
	
	File file = new File("assignment.txt");
	if(file.createNewFile()) {
		System.out.println("File created-"+file.getName());
	}else {
		System.out.println("Files is already exist");
	}
	
	FileWriter writer = new FileWriter("assignment.txt");
	writer.write("What is the difference between FileReader and FileWriter in Java? Give one example use case for each.");
	writer.close();
	
	System.out.println("");
	System.out.println("Reading the File -");
	FileReader reader = new FileReader("assignment.txt");
	int a;
	while((a=reader.read())!=-1) {
		System.out.print((char)(a));
	}
	reader.close();
	
}
}
