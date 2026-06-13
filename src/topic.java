public class topic {
    private String name;
    private int occuranceCount;
    public topic(String name , int occuranceCount){
        this.name =name;
        this.occuranceCount = occuranceCount;
    }
    public void incrementCount(){
        this.occuranceCount++;
    }
    public String getName(){
        return name;
    }
    public int getOccuranceCount(){
        return occuranceCount;
    }


}
