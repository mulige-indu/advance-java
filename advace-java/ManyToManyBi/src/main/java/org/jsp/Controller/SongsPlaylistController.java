package org.jsp.Controller;



import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.SongsPlaylistDao;
import org.jsp.dto.Playlist;
import org.jsp.dto.Songs;


public class SongsPlaylistController {
	public static void main(String[] args) {
		SongsPlaylistDao dao=new SongsPlaylistDao();
		
		Songs song1=new Songs();
		song1.setName("saregama");
		Songs song2=new Songs();
		song2.setName("saregamapa");
		
		List<Songs> songs=new ArrayList<Songs>();
		songs.add(song1);
		songs.add(song2);
		
		Playlist playlist1=new Playlist();
		playlist1.setName("my songs");
		playlist1.setSongs(songs);
		
		Playlist playlist2=new Playlist();
		playlist2.setName("your songs");
		playlist2.setSongs(songs);
		
		List<Playlist> playlists=new ArrayList<Playlist>();
		playlists.add(playlist1);
		playlists.add(playlist2);
		
		song1.setPlaylists(playlists);
		song2.setPlaylists(playlists);
		
		dao.saveSongs(song1);
		dao.saveSongs(song2);
	}
}
