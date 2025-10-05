final class EmployeeTest{
    private final int id;
    private final String name;
    private final double salary;
    public EmployeeTest(int id, String name, double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
    public String toString(){
        return "Employee {" +"id = "+id+"Name = "+name+"Salary ="+salary+"}";
    }
    public static void main(String[] args){
        EmployeeTest emp = new EmployeeTest(101,"Raji",60000);
        System.out.println(emp);
        System.out.println("ID:" +emp.getId());
        System.out.println("Name:"+emp.getName());
        System.out.println("Salary:"+emp.getSalary());
    }
}