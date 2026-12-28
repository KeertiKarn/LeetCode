class Solution {
    public int minLights(int[] lights) {
       int n= lights.length;
       ArrayList<int[]> arr= new ArrayList<>();
       for(int i=0;i<lights.length;i++){
        if(lights[i]>0){
            int start= Math.max(0,i-lights[i]);
            int end= Math.min(n-1,i+lights[i]);
            int[] temp= new int[2];
            temp[0]=start;
            temp[1]=end;
            arr.add(temp);
        }
       }
       arr= merge(arr);
       int ans=0;

       if(arr.isEmpty()) return (n+2)/3;
        
        // Gap before first interval
        int gap = arr.get(0)[0];
        ans += (gap + 2) / 3;

       //gap between intervals
       for(int i = 0; i < arr.size()-1; i++) {
    gap = arr.get(i+1)[0] - arr.get(i)[1] - 1;
    ans += (gap + 2) / 3;
}
       
        // Gap after last interval
        gap = n - 1 - arr.get(arr.size() - 1)[1];
        ans += (gap + 2) / 3;

       return ans;
    }
    public ArrayList<int[]> merge(ArrayList<int[]> intervals) {
    ArrayList<int[]> merge = new ArrayList<>();

    intervals.sort((a, b) -> a[0] - b[0]);

    int i = 0;

    while (i < intervals.size()) {
        int start = intervals.get(i)[0];
        int end = intervals.get(i)[1];

        while (i < intervals.size() - 1 && end >= intervals.get(i + 1)[0]) {
            end = Math.max(end, intervals.get(i + 1)[1]);
            i++;
        }

        merge.add(new int[]{start, end});
        i++;
    }

    return merge;
}
}