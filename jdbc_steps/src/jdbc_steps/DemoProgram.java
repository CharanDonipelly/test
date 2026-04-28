package jdbc_steps;

import java.util.Objects;

public class DemoProgram {
	String name;
	int id;
	double sal;

	public DemoProgram(String name, int id, double sal) {
		super();
		this.name = name;
		this.id = id;
		this.sal = sal;
	}

	@Override
	public String toString() {
		return "DemoProgram [name=" + name + ", id=" + id + ", sal=" + sal + "]";
	}

	public static void main(String[] args) {
		DemoProgram d1=new DemoProgram("charan", 10, 50000);
		DemoProgram d2=new DemoProgram("charan", 10, 50000);
		System.out.println(d1==d2);
		System.out.println(d1);
		System.out.println(d2);
//		System.out.println(d1);
		System.out.println(d1.equals(d2));
		
		

	}
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		
		DemoProgram d=(DemoProgram) obj;
		if(this.name.equals(d.name) && this.id==(d.id) && this.sal==(d.sal) )
		{
			return true;
		}
		else
			return false;
	}
	

//	@Override
//	public int hashCode() {
//		return Objects.hash(id, name, sal);
//	}

//	@Override
	
	

}
