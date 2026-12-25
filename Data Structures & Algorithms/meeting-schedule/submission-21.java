/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
            intervals.sort((a,b) -> a.start - b.start);
            int lastend = 0;
        for(Interval in : intervals){
            if(in.start < lastend){
                return false;
            }
            lastend = in.end;
        }

        return true;


    }
}
