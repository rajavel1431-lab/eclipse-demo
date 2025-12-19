package LambdaExpression;

interface Add{
	int operation(int a, int b);
}

interface Sub{
	int operation(int a, int b);
}

interface Mul{
	int operation(int a, int b);
}

interface Div{
	int operation(int a, int b);
}

class Calculator{
	public static void main(String[] args) {
		
		Add add = (int a,int b)->{
			return a+b;
		};
		
		Sub sub = (int a,int b)->{
			return a-b;
		};
		
		Mul mul = (int a,int b)->{
			return a*b;
		};
		
		Div div = (int a,int b)->{
			return a/b;
		};
		
		System.out.println(add.operation(10,20));
		System.out.println(sub.operation(10,20));
		System.out.println(mul.operation(10,20));
		System.out.println(div.operation(10,20));
	}
}
