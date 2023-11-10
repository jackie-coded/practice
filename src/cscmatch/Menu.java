package cscmatch;

import java.util.Scanner;

public class Menu {
    private Membership mbrshp;
    private java.util.Scanner scnr;
    private boolean running;
    private boolean unsavedChanges;

    public Menu() {
        mbrshp = new Membership();
        scnr = new Scanner(System.in);
        running = true;
        unsavedChanges = false;
    }

    public void run() {
        System.out.println("Menu will appear here");
    }

    private void doLoadMembers() {
        System.out.println("Load Members");
    }

    private void doSaveMembers() {
        System.out.println("Save Members");
    }

    private void doListAllMembers() {
        System.out.println("List All Members");
    }

    private void doAddMember() {
        System.out.println("Add Member");
    }

    private void doRemoveMember() {
        System.out.println("Remove Member");
    }

    private void doListMember() {
        System.out.println("List Member");
    }

    private void doAddInterest() {
        System.out.println("Add Interest");
    }

    private void doQuit() {
        System.out.println("Quit");
        running = false;
    }

    private int getBoundedInt(String prompt, int min, int max) {
        int result;
        while (true) {
            System.out.println(prompt);
            if (scnr.hasNextInt()) {
                result = scnr.nextInt();
                scnr.nextLine();
                if (result >= min && result <= max) {
                    return result;
                }
                System.out.printf("Number must be between %d and %d and %d\n", min, max);
            } else {
                System.out.println("That is not a number");
                scnr.nextLine();
            }
        }
    }
}
