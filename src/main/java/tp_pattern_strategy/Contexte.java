package tp_pattern_strategy;

public class Contexte {
    private Strategy strategy;

    public Contexte(Strategy strategy) {
        this.strategy = strategy;
    }
    // Changer le modeStrategy dynamiquement

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    // Appeler le comportement actuel

    public void EffectuerStrategy() {
        strategy.OperationStrategy();
    }



}
