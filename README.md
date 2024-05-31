# AIS-Practicas-4

Autor(es): Yassine Nassir

[Repositorio](https://github.com/YassineNy01/ais-y.nassir-2024-ghf)

[Aplicación Azure](http://ais-mipractica4.westeurope.azurecontainer.io:8080/)



![Captura](Nitflex.png)

# Ais-Practica 5-2024





**Pasos:**
Primero del todo tenemos que clonear nuestro repositorio ,este lo vamos a ejecutar con el GIT CMD que es la herramienta que viene junto con el GitHub de nuestra maquina,este paso se ejecuta con este comando:

![Captura](Fix1.png)
La captura es solo para demostrar el codigo ya que lo tenia ejecutado y por esto se puedo notar que estoy dentro de mi repositorio ya cloneado.

El siguiente paso sera crear nuestra rama fix/cancel-button con el comando 
```
git checkout -b feature/validate-movie-year
```
Hacemos lo mismo creado la rama del fix en la cual empezamos trabajando primero
```
git checkout -b feature/fix-cancel-button
```
Ahora que ya estamos dentro,podemos arreglar primero el botton Cancel en el editFilm.html de esta forma:
Cambiando el film con films.

![Captura](fixhtml.png)

Despues del fix podemos crear nuestro test e2e para comprobar que el boton funciona ,se llama FixCancelTest.java.

![Captura](fixtest.png)

Despues de este paso y al haber comprobado que nuestro test pasa en el VSCode podemos añadir los cambios ejecutando
```
git add .
git commit -m "Feature: Cancel button arreglado y test creado" 
git push origin feature/fix-cancel-button
```
el primer comando me suma todo los cambios de mi nueva rama ,el segundo para dejar un commit com el mensaje -m y el tercero hace el psuh que me lo envia al repositorio original.

Y como no tengo compañero de trabajo he hecho cada pull-request por separado y no me salienron conflictos.
Lo que falta despues de agregar mi rama es el pull-request.
Como estoy solo he hecho el pull-request manualmente ya que no podia hacerlo con comandos junto con mi compañero pero mas abajo especifico los pasos que hubieran sido ejecutados,despues de hacer el pull me ejecuta el Workflow2

[Workflow2](https://github.com/YassineNy01/ais-yassinenassir-2024-ghf/actions/runs/9319932984)

y al hacer merge se me ejecuta el workflow3

[Workflow3](https://github.com/YassineNy01/ais-yassinenassir-2024-ghf/actions/runs/9319953557)



Y ahora especifico los comandos que se tienen que ejecutar en consola para poder hacer merge 

Ejecutando esto comandos que con orden 
```
git checkout main
git merge feature/fix-cancel-button
git push
```
Primero haces el switch al main y luego mergeas con ella y al final push el todo.
Aqui dejo las fotos del pull hecho manuelmente:

![Captura](fix1_1.png)
![Captura](fix1test.png)

**Funcionalidad 1**

Los primeros pasos eran basicamente lo mismos que el fix1 he cambiado a la rama feature/validate-movie-year 
```
git checkout feature/validate-movie-year
```


y despues me fui al VSCode para empezar a crear la funcionalidad de esta manera:

El cambio para no accepta peliculas de año inferior a 1895
![Captura](filmserviceyear.png)

El test unitario para comprobar si sale la excepcion 
![Captura](mockitofilm.png)

El test e2e para comprobar que al crear una peli erronea sale la excepcion expectada
![Captura](filme2etest.png)

Despues de estos pasos y comprobando que funcionan todos estos test ejecuto lo siguiente
![Captura](funci1_pr.png)

Es como la parte del fix1 con el add y commit y push,despues de esto hago el pull request y como estoy solo lo hice desde navegador

![Captura](funci_pr.png)

Y otra vez se me ejecutado el workflow 2 con el check del pull y despues del merge me salio el workflow3 

[Workflow2](https://github.com/YassineNy01/ais-yassinenassir-2024-ghf/actions/runs/9319972997)

[Workflow3](https://github.com/YassineNy01/ais-yassinenassir-2024-ghf/actions/runs/9319990479)


En los dos casos salia un despliegue pero solo estamos interasados en el ultimo ya que el primero solo tiene el fix sin el año arreglado

La url es la siguiente con el ultimo hash

[Despliegue](http://ais-mipractica4.westeurope.azurecontainer.io:8080/)

![Captura](despliegue.png)

***Artefactos docker***

[Imagen docker](https://hub.docker.com/layers/yassineny01/nitflex/latest-32d9f1c140eace66490e311c4ddb8ad3d45c2b48/images/sha256-d321ef0f169b3eb66cb152847b2fe0fd7ed458d9cfbd949f5b1dbb34f15511c9?context=explore) 

El tag es el siguiente : latest-32d9f1c140eace66490e311c4ddb8ad3d45c2b48

Sobre el nightly que es el workflow 4 que me se ejecuta a las 00:00 y hace un test e2e en cada navegador pero en mi caso solo funciona el MacOs safari y su ultimo ejecucion 

[Workflow4](https://github.com/YassineNy01/ais-yassinenassir-2024-ghf/actions/runs/9303373090)










