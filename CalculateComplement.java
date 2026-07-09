//File is used to calculate the complements
//r = base, N = number, and n = number of digits in the number
//The formula used to calculate r's complement is: r^n - N

public class CalculateComplement {
    //we use 'String' and 'String Nvalue' bc we want to use hexadecimal values as well
    public String findComplement (int r, int n, String Nvalue){
        
        //convert N (base) to a long integer. 'long' is similar to float, double, and int
        /*we use a long integer bc it represents a 64-bit with two's complement.
        in addition, we need to assume that a user will input large values*/
        long N = Long.parseLong(Nvalue, r);

        //calulate r^n
        long rn = (long) Math.pow(r, n);
        //now calculate the -N portion of the formula
        long complementResult = rn - N;

        //convert to the original base input
        //toUpperCase() is used for hexadecimal values
        return Long.toString(complementResult,r).toUpperCase();
    }
}
