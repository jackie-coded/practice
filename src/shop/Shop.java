package shop;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import queue.ArrayQueue;
import queue.QueueInterface;
//import queueexamples.Customer;

public class Shop {
    // Allowed to add throws IOException
    public static void main(String[] args) throws IOException {
        // 4 queques for each area
        QueueInterface<String> DairyQueue = new ArrayQueue<>();
        QueueInterface<String> DeliQueue = new ArrayQueue<>();
        QueueInterface<String> FrozenQueue = new ArrayQueue<>();
        QueueInterface<String> ProduceQueue = new ArrayQueue<>();

        // add items to appropiate queue
        // Input file and output file
        String inputFileName = "shopitems.txt";
        String outputFileName = "shoplist.txt";

        try (
                // Reads the file
                Scanner inFS = new Scanner(new File(inputFileName));
                PrintWriter outFS = new PrintWriter(outputFileName);) {
            outFS.println("dairy    deli    frozen  produce");

            while (inFS.hasNextLine()) {
                // If it is one of the categories enter in the queue
                String category = "";
                category = inFS.next();
                String item = "";

                if (category.equals("dairy")) {
                    item = inFS.nextLine();
                    DairyQueue.enqueue(item);
                } else if (category.equals("deli")) {
                    item = inFS.nextLine();
                    DeliQueue.enqueue(item);
                } else if (category.equals("frozen")) {
                    item = inFS.nextLine();
                    FrozenQueue.enqueue(item);
                } else if (category.equals("produce")) {
                    item = inFS.nextLine();
                    ProduceQueue.enqueue(item);
                }
                // If area does not exist print warning
                else {
                    System.out.println(category + " is not a category.");
                    item = inFS.nextLine();
                }

            }
            // Once items are read create new text file to print out formatted list
            outFS.println(DairyQueue);
            outFS.println(DeliQueue);
            outFS.println(FrozenQueue);
            outFS.println(ProduceQueue);

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        // TODO: Extra Credit

    }
}
