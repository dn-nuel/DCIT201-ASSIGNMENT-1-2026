public class AverageCalculator{

    //Version 1
    public double calculateClassAverage(double firstScore,double secondScore){

        double total = firstScore + secondScore;
        double average =total/2.0;
        return average;



    }

    //Version 2
    public double calculateClassAverage(double s1,double s2, double s3){

        double sum= s1+s2+s3;
        double avg = sum/3.0;
        return avg;


    }
      //Version 3
    public double calculateClassAverage(double[] scorelist){

        if (scorelist== null ){
            return 0.0;


        }


        if (scorelist.length ==   0){
            System.out.println("No average scores available");

            return 0.0;

        }

        double runningTotal = 0.0;
        for (int i = 0; i < scoreList.length; i++) {
            runningTotal = runningTotal + scoreList[i];
        }


        double result = runningTotal / scoreList.length;
        return result;
    }








}


