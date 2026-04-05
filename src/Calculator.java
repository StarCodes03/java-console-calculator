import java.util.ArrayList;

public class Calculator {

    private ArrayList<String> history;

    public Calculator() {
        history = new ArrayList<>();
    }

    public void printHistory(){
        if(history.isEmpty()){
            System.out.println("No history available");
        }
        for(String h : history){
            System.out.println(h);
        }
    }

    public void deleteHistory(){
        history.clear();
        System.out.println("History cleared");
    }

    public double add(double... numbers){
        double sum = 0;
        String expression = "";
        for(int num=0; num<numbers.length; num++){
            expression += numbers[num];
            if(num<numbers.length-1){
                expression+=" + ";
            }
            sum+=numbers[num];
        }
        expression+= " = " + sum;
        this.history.add(expression);
        return sum;
    }

    public double subtract(double... numbers){
        if(numbers.length==0){
            return 0;
        }
        double difference=numbers[0];
        String expression = "" + numbers[0];
        for(int num=1; num<numbers.length; num++){
            expression +=" - " + numbers[num];
            difference-=numbers[num];
        }
        expression+= " = " + difference;
        this.history.add(expression);
        return difference;
    }

    public double multiply(double... numbers){
        double product = 1;
        String expression = "";
        for(int num=0; num<numbers.length; num++){
            expression += numbers[num];
            if(num<numbers.length-1){
                expression+=" * ";
            }
            product*=numbers[num];
        }
        expression+= " = " + product;
        this.history.add(expression);
        return product;
    }

    public double divide(double... numbers){
        if(numbers.length==0){
            return 0;
        }
        double division=numbers[0];
        String expression = ""+numbers[0];
        for(int num=1; num<numbers.length; num++){
            if(numbers[num]==0){
                System.out.println("Cannot divide by zero");
                return 0;
            }
            expression+=" / " + numbers[num];
            division/=numbers[num];
        }
        expression+= " = " + division;
        this.history.add(expression);
        return division;
    }
}
