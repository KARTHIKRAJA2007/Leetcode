class Solution {
    public String reverseOnlyLetters(String s) {
        int left=0,right=s.length()-1;
        char[] arr = s.toCharArray();
        while(left<right){
            while(left<right && !Character.isAlphabetic(arr[left])) left++;
            while(left<right && !Character.isAlphabetic(arr[right])) right--;
            if(left<right){
                char temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
            
        }
        return new String(arr);
    }
}