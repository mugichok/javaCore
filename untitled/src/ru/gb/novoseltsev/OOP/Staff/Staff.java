package ru.gb.novoseltsev.OOP.Staff;

import java.time.LocalDate;

public class Staff {

    protected int salary;

    public Staff(int salary){
        this.salary = salary;
    }

    public boolean dateCompare(LocalDate date1, LocalDate date2){
        if(date1.equals(date2)){
            return true;
        } else{
            return false;
        }
    }

    public int getSalary(){
        return salary;
    }

    public void setSalary(int salary){
        this.salary = salary;
    }
}
