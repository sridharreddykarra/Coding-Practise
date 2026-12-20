public class Employee{
        int id;
        String name;
        double Salary;
        Employee(int id,String name,double Salary){
            this.id=id;
            this.name=name;
            this.Salary=Salary;
        }
        public static void main(String[] args){
            Employee emp1=new Employee(101,"Sridhar",1000);
            Employee emp2=new Employee(102,"Reddy",2000);

            System.out.println("Employee 1: ");
            System.out.println("ID : " +emp1.id);
            System.out.println("name : " +emp1.name);
            System.out.println("Salary : " +emp1.Salary);
            
            System.out.println("Employee 2 : ");
            System.out.println("ID : " +emp2.id);
            System.out.println("name : " +emp2.name);
            System.out.println("Salary : " +emp2.Salary);
        }
}