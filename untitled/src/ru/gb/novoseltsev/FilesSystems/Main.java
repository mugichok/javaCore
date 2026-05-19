package ru.gb.novoseltsev.FilesSystems;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String path ="untitled/src/resources/textFile.txt";
        int [] arr = {1,2,9,4,5,7,7,7};
        List<Integer> arr1 = new ArrayList<>();
        writeToFile(arr, path);
        writeFromFile(arr1, path);
        System.out.println(arr1);
        changeCharFromFile(path, " ");
    }

    public static void writeToFile(int[] arr, String path){
//        try(FileWriter filewriter = new FileWriter("untitled/src/resources/textFile.txt", false)){
//            filewriter.write(Arrays.toString(arr));
//        } catch (IOException e){
//            e.printStackTrace();
//        }
        try(FileWriter fw = new FileWriter(path)){
            for(int i = 0; i < arr.length-1; i++){
                fw.write(""+arr[i]);
                fw.write(""+0);
            }
            fw.write(""+arr[arr.length-1]);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public static void writeFromFile(List<Integer> arr, String path){
        try(FileReader fr = new FileReader(path)){
            boolean bol = true;
            while(fr.ready()){
                int temp = Character.getNumericValue((char) fr.read());
                if(temp != 0 || bol) {
                    arr.add(temp);
                    bol = false;
                } else {
                    bol = true;
                }
            }
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void changeCharFromFile(String path, String replacement){
        try(BufferedInputStream br = new BufferedInputStream(new FileInputStream(path))){
            String str = new String(br.readAllBytes());
            writeToFile(str.replaceAll("0", replacement), path);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public static void writeToFile(String str, String path){
        try(BufferedOutputStream bo = new BufferedOutputStream(new FileOutputStream(path))){
            bo.write(str.getBytes());
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
