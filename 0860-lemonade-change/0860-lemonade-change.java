class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n = bills.length;
        Stack<Integer> st5 = new Stack<>();
        Stack<Integer> st10 = new Stack<>();
        Stack<Integer> st20 = new Stack<>();
        // int total = 0;

        for(int i = 0; i<n; i++) {
            // 3 condition 
            // 1. it may be coin of 5 -> just increase total by 5 and put in stack of 5
            if(bills[i] == 5){
                // total = total + 5;
                st5.push(bills[i]);
            }


            // 1. it may be coin of 10
            if(bills[i] == 10){
                if(st5.size() >= 1){
                    st10.push(bills[i]);
                    st5.pop();
                    // total = total + 5;
                }else {
                    return false;
                }
            }
            
            // 1. it may be coin of 20
            if(bills[i] == 20) {
                if(st5.size() >= 1 && st10.size() >=1 ){
                    st5.pop();
                    st10.pop();
                    // total = total + 5;
                }
                else if(st5.size() >= 3) {
                    st5.pop();
                    st5.pop();
                    st5.pop();
                }
                else{
                    return false;
                }
            }


        }
        //final check 
        return true;

    }
}