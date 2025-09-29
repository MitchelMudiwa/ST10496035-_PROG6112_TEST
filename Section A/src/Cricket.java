public abstract class Cricket implements ICricket {
    // attributes
    private String name;
    private  String stadiumName;
    private int totalRunsScored;
    // constructions
    public Cricket( String name, String stadiumName,int totalRunsScored){
        this.name=name;
        this.stadiumName=stadiumName;
        this.totalRunsScored=totalRunsScored;
    }
    // getters

    public String getName() {
        return name;
    }

    public String getStadiumName() {
        return stadiumName;
    }
    public int getTotalRunsScored(){
        return totalRunsScored;
    }
}
