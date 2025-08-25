package org.alibarandemir;

public class Course {
    private String name;
    private String code;
    private String prefix;
    private int note;

    private Teacher teacher;


    public Course(String name, String code, String prefix) {
        this.name = name;
        this.code = code;
        this.prefix = prefix;
        this.note = 0;
    }


    public void addTeacher(Teacher teacher){
        if(teacher.getBranch().equals(this.prefix)){
            this.teacher=teacher;
        }
        else{
            System.out.println("kaydedemezsin..");
        }

    }


    public int getNote() {
        return note;
    }

    public void setNote(int note) {
        this.note = note;
    }
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
