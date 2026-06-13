public class Main {
    public static void main(String[] args) {

        topic t1 = new topic("OOPS",5);
        topic t2 = new topic("Threading",12);
        t1.incrementCount();
        System.out.print(t1.getName()+"mentions"+t1.getOccuranceCount());
        System.out.print(t2.getName()+"mentions"+t2.getOccuranceCount());

    }
}