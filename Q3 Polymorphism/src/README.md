//Student Name: Felix Offei
//Student ID: 22441193
//Question Num3: Polymorphism

# Question 3: Polymorphism (Staff Payroll)

## Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The calculateBonus() method has two versions:

1. calculateBonus(Employee e) calculates a bonus of 10% of an employee's pay.
2. calculateBonus(Employee e, double percent) calculates a bonus using a percentage provided by the user.

Java determines which method to execute based on the arguments supplied.

## Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The HourlyEmployee and CommissionEmployee classes override calculatePay() and getRole(). The Intern class overrides getRole().

Each subclass provides its own implementation of these methods.

## Why Each Employee Prints the Correct Role

Although the array is declared as Employee[], it contains objects from different subclasses.

When toString() calls getRole() and calculatePay(), Java executes the overridden methods belonging to the actual object.

This is known as dynamic method dispatch.

For example, an HourlyEmployee object displays the Hourly role, while a CommissionEmployee object displays the Commission role.

## Conclusion

Polymorphism allows different employee objects to be handled through one parent class. It reduces repeated code and makes the payroll system easier to manage.
