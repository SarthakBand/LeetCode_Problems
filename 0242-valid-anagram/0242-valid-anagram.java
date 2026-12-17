class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arr1 = new char[s.length()];
        char[] arr2 = new char[t.length()];

        if( arr1.length != arr2.length){
            return false;
        }

        for(int i=0; i<arr1.length;i++){
            arr1[i] = s.charAt(i);
        }

        for(int i=0; i<arr2.length;i++){
            arr2[i] = t.charAt(i);
        }

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for(int i=0; i<arr1.length;i++){
            if(arr1[i] != arr2[i]){
                return false;
            }
        }

        return true;



    }
}