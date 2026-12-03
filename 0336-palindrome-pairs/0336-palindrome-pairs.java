class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> ans = new ArrayList<>();
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<words.length;i++)
            map.put(words[i],i);

        for(int i=0;i<words.length;i++)
        {
            String word=words[i];
            int len=word.length();
            for(int j=0;j<=len;j++)
            {
                String left=word.substring(0,j);
                String right=word.substring(j);
                if(isPalindrome(left))
                {
                    String rev=new StringBuilder(right).reverse().toString();

                    if(map.containsKey(rev) && map.get(rev)!=i)
                    {
                        List<Integer> list = new ArrayList<>();
                        list.add(map.get(rev));
                        list.add(i);
                        ans.add(list);
                    }
                }
                if(j!=len && isPalindrome(right))
                {
                    String rev=new StringBuilder(left).reverse().toString();
                    if(map.containsKey(rev) && map.get(rev)!=i)
                    {
                        List<Integer> list = new ArrayList<>();
                        list.add(i);
                        list.add(map.get(rev));
                        ans.add(list);
                    }
                }
            }
        }
        return ans;
    }
    public boolean isPalindrome(String s) {
        int l=0;
        int r=s.length()-1;
        while(l<r)
        {
            if(s.charAt(l)!=s.charAt(r))
                return false;

            l++;
            r--;
        }
        return true;
    }
}