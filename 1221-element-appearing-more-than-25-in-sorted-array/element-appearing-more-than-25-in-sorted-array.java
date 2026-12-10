class Solution {
    public int findSpecialInteger(int[] arr) {
        int n=arr.length;
        int a=n/4;
        for(int i=0;i<arr.length-a;i++){
            if(arr[i]==arr[i+a]) return arr[i];
        }
        return arr[arr.length-1];
    }
}