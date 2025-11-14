
namespace GetUsersAPI.Models;

public class GetUsersRequest
{
    public string role {get; set; }
    public string action {get; set;}

    public GetUsersRequest(string _role, string _action)
    {
        role = _role;
        action = _action;
    }

    public bool ValidateRole(){ return role == "admin" ? true : false; }

    public bool ValidateAction(){ return action == "get_users_no_confidential_data" ? true : false; }
}