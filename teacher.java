package BuPashaTugas;

public class teacher {
    String subject;
    String name;
    double salary;
    int age;

    public teacher() {
        subject = "Math";
        name = "Mr. John";
        salary = 50000.0;
        age = 40;
    }
        public teacher(String subject, String name, double salary, int age) {
            this.subject = subject;
            this.name = name;
            this.salary = salary;
            this.age = age;
        }
    
        public String getSubject() {
            return subject;
        }
    
        public String getName() {
            return name;
        }
        public double getSalary() {
            return salary;
        }
        public int getAge() {
            return age;
        }
        public void setSubject(String subject) {
            this.subject = subject;
        }
        public void setName(String name) {
            this.name = name;
        }
        public void setSalary(double salary) {
            this.salary = salary;
        }
        public void setAge(int age) {
            this.age = age;
        }

        public void printTeacherInfo() {
            System.out.println("Subject: " + subject);
            System.out.println("Name: " + name);
            System.out.println("Salary: " + salary);
            System.out.println("Age: " + age);
        }
    
        public int compare() {
            if (age > 30) {
                return 1;
            }
            return 0;
        }
    }