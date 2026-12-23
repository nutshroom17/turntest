package controller;

import console.Danjon3Remaster;

public class GameSession {
    private EntityManager entityManager;
    private Danjon3Remaster scenario;
    private int stage = 1;
    public GameSession(EntityManager entityManager, Danjon3Remaster scenario) {
        this.entityManager = entityManager;
        this.scenario = scenario;
        this.scenario.setChar(this.entityManager);
    }

    // 开始当前关卡
    public void startStage() {
        switch (stage) {
            case 1 -> {
                entityManager.round1();
                scenario.scenario1();
            }
            case 2 -> {
                entityManager.round2();
                scenario.scenario1();
            }
            case 3 -> {
                entityManager.round3();
                scenario.scenario1();
            }
            default -> throw new IllegalStateException();
        }
    }

    // 推进关卡
    public void advanceStage() {
        stage++;
    }

    // 所有关卡清空
    public boolean isClear() {
        return stage > 3;
    }
}