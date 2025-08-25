package org.alibarandemir;

public class Teacher {

    private String name;
    private String mpno;
    private String branch;


    public Teacher(String name,String mpno,String branch){
        this.name=name;
        this.mpno=mpno;
        this.branch=branch;
    }

    public String getMpno() {
        return mpno;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMpno(String mpno) {
        this.mpno = mpno;
    }



}
