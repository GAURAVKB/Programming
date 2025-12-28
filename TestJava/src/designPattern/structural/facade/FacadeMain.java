package designPattern.structural.facade;

import java.sql.Connection;

public class FacadeMain {
    /*
    * "just provide a unified and simplified interface to a set of interfaces in a subsystem,
    * therefore it hides the complexities of the subsystem from the client"
    * Facade Pattern describes a higher-level interface that makes the sub-system easier to use.
    * Practically, every Abstract Factory is a type of Facade.
    * Advantage :
    * It shields the clients from the complexities of the sub-system components.
      It promotes loose coupling between subsystems and its clients.
      *
      * When to use this:
      * When you want to provide simple interface to a complex sub-system.
        When several dependencies exist between clients and the implementation classes of an abstraction.
        * https://www.digitalocean.com/community/tutorials/facade-design-pattern-in-java
    * */
    public static void main(String args[]){
        String tableName="Employee";

        //generating MySql HTML report and Oracle PDF report without using Facade
        Connection con = MySqlHelper.getMySqlDBConnection();
        MySqlHelper mySqlHelper = new MySqlHelper();
        mySqlHelper.generateMySqlHTMLReport(tableName, con);

        Connection con1 = OracleHelper.getOracleDBConnection();
        OracleHelper oracleHelper = new OracleHelper();
        oracleHelper.generateOraclePDFReport(tableName, con1);

        //generating MySql HTML report and Oracle PDF report using Facade
        HelperFacade.generateReport(HelperFacade.DBTypes.MYSQL, HelperFacade.ReportTypes.HTML, tableName);
        HelperFacade.generateReport(HelperFacade.DBTypes.ORACLE, HelperFacade.ReportTypes.PDF, tableName);

    }
}
