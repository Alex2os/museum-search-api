using Npgsql;
using Microsoft.AspNetCore.Mvc;
using GetUsersAPI.Models;

namespace GetUsersAPI.Controllers
{

    [ApiController]
    [Route("api/[controller]")]

    public class GetUsersController : ControllerBase
    {
        [HttpPost("getusers")]
        public IActionResult GetUsers([FromBody] GetUsersRequest req)
        {
            if(!req.ValidateRole() || !req.ValidateAction()) return Ok(new {
                success = false,
                action = "denied"
            });

            var con = new Connection();
            con.connectToDB();

            var sql_query = "SELECT usuario_id, nombre_usuario, correo FROM USUARIO";

            var command = new NpgsqlCommand(sql_query, con.DBConnection);
            var reader = command.ExecuteReader();

            var users_obtained = new List<Usuario>();

            while (reader.Read())
            {
                var usuario_id = reader.GetInt32(0);
                var nombre_usuario = reader.GetString(1);
                var correo = reader.GetString(2);

                users_obtained.Add(new Usuario(usuario_id, nombre_usuario, correo));
            }

            return Ok(users_obtained);
        }
    }

}