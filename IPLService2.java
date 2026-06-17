package com.tka.service;

import com.tka.dao.IPLDao2;
import com.tka.entity.Player;

public class IPLService2 {
	
	Player  []allPlayer;
	IPLDao2 ipldao=null;
	
	public Player[] getAllPlayer() {
		ipldao=new IPLDao2();
		Player[] allPlayer=ipldao.getAllPlayer();
		
		return allPlayer;
	}
}
