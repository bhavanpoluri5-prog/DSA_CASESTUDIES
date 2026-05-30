class AgriSense {

    int[] tree;
    int n;

    AgriSense(int[] moisture) {
        n = moisture.length;
        tree = new int[4 * n];
        build(moisture, 1, 0, n - 1);
    }

    void build(int[] moisture, int node, int start, int end) {

        if (start == end) {
            tree[node] = moisture[start];
        } else {

            int mid = (start + end) / 2;

            build(moisture, 2 * node, start, mid);
            build(moisture, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int left, int right) {

        if (right < start || left > end)
            return 0;

        if (left <= start && end <= right)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, left, right)
                + query(2 * node + 1, mid + 1, end, left, right);
    }

    public static void main(String[] args) {

        int[] moistureLevels = {35, 40, 30, 45, 50, 38};

        AgriSense farm = new AgriSense(moistureLevels);

        System.out.println("Soil Moisture Levels:");

        for (int level : moistureLevels)
            System.out.print(level + " ");

        System.out.println();

        int moistureSum = farm.query(
                1,
                0,
                moistureLevels.length - 1,
                1,
                4
        );

        System.out.println(
                "\nTotal Moisture from Section 2 to Section 5 = "
                        + moistureSum
        );
    }
}
