public class LocalVariable{
	static int x = 20;
	public static void main(String[] args)
	    int num = 16;
		int result = myPrintMethod();
		System.out.printf("%d%n",result);
    }
    public static void myMethod () {
		int x = 20;
	}
	
	public static int myPrintMethod () {
         return x;
	}
}