 class Main {

    public int LargetsElement(int[] nums) {

        int largest = nums[0];
        for(int i = 1; i < nums.length; i++) {
            if(nums[i] > largest) {
                largest = nums[i];
            }
        }

        return largest;

    }


     static void main(String[] args) {

        Main m = new Main();

        int[] nums = {1,2,3,4,5,6};

         System.out.println(m.LargetsElement(nums));
     }
 }