public abstract class Employee {
    private String name;
    private  float salary;
    private float bonusPercentage = 0.00f;

    public Employee(String name, float salary,float bonusPercentage) {
        this.name = name;
        this.salary = salary;
        if(bonusPercentage <= 1.00f) {
            this.bonusPercentage = bonusPercentage;
        }
    }

    public void showInfo(){
        System.out.printf("Name : %s, Salary : Rs. %.2f%n",name,salary);
    }

    public void calculateBonus(){
        float bonus = salary * bonusPercentage;
        System.out.printf("Bonus : Rs. %.2f%n", bonus);
    }
}
