package me.vyashemang;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        LogProcessor LOGGER = new InfoLogProcessor(new DebugLogProcessor(new ErrorLogProcessor(null)));

        LOGGER.log(LogProcessor.INFO, "this is info");
        LOGGER.log(LogProcessor.DEBUG, "this is debug statement");
        LOGGER.log(LogProcessor.ERROR, "this is error message");
    }
}
