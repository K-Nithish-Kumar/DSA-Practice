class Main {
 
	//Brute Force Method

	public int missingNumber(int nums[]) {
		int n = nums.length;
		for(int i = 0; i <= n; i++) {
			int flag = 0;
			for(int j = 0; j < n; j++) {
				if(nums[j] == i) {
					flag = 1;
					break;
				}
			}
			
			if(flag == 0) {
				return i;
			}
		}
		return -1;
	}



	public static void main(String[] args) {

		Main m1 = new Main();
		int nums[] = {0,1,2,4,5};
		System.out.println(m1.missingNumber(nums));

	
	}
}