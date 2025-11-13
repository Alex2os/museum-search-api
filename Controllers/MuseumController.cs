// libraries we are using here.
using Npgsql;
using Microsoft.AspNetCore.Mvc;
using GestionMuseosAPI.Models; // we use models, since there's our class for our museums.

namespace GestionMuseosAPI.Controllers // namespace is just to determine what namespace we are working on.
{
    [ApiController]
    [Route("api/[controller]")] // with this we can now add this to the localhost, in case we are using it from localhost. from example: http://localhost:5140, in this we can add-
    // http://localhost:5140/api/museum. in this case, the [controller] part is the class name minus the "Controller" word, so in this case would be museum. and lastly we can add-
    // http://localhost:5140/api/museum/SELECT * FROM museo, in this case the last part would be for the query we want to execute, and the function SearchMuseum gets that query and uses it, and returning the json. this is how the api works for this one.
    public class MuseumController : ControllerBase
    {

        [HttpGet("{query?}")]
        public IActionResult SearchMuseum(string query) // this is the method that is called whenever the user consults something. in this case the string query is equal (in the js code) to whatever the user typed to search, but for now it's just a query. this will be modified later.
        {
            var con = new Connection(); // everytime there's a query we create a connection and connect to the database.
            con.connectToDB();

            var query_results = new List<Museo>(); // this list is the one we will return once got all the results from the query. we insert the museo objects, which those objects contain the info of each museum in the db that we obtained from the query.

            try
            {
                // even if the user types something like "muse" or "MuSe", with this query we have below we will get the results no matter the uppercase or lowercase of the letters.
                // ilike is used so the search is not case sensitive, so we get the results no matter the uppercase or lowercase.

                // our sql query is the following one. this is to get all the parameters and also dont get the numbers from municipio_id and tipo_museo, but get the actual names that are related to that values.
                var sql_query = @"
                SELECT 
                m.museo_id,
                m.nombre AS museo_nombre,
                m.direccion,
                m.codigo_postal,
                m.telefono,
                m.horario,
                tm.tipo AS tipo_museo,
                u.nombre AS municipio
                FROM museo m
                JOIN tipo_museo tm 
                ON m.tipo_museo_id = tm.tipo_museo_id
                JOIN municipio u
                ON m.municipio_id = u.municipio_id
                WHERE m.nombre ILIKE '%' || @query || '%';
                "; // in this case we use the || || to concatenate the @query to the % strings, so we can do the search correctly. it's not necessary for us to put || when adding a @variable or something like that, but in this case we do so.

                var command = new NpgsqlCommand(sql_query, con.DBConnection); // we first create a command, including the query and the db connection.
                command.Parameters.AddWithValue("@query", query); // we add this so the @query is replaced by our variable query. this prevents sql injection and other problems.

                var reader = command.ExecuteReader(); // then we execute the query.

                int number_of_columns = reader.FieldCount; // this is just to get the number of columns of the resulting query. this is so when printing (or returning) the data we do it automatically.

                while (reader.Read()) // now we use reader.Read() in a while to print or do whatever with all the data. each iteration is a row of the results of the db.
                {
                    var id = reader.GetInt32(0); // each number (0, 1, 2, etc) represents the number of column, so we are getting them depending on the type of data that it contains. we obtain the whole 8 rows in this case.
                    var name = reader.GetString(1);
                    var direccion = reader.GetString(2);
                    var codigo_postal = reader.GetString(3);
                    var telefono = reader.GetString(4);
                    var horario = reader.GetString(5);
                    var tipo_museo = reader.GetString(6);
                    var municipio = reader.GetString(7);

                    query_results.Add(new Museo(id, name, direccion, codigo_postal, telefono, horario, tipo_museo, municipio)); // we add to the list the whole row with a museo object. here is where we use the museo class, to add new objects to a list so we can return that list as json.

                    // the following for and part is just to print the values in console as a debugging message, though this will not be seen.
                    //for (int i = 0; i < number_of_columns; i++) // we do a for for each row to print each column.
                    //{
                    //    Console.Write(reader.GetValue(i) + " "); // we can use console.write to just write without skipping to a new line. with reader.getvalue we get the value of the column in question. i represents the actual column.
                    //}
                    // Console.WriteLine(""); // as we are using write instead of writeline in the for, we use a writeline at the end to skip to a new line.
                }
            }
            catch (Exception ex) { throw ex; }

            return Ok(query_results); // with this we can turn our list into a json file, so the api returns whatever we found in the db.
        }
    }
}