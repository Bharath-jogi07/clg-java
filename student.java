package module4;

class Student {
    int roll;

    Student(int roll) {
        this.roll = roll;
    }

    public boolean equals(Object o) {
        Student s = (Student) o;
        return this.roll == s.roll;
    }

    public int hashCode() {
        return roll;
    }
}
