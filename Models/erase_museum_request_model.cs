
namespace EraseMuseumAPI.Models; 

public class EraseMuseumRequest
{
    public string role {get; set;}
    public string action {get; set;}
    public int museo_id {get; set;} // this is the index for the museum we are going to erase.

    public bool ValidateRole(){ return role == Environment.GetEnvironmentVariable("AUTHORIZED_ROLE") ? true : false; }

    public bool ValidateAction(){ return action == Environment.GetEnvironmentVariable("ERASE_MUSEUM") ? true : false; }
}