// WARNING: This file is auto-generated and any changes to it will be overwritten
import lang.stride.*;
import greenfoot.*;

/**
 * Write a description of class CrabWorld here.
 * @author (your name) @version (a version number or a date)
 */
public class CrabWorld extends World
{

    /* (World, Actor, GreenfootImage, Greenfoot and MouseInfo)*/

    /**
     * Constructor for objects of class CrabWorld.
     */
    public CrabWorld()
    {
        super(560, 560, 1);
        prepare();
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Crab crab =  new Crab();
        addObject(crab, 184, 137);
        Worm worm =  new Worm();
        addObject(worm, 319, 55);
        Worm worm2 =  new Worm();
        addObject(worm2, 471, 208);
        Worm worm3 =  new Worm();
        addObject(worm3, 479, 120);
        Worm worm4 =  new Worm();
        addObject(worm4, 293, 257);
        Worm worm5 =  new Worm();
        addObject(worm5, 344, 208);
        Worm worm6 =  new Worm();
        addObject(worm6, 167, 218);
        Worm worm7 =  new Worm();
        addObject(worm7, 71, 22);
        Worm worm8 =  new Worm();
        addObject(worm8, 66, 259);
        Worm worm9 =  new Worm();
        addObject(worm9, 196, 299);
        Worm worm10 =  new Worm();
        addObject(worm10, 402, 339);
        Worm worm11 =  new Worm();
        addObject(worm11, 133, 389);
        Worm worm12 =  new Worm();
        addObject(worm12, 344, 397);
        Worm worm13 =  new Worm();
        addObject(worm13, 296, 344);
        Lobster lobster =  new Lobster();
        addObject(lobster, 452, 400);
    }
}
