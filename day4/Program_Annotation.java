package day4;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface gsit{
	String batchCode() default "2026";
	
}
class Demo{
	protected static String demoId;
	@gsit(batchCode="Aug 2026")
	void printData() {
		//System.out.println(batchCode);
	}
}

public class Program_Annotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Class<Demo>obj=Demo.class;
		Method[]methods=obj.getDeclaredMethods();
		for(Method method:methods) {
			System.out.println(method.getName()+" ");
			gsit ann=method.getDeclaredAnnotation(gsit.class);
			System.out.println(ann.batchCode());
		}

	}
	

}
