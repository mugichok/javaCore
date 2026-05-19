package ru.gb.novoseltsev.Exceptions;

//Задача: Проверка логина и пароля
//        1. Создать статический метод который принимает на вход три
//        параметра: login, password и confirmPassword.
//        2. Длина login должна быть меньше 20 символов. Если login не
//        соответствует этим требованиям, необходимо выбросить
//        WrongLoginException.
//        3. Длина password должна быть меньше 20 символов. Также password
//        и confirmPassword должны быть равны. Если password не
//        соответствует этим требованиям, необходимо выбросить
//        WrongPasswordException.
//        4. WrongPasswordException и WrongLoginException - пользовательские
//        классы исключения с двумя конструкторами – один по умолчанию,
//        второй принимает сообщение исключения и передает его в
//        конструктор класса Exception.
//        5. В основном классе программы необходимо по-разному обработать
//        исключения.
//        6. Метод возвращает true, если значения верны или false в другом
//        случае.

import java.util.Scanner;

public class LoginPassword {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите логин не более, чем в 20 символов: ");
        String login = scanner.nextLine();
        System.out.println("Введите пароль не более, чем в 20 символов: ");
        String pass = scanner.nextLine();
        System.out.println("Повторите ранее введённый пароль");
        String confirmpass = scanner.nextLine();
        System.out.println(checkLoginPass(login, pass, confirmpass));

    }

    public static boolean checkLoginPass(String login, String pass, String confirmpass){
        try{
            if(login.length() >= 20){
                throw new LoginLengthException(login.length());
            } else if (pass.length() >= 20){
                throw new PasswordLengthException(pass.length());
            } else if(!pass.equals(confirmpass)){
                throw new PasswordIdentityException();
            }
            return true;
        } catch (LoginLengthException e){
            e.printStackTrace();
            return false;
        } catch (PasswordLengthException e){
            e.printStackTrace();
            return false;
        } catch (PasswordIdentityException e){
            e.printStackTrace();
            return false;
        }
    }

    public static class LoginLengthException extends Exception{
        public LoginLengthException(int i){
            super(String.format("Длина логина должна не превышать 20 символов, вы ввели %d символов", i));
        }
    }

    public static class PasswordLengthException extends Exception{
        public PasswordLengthException(int i){
            super(String.format("Длина пароля должна не превышать 20 символов, вы ввели %d символов", i));
        }
    }

    public static class PasswordIdentityException extends Exception{
        public PasswordIdentityException(){
            super("Введённые пароли не совпадают");
        }
    }
}
