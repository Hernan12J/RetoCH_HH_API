# Autor: hhern
# Fecha: 03/28/2026
# language: es
  Característica: CRUD de posts
    @HH-1
    Escenario: Crear post correctamente
      Dado que "Hernan" consume el servicio
      Cuando crea un post
      Entonces la respuesta debe ser 201
      Y valida los datos del post
      Y el schema es valido

    @HH-2
    Escenario: Consultar post creado
      Dado que "Hernan" consume el servicio
      Cuando consulta el post
      Entonces la respuesta debe ser 200
      Y valida el post consultado

    @HH-3
    Escenario: Actualizar post
      Dado que "Hernan" consume el servicio
      Cuando actualiza el post
      Entonces la respuesta debe ser 200
      Y valida los datos actualizados

    @HH-4
    Escenario: Eliminar post
      Dado que "Hernan" consume el servicio
      Cuando elimina el post
      Entonces la respuesta debe ser 200