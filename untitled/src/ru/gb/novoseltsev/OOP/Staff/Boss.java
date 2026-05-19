package ru.gb.novoseltsev.OOP.Staff;

public class Boss extends Staff{

    public Boss(int salary) {
        super(salary);
    }

    public static void salaryIncrease(Staff staff, int salaryIncrease){
        if(!(staff instanceof Boss)){
            staff.setSalary(staff.getSalary()+salaryIncrease);
        }
    }
}
