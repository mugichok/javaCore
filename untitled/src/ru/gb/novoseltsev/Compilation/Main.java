package ru.gb.novoseltsev.Compilation;

public class Main {

    /**
    Основной класс приложения
    @param args стандартные аргументы командной строки
     */
    public static void main(String[] args) {
        int result = otherClass.add(2,2);
        System.out.println(Decorator.decorate(result));

        result = otherClass.sub(2,2);
        System.out.println(Decorator.decorate(result));

        result = otherClass.div(2,2);
        System.out.println(Decorator.decorate(result));

        result = otherClass.mul(2,2);
        System.out.println(Decorator.decorate(result));
    }
}
