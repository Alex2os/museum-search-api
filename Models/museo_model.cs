
// remember that museo_model is just a model to return objects of the type museo, which contain all the info of the museum, in this case the model is for museums, as we are consulting them.

namespace GestionMuseosAPI.Models;

public class Museo
{
    // we have to put {get; set;} in the attributes like in avalonia so these can be serialized to json by the api.
    public int museo_id { get; set; }
    public string nombre { get; set; }
    public string direccion { get; set; }
    public string codigo_postal { get; set; }
    public string telefono { get; set; }
    public string horario { get; set; }
    public int tipo_museo_id { get; set; }
    public int municipio_id { get; set; }

    public Museo(int _museo_id, string _nombre, string _direccion, string _codigo_postal, string _telefono, string _horario, int _tipo_museo_id, int _municipio_id)
    {
        museo_id = _museo_id;
        nombre = _nombre;
        direccion = _direccion;
        codigo_postal = _codigo_postal;
        telefono = _telefono;
        horario = _horario;
        tipo_museo_id = _tipo_museo_id;
        municipio_id = _municipio_id;
    }
}