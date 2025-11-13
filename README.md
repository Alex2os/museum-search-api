# MuseumSearchDBAPI

## access to API
access to API -> https://gestionmuseosapi.onrender.com/api/museum/{term}

term en este caso es el nombre de un museo. cuando se intenta buscar un museo, se debe mandar de la siguiente forma:
https://gestionmuseosapi.onrender.com/api/museum/'nombre del museo', en comillas simples para que funcione de forma adecuada la API.

page -> https://gestionmuseosapi.onrender.com

## main page (front)
page -> https://museum-search-deployed.vercel.app/

## to-do
por ahora la API sólo tiene ese punto para poder obtener datos en tipo json. lo que se obtiene por ahora son todos los datos que se encuentren de la búsqueda con todas las columnas del museo(s) que se encontró, es decir, museo_id, nombre, etc., en total son 8 columnas las que se desplegaran en el json. estaría bien añadir un filtro próximamente para los checkmarks que se encuentran en el front de la página, especificando los tipos de museo (infantil, historia, naturaleza, etc.).

acerca del front de la página, faltaría añadir el apartado de contraseña incorrecta (un mensaje tipo pop-up que aparezca cuando la contraseña es incorrecta) y la parte de cerrar sesión en la página, además de otra página diferente a la normal para cuando se ingrese con administrador (aquí se podrán añadir nuevos museos a la página).

