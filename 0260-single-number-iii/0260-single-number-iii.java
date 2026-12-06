class Solution {
    public int[] singleNumber(int[] nums) {
        int xored=0;
        for(int num:nums){
            xored^=num;
        }
        int exbit=0;
        while(true){
            if((xored &1)==1){
                break;
            }
            xored=xored>>1;
            exbit++;
        }
        int setbit=0;
        int unsetbit=0;
        for(int num:nums){
            if(((num>>exbit)& 1)==1){
                setbit^=num;
            }
            else{
                unsetbit^=num;
            }
        }
        return new int[] {setbit,unsetbit};
        
    }
}