package manager;

import enums.StrategyType;
import strategy.PlaylistStrategy;
import strategy.RandomStrategy;
import strategy.SequentialStrategy;

public class StrategyManager {

    private static PlaylistStrategy randomStrategy;
    private static PlaylistStrategy sequentialStrategy;
    private static volatile StrategyManager instance  = null;

    private StrategyManager(){}

    public static StrategyManager getInstance(){
        if(instance == null){
            synchronized (StrategyManager.class){
                if(instance == null){
                    instance = new StrategyManager();
                    randomStrategy = new RandomStrategy();
                    sequentialStrategy = new SequentialStrategy();
                }
            }
        }
        return instance;
    }

    public PlaylistStrategy getStrategy(StrategyType strategyType){
        switch (strategyType){
            case RANDOM -> {
                return randomStrategy;
            }
            case SEQUENTIAL -> {
                return sequentialStrategy;
            }
            default -> {
                throw new RuntimeException("Selected Strategy doesn't exist");
            }
        }
    }
}
