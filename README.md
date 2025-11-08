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

la base de datos por ahora contiene información de los museos, estado, municipio y tipo_museo, por lo que todavía falta añadir de las demás categorías, aunque no son realmente necesarias para el funcionamiento de la página. (a excepción de usuarios)

acerca del front de la página, faltaría añadir el apartado de contraseña incorrecta (un mensaje tipo pop-up que aparezca cuando la contraseña es incorrecta) y la parte de cerrar sesión en la página, además de otra página diferente a la normal para cuando se ingrese con administrador (aquí se podrán añadir nuevos museos a la página).

y también algo que todavía no se ha empezado a hacer es el javascript de la página en cuestión. la animación de carrusel actual es CSS puro y html, por lo que el js consistiría de vincular los datos que se obtengan de la API al front y otros detalles extras que nos encontremos.

el backend no es necesario que se modifique (yo me encargaré de los detalles que falten en los próximos días/semanas), por lo que el front end (las cosas que faltan) y el js de la página son lo que faltaría pendiente por hacer.

