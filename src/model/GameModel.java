package model;

import memento.MementoPanelChange;

public class GameModel {
	private MementoPanelChange memento;
	
	public GameModel() {
		this.memento = new MementoPanelChange();
	}
	
	public void savePreviousPanelName(String panelName) {
		memento.savePanelName(new String(panelName));
	}
	public String getPreviousPanelName() {
		return new String(memento.getPreviousPanelName());
	}
	
		
}

