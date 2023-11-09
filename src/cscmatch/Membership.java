package cscmatch;

import positionallist.*;

public class Membership {
    private PositionalList<Member> mbrList;

    public Membership() {
        mbrList = new LinkedPositionalList<Member>();
    }

    public Member addMember(String name, int year) {
        Member member = new Member(name, year);
        mbrList.addLast(member);
        return member;
    }

}
