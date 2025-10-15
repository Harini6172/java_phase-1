package basics;

public class StaticVariable {
		int num=1;
		static int num1=1;
		void disp() {
			num1++;
			num++;
			System.out.println("Ins " +num);
			System.out.println("Static " +num);
		}
		public static void main(String[] args) {
			StaticVariable s2=new StaticVariable();
			StaticVariable s3=new StaticVariable();
			s2.disp();
			s3.disp();			
	}

}
