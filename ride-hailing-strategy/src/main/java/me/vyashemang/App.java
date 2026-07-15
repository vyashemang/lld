package me.vyashemang;

import me.vyashemang.context.LuxuryVehicle;
import me.vyashemang.context.NormalVehicle;
import me.vyashemang.context.Vehicle;
import me.vyashemang.strategy.LuxuryDrive;
import me.vyashemang.strategy.NormalDrive;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Vehicle mercedes = new LuxuryVehicle(new LuxuryDrive());
        mercedes.drive();

        Vehicle creta = new NormalVehicle(new NormalDrive());
        creta.drive();
    }
}
