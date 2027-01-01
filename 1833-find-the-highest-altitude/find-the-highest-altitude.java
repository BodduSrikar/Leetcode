class Solution {
    public int largestAltitude(int[] gain) {
        int []pre=new int[gain.length];
        pre[0]=gain[0];
        for(int i=1;i<gain.length;i++){
            pre[i]=gain[i]+pre[i-1];
        }
        int res=pre[0];
        for(int i=0;i<pre.length;i++){
            if(pre[i]>res) res=pre[i];
        }
        if(res<=0) res=0;
        return res;
    }
}