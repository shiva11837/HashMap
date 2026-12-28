package hashmap.com;

import java.util.HashMap;

public class StudentManage {
	public static void main(String[] args) {
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		hm.put(101, "ravi");
		hm.put(102, "kiran");
		hm.put(104, "love");
		hm.put(108, "prasad");
		for(Integer id:hm.keySet()) {
			if(id%2==0) {
				System.out.println("ids divisible by 2 only"+id);
			}
		}
		System.out.println("All records in hash map is"+hm);
		System.out.println("contains"+hm.containsKey(103));
		System.out.println("after remove hash map is"+hm.remove(104,"love"));
	}
}
