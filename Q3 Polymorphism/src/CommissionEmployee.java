//Student Name: Felix Offei
//Student ID: 22441193
//Question Num3: Polymorphism

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId,
                              double baseSalary, double salesTotal,
                              double commissionRate) {

        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }

    public double getSalesTotal() {
        return salesTotal;
    }
}
