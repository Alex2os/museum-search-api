using Npgsql;
using Microsoft.AspNetCore.Mvc;
using EraseMuseumAPI.Models; 

namespace EraseMuseumAPI.Controllers
{

    [ApiController]
    [Route("api/[controller]")]

    public class EraseMuseumController : ControllerBase
    {
        [HttpPost("erase")]
        public IActionResult EraseMuseum([FromBody] EraseMuseumRequest req)
        {
            try{
            if(!req.ValidateRole() || !req.ValidateAction()) return Ok(new {
                success = false,
                action = "denied"
            });

            var con = new Connection();
            con.connectToDB();

            var sql_query = "DELETE FROM museo WHERE museo_id = @museo_id;";

            var command = new NpgsqlCommand(sql_query, con.DBConnection);
            command.Parameters.AddWithValue("@museo_id", req.museo_id);
            
            int affected_rows = command.ExecuteNonQuery(); // we use the executenonquery for querys like update, delete, etc., where those querys don't return some columns to read.
            // the affectedrows variable is used to check how many rows have been affected by our query, then we can do an if condition to check with a value, like we do in the following lines of code.

            if(affected_rows == 0) return Ok(new 
            {
                success = false,
                message = "The query has not been executed correctly.",
                museum_id = req.museo_id,
            });
            else return Ok(new
            {
                success = true,
                message = "The query has been executed correctly. Erased (1) museum.",
                rows_affected = affected_rows
            });
            }
            catch (Exception ex){ throw ex; }
        }
    }

}