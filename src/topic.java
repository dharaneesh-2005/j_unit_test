public class Topic {
    private String name;
    private int occurrenceCount;
    public Topic(String name , int occurrenceCount){
        this.name =name;
        this.occurrenceCount = occurrenceCount;
    }
    public void incrementCount(){
        this.occurrenceCount++;
    }
    public String getName(){
        return name;
    }
    public int getOccurrenceCount(){
        return occurrenceCount;
    }


}
