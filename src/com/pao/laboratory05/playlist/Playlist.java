package com.pao.laboratory05.playlist;

import java.util.Arrays;

public class Playlist {

    private String name;
    private Song[] songs;


    // constructor

    public Playlist(String name) {
        this.name = name;
        this.songs = new Song[0];
    }


    public String getName() {
        return name;
    }

    // adaugă cu pattern-ul de resize (System.arraycopy)

    public void addSong(Song song) {
        Song[] newSongs = new Song[songs.length + 1];
        System.arraycopy(songs, 0, newSongs, 0, songs.length);
        newSongs[songs.length] = song;
        songs = newSongs;
    }

    // clonează array-ul, Arrays.sort(copy), afișează

    public void printSortedByTitle() {
        Song[] copy = songs.clone();
        Arrays.sort(copy);
        for (Song song : copy) {
            System.out.println(song);
        }
    }

    // clonează, Arrays.sort(copy, new SongDurationComparator()), afișează

    public void printSortedByDuration() {
        Song[] copy = songs.clone();
        Arrays.sort(copy, new SongDurationComparator());
        for (Song song : copy) {
            System.out.println(song);
        }
    }

    // suma durationSeconds din toate song-urile

    public int getTotalDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.durationSeconds();
        }
        return total;
    }
}