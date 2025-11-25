package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.GirlFriendBoyFriendDao;
import org.jsp.dto.Boyfriend;
import org.jsp.dto.Girlfriend;

public class GirlFriendBoyFriendController {
	public static void main(String[] args) {
		GirlFriendBoyFriendDao dao=new GirlFriendBoyFriendDao();
		
		Girlfriend girlfriend1=new Girlfriend();
		girlfriend1.setName("indu");
		Girlfriend girlfriend2=new Girlfriend();
		girlfriend2.setName("moon");
		
		List<Girlfriend> girlfriends=new ArrayList<Girlfriend>();
		girlfriends.add(girlfriend1);
		girlfriends.add(girlfriend2);
		
		Boyfriend boyfriend1=new Boyfriend();
		boyfriend1.setName("saichin");
		boyfriend1.setGirlfriends(girlfriends);
		Boyfriend boyfriend2=new Boyfriend();
		boyfriend2.setName("sai");
		boyfriend2.setGirlfriends(girlfriends);

		List<Boyfriend> boyfriends=new ArrayList<Boyfriend>();
		boyfriends.add(boyfriend1);
		boyfriends.add(boyfriend2);
		
		girlfriend1.setBoyfriends(boyfriends);
		girlfriend1.setBoyfriends(boyfriends);
		
		dao.saveBoyfriend(boyfriend1);
		dao.saveBoyfriend(boyfriend2);
	}
}
