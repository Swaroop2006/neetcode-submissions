class Solution {
    public String multiply(String num1, String num2) {
        int m = num1.length();
        int n = num2.length();
        int[] res = new int[m+n];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                int dig1 = num1.charAt(i) - '0';
                int dig2 = num2.charAt(j) - '0';
                int product = dig1 * dig2;
                int sum = product + res[i+j+1];
                res[i+j+1] = sum%10;
                res[i+j] += sum/10;

            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while(i<res.length && res[i] == 0){
            i++;
        }
        if(i == res.length){
            return "0";
        }
        while(i<res.length){
            sb.append(res[i]);
            i++;
        }
        return sb.toString();
    }
}
