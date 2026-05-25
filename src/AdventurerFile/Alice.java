package AdventurerFile;
import interfaceFile.Adventurer;
import StrategyFile.CombatStrategy;

public class Alice extends Adventurer {
	public Alice() {
		super("Alice", new CombatStrategy());
	}
}
