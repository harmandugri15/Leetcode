class Solution {
    public int[][] kClosest(int[][] points, int k) {
        ArrayList<Integer> arr = new ArrayList<>();
        HashMap<Integer, List<List<Integer>>> hmap = new HashMap<>();

        for (int i = 0; i < points.length; i++) {
            int sq = (points[i][0] * points[i][0]) + (points[i][1] * points[i][1]);
            if (!hmap.containsKey(sq)) {
                hmap.put(sq, new ArrayList<>());
            }
            List<Integer> point = new ArrayList<>();
            point.add(points[i][0]);
            point.add(points[i][1]);
            hmap.get(sq).add(point);
        }

        for (int i : hmap.keySet()) {
            arr.add(i);
        }
        Collections.sort(arr);

        List<List<Integer>> aa = new ArrayList<>();
        for (int i : arr) {
            for (List<Integer> pt : hmap.get(i)) {
                aa.add(pt);
                if (aa.size() == k)
                    break;
            }
            if (aa.size() == k)
                break;
        }

        int[][] twodmatrix = new int[aa.size()][aa.get(0).size()];
        for (int i = 0; i < aa.size(); i++) {
            for (int j = 0; j < aa.get(i).size(); j++) {
                twodmatrix[i][j] = aa.get(i).get(j);
            }
        }
        return twodmatrix;
    }
}
