package me.vyashemang;

import me.vyashemang.filesystem.Directory;
import me.vyashemang.filesystem.File;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Directory movie = new Directory("movie");

        File hulchulMovie = new File("hulchul");

        movie.add(hulchulMovie);

        Directory anotherMovie = new Directory("another");
        File finalDestination = new File("finalDestination");
        anotherMovie.add(finalDestination);
        movie.add(anotherMovie);


        movie.ls();
    }
}
