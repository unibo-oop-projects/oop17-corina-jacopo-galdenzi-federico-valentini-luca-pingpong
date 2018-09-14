package src.model;

import src.observerpattern.GraphicBonusShowObserver;

public class BonusGenerationTimer extends Timer{
    private BonusManager bm;
    private GraphicBonusShowObserver obs;
    public BonusGenerationTimer(int interval, int duration,BonusManager bm,GraphicBonusShowObserver obs) {
        super(interval, duration);
        this.bm = bm;
        this.obs = obs;
        this.start();
    }
    @Override
    protected void onTick() {
    }

    @Override
    protected void onFinish() {
        if(bm.generateBonus())
            obs.addBonus(bm.getLastBonusCreated());
    }

}
