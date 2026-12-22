class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        solve(candidates,target,0,new ArrayList<>(),result);
        return result;
    }
    public void solve(int[] candidates, int target, int index, List<Integer> temp,List<List<Integer>> result){
        if(target==0){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(index==candidates.length || target<0) return;
        temp.add(candidates[index]);
        solve(candidates,target-candidates[index],index,temp,result);

        temp.remove(temp.size()-1);
        solve(candidates,target,index+1,temp,result);
    }
}