package shop;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import queue.ArrayQueue;
import queue.QueueInterface;

public class Shop {
    public static void main(String[] args) throws IOException {
        // 4 queues for each area
        QueueInterface<String> DairyQueue = new ArrayQueue<>();
        QueueInterface<String> DeliQueue = new ArrayQueue<>();
        QueueInterface<String> FrozenQueue = new ArrayQueue<>();
        QueueInterface<String> ProduceQueue = new ArrayQueue<>();

        // Input file and output file
        String inputFileName = "shopitems.txt";
        String outputFileName = "shoplist.txt";

        FileInputStream fis = null;
        Scanner inFS = null;
        FileOutputStream fos = null;
        PrintWriter outFS = null;

        fis = new FileInputStream(inputFileName);
        inFS = new Scanner(fis);
        fos = new FileOutputStream(outputFileName);
        outFS = new PrintWriter(fos);

        // 16 equal signs
        final String SEP = "================";

        int dairyCount = 0;
        int deliCount = 0;
        int frozenCount = 0;
        int produceCount = 0;

        // adds items to appropiate queue
        while (inFS.hasNext()) {
            String category = "";
            category = inFS.next().strip();
            String item = "";

            // if item is in one of the categories enter in the corresponding queue
            switch (category) {
                case "dairy":
                    item = inFS.nextLine().strip();
                    DairyQueue.enqueue(item);
                    dairyCount++;
                    break;
                case "deli":
                    item = inFS.nextLine().strip();
                    DeliQueue.enqueue(item);
                    deliCount++;
                    break;
                case "frozen":
                    item = inFS.nextLine().strip();
                    FrozenQueue.enqueue(item);
                    frozenCount++;
                    break;
                case "produce":
                    item = inFS.nextLine().strip();
                    ProduceQueue.enqueue(item);
                    produceCount++;
                    break;
                default:
                    item = inFS.nextLine();
                    System.out.println(category + " is not a valid area of the store," + item + " skipped");
            }

        }
        // Once items are read create new text file to print out formatted list
        outFS.printf("%-18s  %-18s  %-18s  %-18s\n", "Dairy", "Deli", "Frozen", "Produce");
        outFS.printf("%-18s  %-18s  %-18s  %-18s\n", SEP, SEP, SEP, SEP);

        // while queues are not empty
        while (!DairyQueue.isEmpty() || !DeliQueue.isEmpty() || !FrozenQueue.isEmpty()
                || !ProduceQueue.isEmpty()) {

            String dairyItem = "";
            String deliItem = "";
            String frozenItem = "";
            String produceItem = "";

            // if queue is empty enter empty string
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

            outFS.printf("%-18s  %-18s  %-18s  %-18s\n", dairyItem, deliItem, frozenItem, produceItem);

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
        // print count
        outFS.printf("%-18s  %-18s  %-18s  %-18s\n", SEP, SEP, SEP, SEP);
        outFS.printf("%-18s  %-18s  %-18s  %-18s\n", dairyCount, deliCount, frozenCount, produceCount);

        // close scanners
        inFS.close();
        outFS.close();
    }
}
