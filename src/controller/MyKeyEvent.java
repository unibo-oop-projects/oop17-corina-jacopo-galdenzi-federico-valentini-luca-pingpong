package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class MyKeyEvent extends KeyAdapter {
    private GameController ctrl;        // sistemare questa cosa perche' non dovrebbe avere il controller
    public MyKeyEvent(GameController ctrl) {
        this.ctrl = ctrl;
    }
    public synchronized void keyPressed(KeyEvent e){
        /*l.add(e.getKeyCode());
        Iterator<Integer> it = l.iterator();
        while (it.hasNext()) {
            int el = it.next();
            if (el != KeyEvent.VK_ESCAPE) {
                this.ctrl.movePlayer(el);
            }
        }*/
        switch (e.getKeyCode()) {
        case KeyEvent.VK_S:
            this.ctrl.setDownPlayer1(true);
            break;
        case KeyEvent.VK_W:
            this.ctrl.setUpPlayer1(true);
            break;
        case KeyEvent.VK_UP:
            this.ctrl.setUpPlayer2(true);
            break;
        case KeyEvent.VK_DOWN:
            this.ctrl.setDownPlayer2(true);
            break;
        default:
            break;
        }
    }
    @Override
    public synchronized void keyReleased(final KeyEvent e) {
        switch (e.getKeyCode()) {
        case KeyEvent.VK_S:
            this.ctrl.setDownPlayer1(false);
            break;
        case KeyEvent.VK_W:
            this.ctrl.setUpPlayer1(false);
            break;
        case KeyEvent.VK_UP:
            this.ctrl.setUpPlayer2(false);
            break;
        case KeyEvent.VK_DOWN:
            this.ctrl.setDownPlayer2(false);
            break;
        default:
            break;
        }
        this.ctrl.pauseGame(e.getKeyCode());
    }

    @Override
    public void keyTyped(final KeyEvent e) {

    }
}