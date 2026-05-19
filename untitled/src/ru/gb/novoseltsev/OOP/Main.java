package ru.gb.novoseltsev.OOP;

import ru.gb.novoseltsev.OOP.Staff.Boss;
import ru.gb.novoseltsev.OOP.Staff.Staff;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
//        var a = Math.class;
//        Random r = new Random();
//        Class<?> b = r.getClass();
//
//        for(Method method : b.getDeclaredMethods()){
//            System.out.println(method);
//        }

        List<Staff> list = List.of(new Boss(10), new Staff(10), new Staff(10));

        for(Staff st:list){
            Boss.salaryIncrease(st, 10);
            System.out.println(st.getSalary());
        }
    }
}
