package controller;

public class recursiva {
	public recursiva() {
		super();
	}
	
	public int fatorial(int num) {
		//condição de parada
		if(num == 1) {
			return num;
		}
		//passos
		else {
			return num * fatorial(num - 1);
		}
	}
}
