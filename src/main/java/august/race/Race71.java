package august.race;

public class Race71 {

    public static void main(String[] args) {
        int nums[] = new int[]{4,5,6,7,8,9};
        Race71 obj = new Race71();
        System.out.println(obj.arithmeticTriplets(nums, 2));
    }

    public int arithmeticTriplets(int[] nums, int diff) {
        int ans = 0;
        int n = nums.length;
        for (int i = 2; i < n; i++) {
            for (int j = 0; j < i; j++) {
                for (int k = 0; k < j; k++) {
                    ans += (nums[i] - nums[j] == diff && nums[j] - nums[k] == diff) ? 1 : 0;
                }
            }
        }
        return ans;
    }

    public int arithmeticTriplets2(int[] nums, int diff) {
        int n = nums.length;
        int res[] = new int[n];
        BCJ bcj = new BCJ(nums);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] - nums[j] == diff) {
                    bcj.union(i, j);
                }
            }
        }
        return bcj.sets;
    }
}



 class BCJ {
    public int arr[];
    public int parent[];
    public int size[];
    public int sets;

    public BCJ(int[] nums) {
        int n = nums.length;
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    public int find(int i) {
        while ( i != parent[i]) {
            i = find(parent[i]);
        }
        return i;
    }

    public void union(int num1, int num2) {
        int f1 = find(num1);
        int f2 = find(num2);
        if (f1 != f2) {
            if (size[f1] > size[f2]) {
                parent[f2] = f1;
                sets++;
            } else if (size[f1] < size[f2]){
                parent[f1] = f2;
                sets++;
            } else {
                parent[f2] = f1;
                size[f1]++;
            }
        }
    }
}