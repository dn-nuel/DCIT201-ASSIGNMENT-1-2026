public class GradeReport {
    public void executeGradeReport(double score){

        if  (!validateScore(score)){
            System.out.println("Invalid score");
            return;
        }




        char letterGrade = calculateLetterGrade(score);

        displayPerformanceMessage(letterGrade);

    }





    private boolean validateScore(double score){

        return score >= 0 && score <=100;


    }



    private char calculateLetterGrade(double score){
        if (score >= 80){
            return 'A' ;

        }else if (score >= 70) {
            return 'B' ;

        }else if (score >= 60) {
            return 'C' ;

        }else if (score >= 50){
            return 'D' ;

        }else if (score >= 40){
            return 'E' ;

        }else return 'f' ;

    }


    private void displayPerformanceMessage(char grade){

        switch(grade){

            case 'A':
                System.out.println("Excellent work done");
                break;


            case 'B':
                System.out.println("Well done");
                break;

            case 'C':
                System.out.println("Average Performance");
                break;

            case 'D':
                System.out.println("Passed.You can do better");
                break;

            case 'E'
                System.out.println("You almost failed.Sit up");
                break;

            case 'F':
                System.out.println("Failed.you lie bad");
                break;


        }


    }


}
