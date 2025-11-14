
namespace GetUsersAPI.Models;

public class Usuario
{
    public int usuario_id { get; set; }
    public string nombre_usuario { get; set; }
    public string correo { get; set; }

    public Usuario(int _usuario_id, string _nombre_usuario, string _correo)
    {
        usuario_id = _usuario_id;
        nombre_usuario = _nombre_usuario;
        correo = _correo;
    }
}