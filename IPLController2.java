
package com.tka.controller;

import com.tka.entity.Player;
import com.tka.service.IPLService2;

public class IPLController2 {

	public static void main(String[] args) {
		IPLService2 iplservice=new IPLService2();
	
		Player[] allPlayer=iplservice.getAllPlayer();

		for(int i=0;i<allPlayer.length;i++) {
			System.out.println(allPlayer[i].getName());
		}
	}

}

