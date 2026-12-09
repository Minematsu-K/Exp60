
public class Exp60_1 {

	public static void main(String[] args) {
		Reward<String> rewardItem=new Reward<>("剣");
		Reward<Integer> rewardExp=new Reward<>(100);
		
		System.out.println(rewardItem.getReward());
		System.out.println(rewardExp.getReward());
	}

}
