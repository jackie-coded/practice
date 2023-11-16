package cscmatch;

import java.util.Iterator;
import positionallist.*;

public class Membership implements Iterable<Member> {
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
}
