package BuPashaTugas;

public class teacherTes {
    public static void main(String[] args) {
        teacher t1 = new teacher("Math", "Budi", 4000000, 25);
        t1.printTeacherInfo();

        teacher t2 = new teacher("PKN", "Siti", 4500000, 35);
        t2.printTeacherInfo();

        teacher t3 = new teacher("PENJAS", "Agus", 5000000, 45);
        t3.printTeacherInfo();
    }
}
