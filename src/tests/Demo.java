package tests;

class Demo{
	public static void main(String args[]){
		// Верхняя граница для суммы
		// и индексная переменная:
		int n=1000,k;
		// Аргумент экспоненты, переменная для записи суммы
		// и итерационная добавка:
		double x=1,s=0,q=1;
		// Вычисление экспоненты:
		for(k=0;k<=n;k++){
			s+=q;
			q*=x/(k+1);
		}
		// Результат вычислений:
		System.out.println("exp("+x+")="+s);
	}
}