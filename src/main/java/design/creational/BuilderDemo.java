package design.creational;
class Employee{
    String name,id,dept;

    public void setName(String name) {
        this.name = name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void show(){
        System.out.println(name+" "+dept+" "+id);
    }
}
public class BuilderDemo {
    static class Builder{
        String name,id,dept;

        public Builder setDept(String dept) {
            this.dept=dept;
            return this;
        }

        public Builder setId(String id) {
            this.id=id;
            return this;

        }

        public Builder setName(String name) {
            this.name=name;
            return this;
        }
        public Employee build(){
            Employee employee=new Employee();
            employee.setName(name);
            employee.setDept(dept);
            employee.setId(id);
            return employee;
        }
    }


    public static void main(String[] args) {
        Builder builder=new Builder();
        Employee employee=builder.setName("abd").setDept("it").setId("124").setName("hjkjoilj").build();
        employee.show();
    }
}
