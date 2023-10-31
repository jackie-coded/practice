package shop;

import queue.ArrayQueue;
import queue.QueueInterface;
import queueexamples.Customer;

public class Shop {
    // 4 queques for each area
    QueueInterface<String> DairyQueue = new ArrayQueue<>();
    QueueInterface<String> DeliQueue = new ArrayQueue<>();
    QueueInterface<String> FrozenQueue = new ArrayQueue<>();
    QueueInterface<String> ProduceQueue = new ArrayQueue<>();

    // Reads the file
    // add items to appropiate queue
    String inputFileName = "shopitems.txt";
    String outputFileName = "shoplist.txt";

    // If area does not exist print warning

    // Once items are read create new text file to print out formatted list

    // Allowed to add throws IOException

    // Extra Credit

}
