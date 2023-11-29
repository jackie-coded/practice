package cscmatch;

import java.io.IOException;
import java.util.Iterator;
import java.util.Scanner;

import positionallist.LinkedPositionalList;
import positionallist.PositionalList;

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
        // add any variables you need here (you may not need any)
        String prompt = "Menu:\n" + "1. Load the Members\n" + "2. Save the Members\n" + "3. List All Members\n"
                + "4. Add a Member\n" + "5. Remove a Member\n" + "6. List Member\n"
                + "7. Add an Interest to a Member\n" + "8. Quit";

        while (running) {
            // add menu logic here (see below for details)
            switch (getBoundedInt(prompt, 1, 8)) {
                case 1:
                    doLoadMembers();
                    break;
                case 2:
                    doSaveMembers();
                    break;
                case 3:
                    doListAllMembers();
                    break;
                case 4:
                    doAddMember();
                    break;
                case 5:
                    doRemoveMember();
                    break;
                case 6:
                    doListMember();
                    break;
                case 7:
                    doAddInterest();
                    break;
                case 8:
                    doQuit();
                    break;
            }
        }
    }

    private void doLoadMembers() {
        System.out.println("Load Members");
        System.out.println("Enter filename: ");
        String fileName = scnr.nextLine();
        if (fileName.equals("")) {
            return;
        }

        try {
            mbrshp = Membership.load(fileName);
            unsavedChanges = false;
            System.out.println("Load successful");
        } catch (IOException e) {
            System.out.println("Load failed: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }
    }

    private void doSaveMembers() {
        System.out.println("Save Members");
        System.out.println("Enter filename: ");
        String fileName = scnr.nextLine();
        if (fileName.equals("")) {
            return;
        }

        try {
            mbrshp.save(fileName);
            unsavedChanges = false;
            System.out.println("Save successful");
        } catch (IOException e) {
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    private void doListAllMembers() {
        System.out.println("List All Members");
        System.out.println(mbrshp);
    }

    private void doAddMember() {
        String errMsg;
        System.out.println("Add Member");
        System.out.print("Name: ");
        String name = scnr.nextLine();
        Member mbr = mbrshp.findMember(name);
        if (mbr != null) {
            System.out.println("That member already exists");
            return;
        }
        errMsg = Member.validateName(name);
        if (errMsg != null) {
            System.out.println(errMsg);
            return;
        }
        int year = getBoundedInt("Year: ", Member.MIN_YEAR, Member.MAX_YEAR);
        mbrshp.addMember(name, year);
        unsavedChanges = true;
    }

    private void doRemoveMember() {
        System.out.println("Remove Member");
        System.out.print("Enter member name: ");
        String name = scnr.nextLine();
        Iterator<Member> iter = mbrshp.iterator();
        while (iter.hasNext()) {
            Member member1 = iter.next();
            if (member1.getName().equals(name)) {
                System.out.println("Found " + name);
                iter.remove();
                System.out.println("Removed " + name);
                unsavedChanges = true;
                return;
            }
        }
        System.out.println("Could not find member" + name);
    }

    private void doListMember() {
        System.out.println("List Member");
        System.out.print("Enter member name: ");
        String name = scnr.nextLine();
        Member mbr = mbrshp.findMember(name);
        if (mbr == null) {
            System.out.println("User could not be found");
            return;
        } else {
            System.out.println(mbr);
        }

        // use a linked positional list for compatibility
        PositionalList<Compatibility> cmptList = new LinkedPositionalList<Compatibility>();
        // Use membership iterator to iterate through all the members
        for (Member otherMbr : mbrshp) {
            // dont have to remove it if you never add it
            // remove compatibility for its own member
            if (otherMbr == mbr) {
                continue;
            }
            // Create compatibility object for my member (the one you are listing) against
            // all the other members
            Compatibility compatibility = new Compatibility(mbr, otherMbr);
            // store those into LinkedPositionalList
            cmptList.addOrdered(compatibility);
        }

        System.out.println("Top 5 Matches:");
        int count = 0;
        for (Compatibility cmpt : cmptList) {
            count++;
            if (count > 5) {
                continue;
            }
            System.out.println(count + ". " + cmpt.toString());
        }
        System.out.println();
    }

    private void doAddInterest() {
        String errMsg;
        System.out.println("Add Interest");
        System.out.print("Enter member name: ");
        String name = scnr.nextLine();
        Member mbr = mbrshp.findMember(name);
        if (mbr == null) {
            System.out.println("That member does not exist");
            return;
        }
        System.out.print("Topic: ");
        String topic = scnr.nextLine();
        errMsg = Interest.validateTopic(topic);
        if (errMsg != null) {
            System.out.println(errMsg);
            return;
        }
        int level = getBoundedInt("Level: ", Interest.MIN_LEVEL, Interest.MAX_LEVEL);
        mbr.addInterest(topic, level);
        unsavedChanges = true;
    }

    private void doQuit() {
        System.out.println("Quit");
        // if there are unsaved changes warn the users
        if (unsavedChanges) {

            System.out.println("There are unsaved changes. Are you sure you want to quit? (Y/N)");
            String input = scnr.nextLine();
            // If N cancel the quit and return the user to the main menu
            if (input.equalsIgnoreCase("N")) {
                return;
            }
        }
        // if Y or any other letter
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
                System.out.printf("Number must be between %d and %d\n", min, max);
            } else {
                System.out.println("That is not a number");
                scnr.nextLine();
            }
        }
    }
}
