package Supervision3;

public class Question1 {
    static int count = 0;
    static void print(String name) {
        IO.println("hello " + name);
    }
    public void main(String[] args) {
        IO.println(Question1.count); // 0
        Question1.print("Claire"); // hello Claire
        Question1 a = new Question1();
        a.count += 1;
        IO.println(Question1.count); // 1

    }
}
