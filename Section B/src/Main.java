import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // prompting the user
        Scanner scanner=new Scanner(System.in);
        // declaring the array
        String [] batsmen={"Jacques Kallis","Hashim Amla","AB DE Villiers"};
        String[]  stadium={"Kingsmeads","St Georges","Wanderers"};
        int[][] runs= new int [batsmen.length][stadium.length];
        // printing the headings
        System.out.println(" SA CRICKET APPLICATION");
        System.out.println(" KINGSMEAD,\"ST GEORGES \", \"WANDERERS\"");
        for (int i = 0; i < stadium.length; i++) {
            for (int i = 0; i < batsmen.length; i++) {
                runs[i][j]=input.nextIn();

            }
            System.out.println();
            for (int j = 0; j < batsmen.length; j++) {
                for (int j = 0; j < stadium.length; j++) {
                    System.out.println(batsmen[i]+" runs scored at"+stadium[j]+":"+ runs[i][j]);

                }
                System.out.println("  total runs at the stadium");
                int [] stadiumsTotals = new int [stadium.length];
                int maxRuns =0;
                String topStadium="";
                for (int j = 0; j < stadium.length; j++) {
                    int totals =0;
                    for (int i = 0; i < batsmen.length; i++) {
                        totals+ runs[i][j];
                        stadiumsTotals[j]=totals;
                        System.out.println(stadium[j]+":"+ totals);
                        if (totals > maxRuns) {
                            maxRuns=totals;
                            topStadium=stadium[j];
                        }
                        System.out.println(" Stadiums wi the most high runs:"+topStadium+"("+"runs)");

                    }

                }

                }

            }
        }
    }
}