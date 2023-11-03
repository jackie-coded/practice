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

        int dairyCount = 0;
        int deliCount = 0;
        int frozenCount = 0;
        int produceCount = 0;

        try (
                // Reads the file
                Scanner inFS = new Scanner(new File(inputFileName));
                PrintWriter outFS = new PrintWriter(outputFileName);) {

            while (inFS.hasNext()) {
                // If it is one of the categories enter in the queue
                String category = "";
                category = inFS.next().strip();
                String item = "";

                if (category.equals("dairy")) {
                    item = inFS.nextLine().strip();
                    DairyQueue.enqueue(item);
                    dairyCount++;
                } else if (category.equals("deli")) {
                    item = inFS.nextLine().strip();
                    DeliQueue.enqueue(item);
                    deliCount++;
                } else if (category.equals("frozen")) {
                    item = inFS.nextLine().strip();
                    FrozenQueue.enqueue(item);
                    frozenCount++;
                } else if (category.equals("produce")) {
                    item = inFS.nextLine().strip();
                    ProduceQueue.enqueue(item);
                    produceCount++;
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

                String dairyItem = "";
                String deliItem = "";
                String frozenItem = "";
                String produceItem = "";

                if (DairyQueue.isEmpty()) {
                    dairyItem = " ";
                } else {
                    dairyItem = DairyQueue.first();
                }

                if (DeliQueue.isEmpty()) {
                    deliItem = " ";
                } else {
                    deliItem = DeliQueue.first();
                }

                if (FrozenQueue.isEmpty()) {
                    frozenItem = " ";
                } else {
                    frozenItem = FrozenQueue.first();
                }

                if (ProduceQueue.isEmpty()) {
                    produceItem = " ";
                } else {
                    produceItem = ProduceQueue.first();
                }

                outFS.printf("%-18s  %-18s  %-18s  %-18s\n", dairyItem,
                        deliItem, frozenItem,
                        produceItem);

                if (!DairyQueue.isEmpty()) {
                    DairyQueue.dequeue();
                }

                if (!DeliQueue.isEmpty()) {
                    DeliQueue.dequeue();
                }

                if (!FrozenQueue.isEmpty()) {
                    FrozenQueue.dequeue();
                }

                if (!ProduceQueue.isEmpty()) {
                    ProduceQueue.dequeue();
                }
            }
            outFS.printf("%-18s  %-18s  %-18s  %-18s\n", SEP, SEP, SEP, SEP);
            outFS.printf("%-18s  %-18s  %-18s  %-18s\n", dairyCount, deliCount, frozenCount, produceCount);
            inFS.close();

        } catch (

        FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
