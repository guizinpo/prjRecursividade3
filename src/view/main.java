package view;
import controller.recursiva;

public class main {
	public static void main(String args[]) {
		recursiva rec = new recursiva();
		
		int num = 4;
		int fat = rec.fatorial(num);
		
		System.out.println(fat);
	}
}
