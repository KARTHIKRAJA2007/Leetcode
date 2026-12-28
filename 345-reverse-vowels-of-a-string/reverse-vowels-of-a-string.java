class Solution {
    private boolean vowel(char ch) {return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='I' || ch=='A' || ch=='E' || ch=='O' || ch=='U';}
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int left = 0,right = arr.length-1;
        while(left<right){
            while(left<right && !vowel(arr[left])) left++;
            while(left<right && !vowel(arr[right])) right--;
            if(left<right){
                char temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
            else break;
        }
        return new String(arr);
    }
}