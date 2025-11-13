using Npgsql;
using Microsoft.AspNetCore.Mvc;
using UserLoginAPI.Models;

namespace UserLoginAPI.Controllers
{
    [ApiController]
    [Route("api/[controller]")]

    public class UserLoginController : ControllerBase
    {
        [HttpPost("login")]
        public IActionResult Login([FromBody] LoginRequest req) // c# automatically turns the json we send (in this case would be the username and password) to our class that we defined, in this case the loginrequest class, and create an object to check if we give access or not.
        {
            var con = new Connection();
            con.connectToDB();

            var sql_query = "SELECT * FROM usuario WHERE nombre_usuario = @user_name AND contrasena = @user_password;";

            var command = new NpgsqlCommand(sql_query, con.DBConnection);

            command.Parameters.AddWithValue("@user_name", req.username);
            command.Parameters.AddWithValue("@user_password", req.password);

            var reader = command.ExecuteReader();

            if (reader.Read()) return Ok(new { success = true, role = "user" }); // we are returning a new json. remember that the json structure is just names with keys or values, so we can return things like that.
            
            else return Ok(new
            {
                success = false,
                message = "Error. Los datos introducidos son erróneos."
            });

        }
    }
}