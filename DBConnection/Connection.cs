using Npgsql;

public class Connection
{
    public NpgsqlConnection DBConnection = null; // this is the connection to the database. it is as an attribute.

    public Connection() // when a connection object is created here is the data used for the database. in this case we are just using one database, so this stays as default.
    {
    }

    private NpgsqlConnection CreateConnection() // this is the method to create the connection.
    {
        var connection_string = Environment.GetEnvironmentVariable("DATABASE_URL"); // first we create a connection string builder. this string allows us to put all the data to connect to the database.

        if (connection_string == null) throw new Exception("database url not defined");

        // we create a new connection with our connection_string.
        DBConnection = new NpgsqlConnection(connection_string);

        // we do a try catch in case there's an error or something.
        try
        {
            DBConnection.Open(); // we open the connection.
            Console.WriteLine("connection is successful"); // msg showing the connection was successful.
        }
        catch (Exception ex) { throw ex; } // if there's an error, throw an exception.

        return DBConnection; // we return the connection if everything was correct. this is a private method, called by the public method getInstance()
    }

    public void connectToDB()
    {
        Console.WriteLine("getting instance...");
        if (DBConnection == null)
        {
            DBConnection = CreateConnection(); // if the connection is null, then we create a connection. otherwise we do nothing.
            Console.WriteLine("connection created.");
        }
        else Console.WriteLine("connection already existing.");
    }
}
