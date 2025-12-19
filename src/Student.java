public class Student {
     String name;
     int age;
     double writeWord;

    public Student(String name, int age, double writeWord) {
        this.name = name;
        this.age = age;
        this.writeWord = writeWord;
    }

    public void studentInfo(){
        System.out.println("Name: "+name+"\nAge: "+age+"\nWrite word: "+writeWord);
    }

    public void rules() {
        if (age < 16) {
            System.out.println(name + " не может учится в этом курсе!");
            this.writeWord=0;
        }else {
            this.writeWord=writeWord;
        }
    }

}
