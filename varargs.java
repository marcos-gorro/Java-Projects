public class varargs {
    public static void main(String[] args){

        //Varargs = allow a method to accept a varying # of arguements
        //          makes methods more flexible, no need for overloaded methods
        //          java will pack arguemnts into an array
        //          ... (ellipsis)
        System.out.println(average());
    }

    static int add(int... numbers){
        
        int sum = 0;

        for(int number : numbers){
            sum+= number;
        }
        return sum;
    }

    static double average(double... numbers){
        double sum = 0;

        if(numbers.length == 0 ){
            return 0;
        }else {
            for(double number: numbers){
                sum+=number;
            }
            return sum / numbers.length;
        }
    }
}
