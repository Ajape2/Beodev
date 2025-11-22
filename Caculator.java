public class Caculator{
	
	
		public static int add(int a,int b){
			return a+b;
		}
		
		
		int substraction(int a,int b){
			return a-b;
		}
		
		public static int division(int a, int b){
			return a/b;
		}
	
	
	public static void main(String[]args){
		System.out.println(add(4,7));
	
		Caculator sub = new Caculator();
		
		/*int s = sub.substraction(5,2);
		
		System.out.println(s);*/
		
		int go = division(9,3);
		System.out.println(go);
		
	
	//System.out.println(name);
	}
}