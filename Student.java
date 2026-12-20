public class Student {
    String name;
    int rollNo;
    double marks;
    Student(){
        name="Unknown";
        rollNo=0;
        marks=0;
    }
    Student(String name,int rollNo,double marks){
        this.name=name;
        this.rollNo=rollNo;
        this.marks=marks;
    }
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student("Sridhar",01,100);

        System.out.println("Student 1 : ");
        System.out.println("name : "+s1.name);
        System.out.println("rollNo : "+s1.rollNo);
        System.out.println("marks : "+s1.marks);

        System.out.println("Student 2 : ");
        System.out.println("name : "+s2.name);
        System.out.println("rollNo : "+s2.rollNo);
        System.out.println("marks : "+s2.marks);
    }
}