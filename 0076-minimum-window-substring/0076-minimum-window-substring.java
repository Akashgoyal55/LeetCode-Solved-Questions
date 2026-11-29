class Solution {
    public String minWindow(String s, String t) {

        //base case
        if(t.length()>s.length() || t.length()==0){
            return "";
        }

        //using sliding window as a string is given and asking substring

        //hashmap to store the required, from s
        HashMap<Character, Integer> required = new HashMap<>();

        //hashmap to store the window
        HashMap<Character, Integer> window = new HashMap<>();

        //count freq of chars in t
        for(int i=0; i<t.length(); i++){
            char ch = t.charAt(i);
            required.put(ch, required.getOrDefault(ch, 0)+1);
        }
        
        int start = 0;
        int matched = 0;

        //no. of unique chars we needed to satisfy
        int needed = required.size();

        //store the smallest valid window
        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        //expand the window using the right pointer
        for(int end=0; end<s.length(); end++){
            char ch = s.charAt(end);

            //add the current char to the window
            window.put(ch, window.getOrDefault(ch, 0)+1);

            //check if the req frq if satisfied
            if(required.containsKey(ch) && window.get(ch).intValue()==required.get(ch).intValue()){
                matched++;
            }

            //shrink the window while requirements are satisfied
            while(matched==needed){

                //calculate the current window length
                int currentLength = end-start+1;

                //update the smallest valid window
                if(currentLength<minLength){
                    minLength = currentLength;
                    startIndex = start;
                } 

                //get the char we are removing
                char leftChar = s.charAt(start);

                //remove one occurence from the window
                window.put(leftChar, window.get(leftChar)-1);

                //check if the req freq is no longer satisfied
                if(required.containsKey(leftChar) && window.get(leftChar)<required.get(leftChar)){
                    matched--;
                }

                //shrink the window from the left
                start++;

            }
        }

        //if no valid window found
        if(minLength == Integer.MAX_VALUE){
            return "";
        }

        //return the smallest valid substring
        return s.substring(startIndex, startIndex+minLength);
    }
}