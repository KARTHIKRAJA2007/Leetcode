class Solution {
    public int findSpecialInteger(int[] arr) {
        int c=0,num=arr[0];
        for(int a : arr){
            if(a==num) c++;
            else{
                c=1;
                num=a;
            }
            if(c>arr.length/4) return a;
        }
        return arr[arr.length-1];
    }
}