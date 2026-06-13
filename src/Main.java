//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Manager emp1 = new Manager("Lahiru",200000.00f,0.30f);
        Developer emp2 = new Developer("Kamal",150000.00f,0.20f);

        emp1.showInfo();
        emp1.calculateBonus();

        emp2.showInfo();
        emp2.calculateBonus();

    }
}