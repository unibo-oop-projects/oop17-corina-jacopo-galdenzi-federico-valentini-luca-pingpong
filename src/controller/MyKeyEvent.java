package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class MyKeyEvent extends KeyAdapter {
    private Set<Integer> l = new HashSet<Integer>();
    private GameController ctrl;        // sistemare questa cosa perche' non dovrebbe avere il controller
    public MyKeyEvent(GameController ctrl) {
        this.ctrl = ctrl;
    }
    public synchronized void keyPressed(KeyEvent e){
        l.add(e.getKeyCode());
        Iterator<Integer> it = l.iterator();
        while (it.hasNext()) {
            int el = it.next();
            if (el != KeyEvent.VK_ESCAPE) {
                this.ctrl.movePlayer(el);
            }
        }
    }
    @Override
    public synchronized void keyReleased(final KeyEvent e) {
        l.remove(e.getKeyCode());
        this.ctrl.pauseGame(e.getKeyCode());
    }

    @Override
    public void keyTyped(final KeyEvent e) {

    }
}