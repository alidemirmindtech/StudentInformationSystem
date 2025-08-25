package org.alibarandemir;

public class Student {
    private String name;
    private String stuNo;
    private int classes;
    private Course mat;
    private Course fizik;
    private Course kimya;
    private double avarage;
    private boolean isPass;

    Student(String name, int classes, String stuNo, Course mat,Course fizik,Course kimya) {
        this.name = name;
        this.classes = classes;
        this.stuNo = stuNo;
        this.mat = mat;
        this.fizik = fizik;
        this.kimya = kimya;
        calcAvarage();
        this.isPass = false;
    }


    public void addNote(int mat, int fizik, int kimya){
        if(isNoteTrueInterval(mat)){
            this.mat.setNote(mat);
        }
        if(isNoteTrueInterval(fizik)){
            this.fizik.setNote(fizik);
        }
        if(isNoteTrueInterval(kimya)){
            this.kimya.setNote(kimya);
        }
    }

    public void isPassed(){
        this.isPass = isCheckPass();
        System.out.println("Öğrenci : " + this.name);
        System.out.println("Matematik Notu : " + this.mat.getNote());
        System.out.println("Fizik Notu : " + this.fizik.getNote());
        System.out.println("Kimya Notu : " + this.kimya.getNote());
        System.out.println("Ortalama : " + this.avarage);
        if (this.isPass) {
            System.out.println("Sınıfı Geçti. ");
        } else {
            System.out.println("Sınıfta Kaldı.");
        }
    }
    public void calcAvarage() {
        this.avarage = (this.fizik.getNote() + this.kimya.getNote() + this.mat.getNote()) / 3;
    }

    public boolean isCheckPass() {
        calcAvarage();
        return this.avarage > 55;
    }

    public boolean isNoteTrueInterval(int note){
        if(note>=0 && note<=100) {
            return true;
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStuNo() {
        return stuNo;
    }

    public void setStuNo(String stuNo) {
        this.stuNo = stuNo;
    }

    public int getClasses() {
        return classes;
    }

    public void setClasses(int classes) {
        this.classes = classes;
    }

    public Course getMat() {
        return mat;
    }

    public void setMat(Course mat) {
        this.mat = mat;
    }

    public Course getFizik() {
        return fizik;
    }

    public void setFizik(Course fizik) {
        this.fizik = fizik;
    }

    public Course getKimya() {
        return kimya;
    }

    public void setKimya(Course kimya) {
        this.kimya = kimya;
    }

    public double getAvarage() {
        return avarage;
    }

    public void setAvarage(double avarage) {
        this.avarage = avarage;
    }

    public boolean isPass() {
        return isPass;
    }

    public void setPass(boolean pass) {
        isPass = pass;
    }
}
