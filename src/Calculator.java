public class Calculator {
    public int checkBiggerNumber(int first, int second){
        if(first > second){
            return first;
        }
        else{
            return second;
        }
    }

    public String textAndNumberCompare(String text, int first){
        if(text.equals("FastTrackIT") && first <= 3){
            return text + " " +first;
        }
        else{
            if(!text.equals("FastTrackIT") && first >= 4){
                return first + " " +text;
            }
            else{
                return "No conditions met";
            }
        }
    }

    public String textCompare(String text){
        if(text.equals("FastTrackIT")){
            return "Learning Text Comparison";
        }
        else{
            return "Got to try some more";
        }
    }

    public String snowCompare(int first) {
        if (first >= 8 || first == 6) {
            return ("The amount of snow this winter was(cm): " +first);
        } else {
            return ("The forecast snow is(cm): " +first);
        }
    }

    public String moreCompare(int first){
        if(first > 3 && first != 4){
            return "The number is greater than 3 and not equal to 4.";
        }
        else if(first == 4){
            return "The number is equal to 4.";
        }
        else if(first < 3){
            return "The number is lower than 3.";

        } return "No conditions met";
    }

    public Boolean isNumberEven(int first){
        if(first % 2 == 0){
            return true;
        }
        else{
            return false;
        }
    }

    public Boolean isEligibleToVote(int first){
        if(first >= 18){
            return true;
        }
        else{
            return false;
        }
    }

    public int checkBigNumOutOf3 (int first, int second, int third){
        if (first > second && first > third){
            return first;
        } else if (second > first && second > third){
            return second;
        } else{
            return third;
        }
    }
}

