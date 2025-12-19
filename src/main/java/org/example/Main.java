package org.example;

import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome To Java Markdown Application\n");

        System.out.print("Enter file name: ");

        Scanner scanner = new Scanner(System.in);
        String fileName = scanner.nextLine();

        if (!fileName.endsWith(".md")) {
            fileName += ".md";
        }

        File file = new File(fileName);

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error creating file -> " + e.getMessage());
                return;
            }
        }

        StringBuilder sb = new StringBuilder();

        while (true) {
            System.out.println("\nOptions\n--------");
            System.out.println("1) Add Heading");
            System.out.println("2) Add Bold Text");
            System.out.println("3) Add Italic Text");
            System.out.println("4) Save & Exit");

            System.out.print("\noption => ");
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.print("Enter heading: ");
                    String heading = scanner.nextLine();
                    sb.append("## ").append(heading).append("\n");

                    break;
                case "2":
                    System.out.print("Enter bold text: ");
                    String boldText = scanner.nextLine();
                    sb.append("**").append(boldText).append("**").append("\n");

                    break;
                case "3":
                    System.out.print("Enter italic text: ");
                    String italicText = scanner.nextLine();
                    sb.append("\n*").append(italicText).append("*").append("\n");

                    break;
                case "4":
                    System.out.println("Save & Exit");

                    try (FileWriter writer = new FileWriter(file)) {
                        writer.write(sb.toString());
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }

                    System.out.println("File saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid input");
            }
        }

    }
}