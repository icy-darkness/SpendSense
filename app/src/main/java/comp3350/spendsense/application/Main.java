package comp3350.spendsense.application;

public class Main {
    private static String dbName ="SpendSense";

    /**************************************************
     * Sets the DBPathName to name
     *
     * @param name new path name
     **************************************************/
    public static void setDBPathName(final String name) {
        try {
            Class.forName("org.hsqldb.jdbcDriver").newInstance();
        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        dbName = name;
    }

    /**************************************************
     * Gets the DBPathName to name
     *
     * @return path name
     **************************************************/
    public static String getDBPathName() {
        return dbName;
    }

}
