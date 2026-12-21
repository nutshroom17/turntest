package controller;

import console.Danjon3Remaster;

public class GameSession {
    private EntityManager entityManager;
    private Danjon3Remaster scenario;
    private boolean sessionStarted = false;
    private int sessionFlg = 1;
    public GameSession(EntityManager entityManager, Danjon3Remaster scenario) {
        this.entityManager = entityManager;
        this.scenario = scenario;
        this.scenario.setChar(this.entityManager);
    }

    public boolean sessionStart() {
        if(this.sessionFlg == 1 && !this.sessionStarted) {
            this.sessionFlg += 1;
            this.sessionStarted = true;
            this.entityManager.firstRound();
            this.scenario.scenario1();
            return false;
        } else if(this.sessionFlg == 2 && !this.sessionStarted) {
            this.sessionFlg += 1;
            this.sessionStarted = true;
            this.entityManager.secondRound();
            this.scenario.scenario2();
            return false;
        } else if(this.sessionFlg == 3 && !this.sessionStarted) {
            return true;
        }
        return false;
    }
    public void sessionOver() {
        this.sessionStarted = false;
    }
}