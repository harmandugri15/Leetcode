class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> hmap=new HashMap<>();
        hmap.put('I',1);
        hmap.put('V',5);
        hmap.put('X',10);
        hmap.put('L',50);
        hmap.put('C',100);
        hmap.put('D',500);
        hmap.put('M',1000);

        int prev=0;
        int result=0;
        for(int i=s.length()-1;i>=0;i--){
            int num=hmap.get(s.charAt(i));
            if(num<prev){
                result-=num;
            }
            else{
                result+=num;
            }
            prev=num;
        }
        return result;
    }
}