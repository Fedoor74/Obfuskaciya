package org.example;

import java.io.*;
import java.util.regex.*;

public class main {

    public static void main(String[] args) {
        String filePath = "C:\\Users\\azhun\\Downloads\\24_demo.txt";
        String content = readFile(filePath);

        if (content != null) {
            System.out.println("Метод 1 (по символам): " + method1(content));
            System.out.println("Метод 2 (регулярные выражения): " + method2(content));
        }
    }

    // Чтение файла
    static String readFile(String path) {
        StringBuilder text = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                text.append(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + path);
            return null;
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла");
            return null;
        }
        return text.toString();
    }

    // Первый метод - перебор символов
    static int method1(String s) {
        int maxLen = 0;
        int currentLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'X') {
                currentLen++;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                }
            } else {
                currentLen = 0;
            }
        }
        return maxLen;
    }

    // Второй метод - регулярные выражения
    static int method2(String s) {
        int maxLen = 0;
        Pattern pattern = Pattern.compile("X+");
        Matcher matcher = pattern.matcher(s);

        while (matcher.find()) {
            int len = matcher.group().length();
            if (len > maxLen) {
                maxLen = len;
            }
        }
        return maxLen;
    }
}