package AdventurerFile;

import StrategyFile.PuzzleStrategy;
import interfaceFile.Adventurer;

public class Bob extends Adventurer {
	public Bob() {
		super("Bob", new PuzzleStrategy());
	}
}
