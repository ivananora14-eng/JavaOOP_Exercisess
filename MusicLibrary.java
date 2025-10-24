/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.musiclibrary;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

public class MusicLibrary {
    private List<String> songs = new ArrayList<>();
    private Random random = new Random();
    
    public void addSong(String song) {
        songs.add(song);
        System.out.println(song + "added to library.");
    }
    public void removeSong(String song) {
        if (songs.remove(song))
            System.out.println(song + "removed from library.");
        else
            System.out.println(song + "not found.");
    }
    public void playRandomSong() {
        if (songs.isEmpty())
            System.out.println("No songs in the library.");
        else {
            String song = songs.get(random.nextInt(songs.size()));
            System.out.println("Now playing: " + song);
        }
    }
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();
        library.addSong("Alam mo ba girl");
        library.addSong("Pakndangan");
        library.addSong("Burgis");
        library.addSong("Homebody");
        library.playRandomSong();
        library.removeSong("Burgis");
        library.playRandomSong();
    }
}

