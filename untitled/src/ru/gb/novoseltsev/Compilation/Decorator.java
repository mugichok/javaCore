package ru.gb.novoseltsev.Compilation;

public class Decorator {

    /**
     *
     * @param a число
     * @return строка
     */

    public static String decorate(int a){
        return String.format("Here is your number: %d", a);
    }
}
