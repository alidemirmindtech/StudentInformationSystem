package org.alibarandemir;


public class Main {
    public static void main(String[] args) {

        Course mat = new Course("Matematik", "MAT", "MAT");
        Course fizik = new Course("Fizik", "FZK", "FZK");
        Course kimya = new Course("Kimya", "KMY", "KMY");

        Teacher t1 = new Teacher("Erdinç Hoca", "11", "MAT");
        Teacher t2 = new Teacher("Alper Hoca", "11", "FZK");
        Teacher t3 = new Teacher("Elif Hoca", "11", "KMY");

        mat.addTeacher(t1);
        fizik.addTeacher(t2);
        kimya.addTeacher(t3);

        Student s1 = new Student("Ali Baran", 3, "129", mat, fizik, kimya);
        s1.addNote(10,20,40);
        s1.isPassed();



    }
}