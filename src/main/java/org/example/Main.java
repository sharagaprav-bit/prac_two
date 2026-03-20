package org.example;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {

    static void deleteTasc(String id){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        File file = new File("data.json");
        Map<String, String> data;

        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                Type type = new TypeToken<Map<String, String>>(){}.getType();
                data = gson.fromJson(reader, type);
            } catch (IOException e) {
                data = new HashMap<>();
            }
        } else {
            data = new HashMap<>();
        }





        data.remove(id);

        try (FileWriter writer = new FileWriter(file)) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static Map<String, String> getAllTasc(){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        File file = new File("data.json");
        Map<String, String> data;

        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                Type type = new TypeToken<Map<String, String>>(){}.getType();
                data = gson.fromJson(reader, type);
            } catch (IOException e) {
                data = new HashMap<>();
            }
        } else {
            data = new HashMap<>();
        }
        return data;
    }

    static void createTasc(String a){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        File file = new File("data.json");
        Map<String, String> data;

        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                Type type = new TypeToken<Map<String, String>>(){}.getType();
                data = gson.fromJson(reader, type);
            } catch (IOException e) {
                data = new HashMap<>();
            }
        } else {
            data = new HashMap<>();
        }

            Set<String> ids = data.keySet();



        int max = data.keySet().stream()
                .mapToInt(Integer::parseInt)
                .max()
                .orElse(0);

        data.put(max + 1 +"", a);

        try (FileWriter writer = new FileWriter(file)) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("Выберите пункт:");
            System.out.println("1. Посмотреть все записи");
            System.out.println("2. Создать новую запись");
            System.out.println("3. Удалить запись");
            System.out.println("4. Выход");


            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                System.out.println(getAllTasc());
            } else if (choice.equals("2")) {
                System.out.println("ЧТО хотите написать:");
                String a = scanner.nextLine();
                createTasc(a);

            } else if (choice.equals("3")) {
                System.out.println(getAllTasc());
                System.out.println("Выберети какую хотите удалить: ");
                deleteTasc(scanner.nextLine());
            } else {
                break;
            }
        }

        }
    }
