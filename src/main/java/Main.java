public class Main {
    public static void main(String[] args) {

        Topic t1 = new Topic("OOPS",5);
        Topic t2 = new Topic("Threading",12);
        t1.incrementCount();
        System.out.println(t1.getName() + " mentions " + t1.getOccurrenceCount());
        System.out.println(t2.getName() + " mentions " + t2.getOccurrenceCount());

    }
}
