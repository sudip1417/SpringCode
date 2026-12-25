package com.nit.beanLifeCycle;

public class MusicPlayer {

	private String songName;

	public MusicPlayer() {
		super();
		System.out.println("Music player Object Created");
	}

	public String getSongName() {
		return songName;
	}

	public void setSongName(String songName) {
		this.songName = songName;
	}
	public void init()
	{
		System.out.println("Music Player Initialied");
	}
	public void playSong()
	{
		System.out.println("Playing song : "+songName);
	}
	public void destroy()
	{
		System.out.println("Music Player Resources Released");
	}
}
