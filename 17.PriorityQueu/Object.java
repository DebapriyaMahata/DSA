import java.util.PriorityQueue;

public class Object {
     static class Student implements Comparable<Student>{
        String name;
        int age;
        public Student(String name,int age){
            this.name=name;
            this.age=age;

        }
        @Override
        public int compareTo(Student s2){
            return this.age-s2.age;
        }
     }
    public static void main(String[] args) {
        PriorityQueue<Student> pq=new PriorityQueue<>();
        pq.add(new Student("A", 12));
        pq.add(new Student("B", 10));
        pq.add(new Student("C", 8));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().name+"=>"+pq.peek().age);
            pq.remove();
        }
    }
}