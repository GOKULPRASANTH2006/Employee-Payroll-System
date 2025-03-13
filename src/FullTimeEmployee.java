class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary){
//        jab kisi inheritor class me hum parent class ke constructor run karna
//        chahte ho to SUPER KEYWORD ka use karna hota hai.
        super(name, id);
        this.monthlySalary = monthlySalary;
    }
    @Override
    public double calculateSalary(){
        return monthlySalary;
    }
}