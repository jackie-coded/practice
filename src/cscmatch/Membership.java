package cscmatch;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import positionallist.*;

public class Membership implements Iterable<Member>, Serializable {
    private PositionalList<Member> mbrList;

    public Membership() {
        mbrList = new LinkedPositionalList<Member>();
    }

    public Member addMember(String name, int year) {
        Member member = new Member(name, year);
        mbrList.addLast(member);
        return member;
    }

    public Member findMember(String name) {
        for (Member mbr : mbrList) {
            if (mbr.getName().equals(name)) {
                return mbr;
            }
        }
        return null;
    }

    public String toString() {
        String result = "";
        for (Member mbr : mbrList) {
            result += mbr.getName() + "\n";
        }
        return result;
    }

    public Iterator<Member> iterator() {
        return mbrList.iterator();
    }

    // Both save and load demonstrate using the "try with resource" that was added
    // in JDK 8. This try takes care of calling the close method on file resources
    // even if an exception happens during file input or output. This form of try
    // allows but does not require any catch or finally statements.

    public void save(String fileName) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName);
                ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(this);
        }
    }

    // This is a static method that should be called using Membership.load
    public static Membership load(String fileName) throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream(fileName);
                ObjectInputStream ois = new ObjectInputStream(fis)) {
            Membership mbrshp = (Membership) ois.readObject();
            return mbrshp;
        }
    }
}
