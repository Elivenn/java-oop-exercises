public class GradeCurveAnalyzer {
    public static void main(String[] args) {
        int[][] scores = {{80, 90, 70}, 
                                {60, 40, 50}, 
                                {100, 95, 85}};
        
        System.out.println("=== Before Curve ===");
        System.out.println();
        printReport(scores);
        System.out.println();
        curve(scores, 10);
        System.out.println();
        System.out.println("=== After Curve (+10) ===");
        System.out.println();
        printReport(scores);
        System.out.println();
        System.out.println();
        try {
            average(new int[0]);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }finally{
            System.out.println("Analysis finished.");
        }
    }
    
    public static double average (int [] row) throws IllegalArgumentException{
        if(row.length==0){
            throw new IllegalArgumentException("Array cannot be empty");
        }
        double sum=0;
        for(double x:row){
            sum+=x;
        }
        return (double)sum/row.length;
    }
    
    public static String getGrade(int score){
        switch (score/10) {
            case 10:
            case 9:
                return "A";
            case 8:
                return "B";
            case 7:
                return "C";
            case 6:
                return "D";
            default:
                return "F";
        }
    }
    
    public static String getGrade(double avg){
        int avgInt = (int)avg;
        return getGrade(avgInt);
    }
    
    public static void curve(int [][] scores, int points){
        for(int i = 0 ; i<scores.length;i++){
            for(int j = 0; j<scores[0].length;j++){
                scores[i][j] = scores[i][j]+points>100?100:scores[i][j]+points;
            }
        }
    }
    
    public static int [] bestPerExam(int [][] scores){
        int[] maxScores = new int[scores[0].length];
        for(int i = 0; i<scores[0].length;i++){
            int max = scores[0][i];
            for(int j = 0; j<scores.length;j++){
                if(scores[j][i]>max){
                    max=scores[j][i];
                }
            }
            maxScores[i]=max;
        }
        return maxScores;
    }
    
    public static void printReport(int [][] scores){
       for(int i  =0 ; i<scores.length;i++){
           double avg = average(scores[i]);
           String grade = getGrade(avg);
           System.out.println("Student " + (i+1) + ": " + String.format("%.2f", avg) + " -> " + grade);
       }
        System.out.print("Best per exam: ");
        int[] bests = bestPerExam(scores);
        for(int b:bests){
            System.out.print(b + " ");
        }
    }
}
