package shop;

import java.io.File;
//import java.io.FileInputStream;
import java.io.FileNotFoundException;
// import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import queue.ArrayQueue;
import queue.QueueInterface;
// import queueexamples.Customer;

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
        // 16 equal signs with 2 spaces
        final String SEP = "================";

        try (
                // Reads the file
                Scanner inFS = new Scanner(new File(inputFileName));
                PrintWriter outFS = new PrintWriter(outputFileName);) {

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
                    item = inFS.nextLine();
                    System.out.println(category + " is not a valid area of the store," + item + " skipped");
                }

            }
            // Once items are read create new text file to print out formatted list
            outFS.printf("%-18s  %-18s  %-18s  %-18s\n", "Dairy", "Deli", "Frozen", "Produce");
            outFS.printf("%-18s  %-18s  %-18s  %-18s\n", SEP, SEP, SEP, SEP);

            // while it is not empty dequeue
            while (!DairyQueue.isEmpty() || !DeliQueue.isEmpty() || !FrozenQueue.isEmpty()
                    || !ProduceQueue.isEmpty()) {

                while (!DairyQueue.isEmpty()) {
                    outFS.printf("%-18s\n", DairyQueue.dequeue());
                }
                while (!DeliQueue.isEmpty()) {
                    outFS.printf("%36s\n", DeliQueue.dequeue());
                }
                while (!FrozenQueue.isEmpty()) {
                    outFS.printf("%54s\n", FrozenQueue.dequeue());
                }
                while (!ProduceQueue.isEmpty()) {
                    outFS.printf("%72s\n", ProduceQueue.dequeue());
                }
                // outFS.printf("%-18s %-18s %-18s %-18s\n", DairyQueue.dequeue(),
                // DeliQueue.dequeue(),
                // FrozenQueue.dequeue(), ProduceQueue.dequeue());

                outFS.printf("%-18s  %-18s  %-18s  %-18s\n", SEP, SEP, SEP, SEP);
                // outFS.printf("%-18s %-18s %-18s %-18s\n", DairyQueue.size(),
                // DeliQueue.size(), FrozenQueue.size(),
                // ProduceQueue.size());

            }

        } catch (

        FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
