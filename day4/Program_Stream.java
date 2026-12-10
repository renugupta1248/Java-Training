package day4;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class Student_GSIT
{
	String name;
	int marks;
	String dept;
	public Student_GSIT(String name, int marks, String dept) {
		this.name=name;
		this.marks=marks;
		this.dept=dept;
	}
	
	public String getName() {
		return name;
	}
	public void setName() {
		this.name=name;
	}
	public int getMarks() {
		return marks;
	}
	public String getDept() {
		return dept;
	}
	
	public void setMarks(int marks) {
		this.marks=marks;
	}
}
public class Program_Stream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student_GSIT obj1=new Student_GSIT("Astha",60,"CSE");
		Student_GSIT obj2=new Student_GSIT("Chetan",80,"CSE");
		Student_GSIT obj3=new Student_GSIT("Bhavna",90,"ECE");
		Student_GSIT obj4=new Student_GSIT("Dhruv",50,"ECE");
		Student_GSIT obj5=new Student_GSIT("Dhruv",50,"CSE");
		List<Student_GSIT>list=new ArrayList<Student_GSIT>();
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		list.add(obj4);
		list.add(obj5);
		
		//Filter ON THE BASIS OF NAME STARTS WITH "A" and "B"
		
		System.out.println("FILTER NAME STARTS WITH A & B");
		List<Student_GSIT>filterList1=list.stream()
				.filter(s->s.getName().startsWith("A")||s.getName().startsWith("B"))
				.collect(Collectors.toList());
		
		for (Student_GSIT obj : filterList1)
		{
			System.out.println(obj.name+" : "+obj.marks);
		}
		List<Student_GSIT>filterList2=list.stream().filter(s->s.getName().startsWith("A")||
				s.getName().startsWith("B")).toList();
		
		//filterList2 immutable in nature
		//filterList2.add(new Student_GSIT("Palak",55)); 
		//this will give run time error bcz to list is immutable and we can not add or remove or make changes.
		
		filterList1.add(new Student_GSIT("Palak",55,"CSE"));
		//filterList is not immutable bcz we have used collectors there.
		
		
		System.out.println("/nFor Each Practice****");
		list.stream()
		.forEach(s->System.out.println(s.name+":"+s.marks));
		
		//METHOD REFERENCE EXPRESSION
		//CLASSNAME::METHODNAME
		
		System.out.println("SORT ON MARKS ASC****");
		
		//SORT ON MARKS
		
		list.stream()
		.sorted(Comparator.comparingInt(Student_GSIT::getMarks))
		.forEach(s->System.out.println(s.name+":"+s.marks));
		
		System.out.println("SORT ON NAME DESC****");
		
		list.stream()
		.sorted(Comparator.comparing(Student_GSIT::getName).reversed())
		.forEach(s->System.out.println(s.name+":"+s.marks));
		
		System.out.println("SORT ON NAME AESC****");
		
		list.stream()
		.sorted((a,b)->a.getName().compareTo(a.getName()))
		.forEach(s->System.out.println(s.name));
		
		System.out.println("SORT COMPARATOR NAME DESC****");
		
		list.stream()
		.sorted((a,b)->b.getName().compareTo(a.getName()))
		.forEach(s->System.out.println(s.name));
		
		System.out.println("SORT COMPARATOR MARKS AESC****");
		
		list.stream()
		.sorted((a,b)->a.marks-b.marks)
		.forEach(s->System.out.println(s.marks));
		
		System.out.println("MAP INTO NAME****");
		
		List<String>nameList=
				list.stream()
				.map(Student_GSIT::getName)
				.collect(Collectors.toList());
		
		nameList.forEach(s->System.out.println(s));
		
		System.out.println("MAP SQUARE****");
		List<Integer>number=Arrays.asList(1,2,3,4,5);
		number
		.stream()
		.map(num->num*num)
		.forEach(num->System.out.println(num));
		
		System.out.println("MARKS TOTAL****");
		
		int sum=
				list
				.stream()
				.map(Student_GSIT::getMarks)
				.mapToInt(Integer::intValue) //Map to Int unboxing
				.sum();
		System.out.println(sum);
		
		System.out.println("MARKS TOTAL USING REDUCE(STREAM OF INTEGER)****");
		
		Optional<Integer> sum2=     //REDUCE returns optional class
				list                //Optional class handles any kind of ecxeption like empty list
				.stream()
				.map(Student_GSIT::getMarks)
				.reduce(Integer::sum);
		System.out.println(sum2.get());
		
		System.out.println("MAXIMM MARKS-1****");
		
		Optional<Integer>max=list.stream().map(Student_GSIT::getMarks)
				.reduce(Integer::max);
		System.out.println(max.get());
		
		System.out.println("MAXIMUM MARKS-2****");
		OptionalInt max3=list.stream().map(Student_GSIT::getMarks).
				mapToInt(Integer::intValue).max();
		System.out.println(max3.getAsInt());
		
		System.out.println("MAXIMUM MARKS PERSON'S NAME****");
		Optional<Student_GSIT> maxData=list.stream().max
				(Comparator.comparingInt(Student_GSIT::getMarks));
		System.out.println(maxData.get().name+":"+maxData.get().marks);
		
		System.out.println("MINIMUM MARKS PERSON'S NAME****");
		Optional<Student_GSIT> minData=list.stream().min
				(Comparator.comparingInt(Student_GSIT::getMarks));
		System.out.println(minData.get().name+":"+minData.get().marks);
		
		System.out.println("Count Students scoring more than and equal to 70****");
		Long count=list.stream().filter(s->s.marks>=70).count();
		System.out.println(count);
		
		System.out.println("Topper of the Batch****");
		Optional<Student_GSIT> opt1=list.stream()
				.sorted(Comparator.comparing(Student_GSIT::getMarks).reversed())
				.findFirst();
		System.out.println(opt1.get().name);
		
		System.out.println("Top 3  based on Marks limit****");
		list.stream().sorted((a,b)->b.marks-a.marks)
		.limit(3).forEach(s->System.out.println(s.name));

		System.out.println("DISTINCT****");
		list.stream().distinct().forEach(s->System.out.println(s.name));
		
		System.out.println("SKIP****");
		list.stream().sorted((a,b)->b.marks-a.marks)
		.distinct().skip(2).forEach(s->System.out.println(s.name));
		
		System.out.println("Duplicate elements in List using Stream****");
		List<Integer>number2=Arrays.asList(1,1,1,2,2,3,4,5);
		Map<Integer,Long>map=number2.stream()
				.collect(Collectors.groupingBy(n->n,Collectors.counting()));
		
		for(Map.Entry<Integer,Long> e:map.entrySet()) {
			System.out.println(e.getKey()+":"+e.getValue());
		}
		map.entrySet().stream().filter(e->e.getValue()>1)
		.forEach(s->System.out.println(s.getKey()));
		
		System.out.println("Highest Scorer in Each Dept****");
		Map<String,Optional<Student_GSIT>>groupList=
				list.stream().collect(
						Collectors.groupingBy(Student_GSIT::getDept,
								Collectors.maxBy(Comparator.comparing(Student_GSIT::getMarks))));
		
		for(Map.Entry<String, Optional<Student_GSIT>>e:groupList.entrySet()) {
			
			System.out.println(e.getKey()+":"+e.getValue().get().marks+":"+
		e.getValue().get().name);
		}
		
		System.out.println("FIBONACCI****");
		//0 1 1 2 3 5
		//0 1 1 2
		Stream.iterate(new int[] {0,1},arr->new int[] {arr[1],arr[1]+arr[0]})
		.limit(10).forEach(s->System.out.print(s[0]+" "));
		
		System.out.println();
		System.out.println("Testing Stream Iterate****");
		Stream.iterate(new long[] {10},arr->new long[] {arr[0]*arr[0]})
		.limit(5).forEach(s->System.out.print(s[0]+" "));
		
		System.out.println("\nBOXED INT STREAM TO STREAM<INTEGER>****");
		//IntStream to List<Integer>
		List<Integer>list2=IntStream.range(1, 11).boxed().collect(Collectors.toList());
		list2.forEach(s->System.out.print(s+" "));
		
		//random values between 1 to 20
		System.out.println();
		System.out.println("Random values between 1 to 20");
		Stream.generate(Math::random).map(num->num*100)
		.filter(num->num<=20).limit(3)
		.map(f->Math.round(f))
		.forEach(s->System.out.print(s+" "));
		System.out.println();

	}

}
