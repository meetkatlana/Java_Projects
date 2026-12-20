package org.example;

public class Member_Data {
    private int member_id;
    private String member_name;

    public Member_Data(int member_id, String member_name) {
        this.member_id = member_id;
        this.member_name = member_name;
    }

    public int getMember_id() {
        return member_id;
    }

    public String getMember_name() {
        return member_name;
    }
}
