class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int left = 0,right = arr.length-1;
        HashSet<Character> set = new HashSet(Set.of('a','e','i','o','u','A','E','I','O','U'));
        while(left<right){
            while(left<right && !set.contains(arr[left])) left++;
            while(left<right && !set.contains(arr[right])) right--;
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