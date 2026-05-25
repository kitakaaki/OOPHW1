package AdventurerFile;
import StrategyFile.TreasureStrategy;
import interfaceFile.Adventurer;

public class Clara extends Adventurer {
	public Clara() {
		super("Clara", new TreasureStrategy());
	}
}
