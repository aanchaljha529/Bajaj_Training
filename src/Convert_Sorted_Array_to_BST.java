class treenode {

    int val;
    treenode left;
    treenode right;

    treenode() {}

    treenode(int val) {
        this.val = val;
    }

    treenode(int val, treenode left, treenode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Convert_Sorted_Array_to_BST {

    public treenode sortedArrayToBST(int[] nums) {

        if (nums == null || nums.length == 0) {
            return null;
        }

        return buildBST(nums, 0, nums.length - 1);
    }

    private treenode buildBST(int[] nums, int left, int right) {

        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        treenode node = new treenode(nums[mid]);

        node.left = buildBST(nums, left, mid - 1);

        node.right = buildBST(nums, mid + 1, right);

        return node;
    }
}