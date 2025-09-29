public class CricketRunsScores extends Cricket{
    public CricketRunsScores(String name, String stadiumName, int totalRunsScored) {
        super(name, stadiumName, totalRunsScored);
    }

    @Override
    public String getBatsman() {
        return null;
    }

    @Override
    public String getStadium() {
        return null;
    }

    @Override
    public int getRunsScored() {
        return 0;
    }
        // implementing the methods
    public void printReport () {
        System.out.println("BATSMANS RUNS SCORED REPORT");
        System.out.println("******************************************************");
        System.out.println("name:"+getName());
        System.out.println("stadium:"+ getStadium());
        System.out.println("totalRunsScored"+getRunsScored());

        }
    }