
namespace GetUsersAPI.Models;

public class GetUsersRequest
{
    public string role {get; set; }
    public string action {get; set;}

    // for the asp.net to function correctly, the models that it binds automatically from the body of the document must don't have a constructor. just like this and the loginrequest_model.cs.

    public bool ValidateRole(){ return role == Environment.GetEnvironmentVariable("AUTHORIZED_ROLE") ? true : false; }

    public bool ValidateAction(){ return action == Environment.GetEnvironmentVariable("GET_USERS") ? true : false; }
}