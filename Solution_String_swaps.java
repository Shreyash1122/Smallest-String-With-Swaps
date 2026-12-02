import java.util.*;

class Solution {
  public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
    final int n = s.length();
    int[] parent = new int[n];
    for (int i = 0; i < n; ++i)
      parent[i] = i;

    // Union indices that can be swapped with each other.
    for (List<Integer> pair : pairs) {
      int a = find(parent, pair.get(0));
      int b = find(parent, pair.get(1));
      if (a != b)
        parent[a] = b;
    }

    // Group indices by their component root (indices are added in ascending order).
    Map<Integer, List<Integer>> groups = new HashMap<>();
    for (int i = 0; i < n; ++i)
      groups.computeIfAbsent(find(parent, i), k -> new ArrayList<>()).add(i);

    // Within each component, place the sorted characters at the sorted indices.
    char[] ans = new char[n];
    for (List<Integer> indices : groups.values()) {
      char[] chars = new char[indices.size()];
      for (int i = 0; i < chars.length; ++i)
        chars[i] = s.charAt(indices.get(i));
      Arrays.sort(chars);
      for (int i = 0; i < chars.length; ++i)
        ans[indices.get(i)] = chars[i];
    }

    return new String(ans);
  }

  // Find with path compression.
  private int find(int[] parent, int x) {
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }
}
