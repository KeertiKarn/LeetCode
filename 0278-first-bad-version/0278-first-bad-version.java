/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
  public int firstBadVersion(int n) {
    int low = 1;
    int high = n;
    int firstBad = n; // store potential first bad version
    
    while(low <= high){
        int mid = low + (high - low) / 2;
        if(isBadVersion(mid)){
            firstBad = mid; // possible first bad
            high = mid - 1; // search left half
        } else {
            low = mid + 1; // search right half
        }
    }
    
    return firstBad;
}

}