package basics;

	public class Variables {

		int insVar=25;   
		void meth() {

			int locVar=50;   

			System.out.println(locVar);

			System.out.println(insVar);

		}

		void disp() {

			

			System.out.println(insVar);




		}

		public static void main(String[] args) {

			Variables obj1; 

			obj1=new Variables();  
			System.out.println(obj1);

			Variables obj2=new Variables();

			System.out.println(obj2);

			obj1.disp();

			obj1.meth();

		}

	}


