# Pruebas de revisión final (punto 33)

Ejecutar con Java 17, Maven, entorno gráfico y MySQL. Usar una base de pruebas con `base_de_datos.sql` y las variables COT_DB_URL, COT_DB_USER y COT_DB_PASSWORD. Desde ProyectoCotizaciones:

```sh
mvn test-compile exec:java -Dexec.classpathScope=test -Dexec.mainClass=com.proyectodb.PruebaBotones
```

La prueba crea una cotización con número aleatorio y elimina solo esa cotización al finalizar. Verifica Nuevo, Limpiar, Cancelar, Guardar (alta y modificación), Buscar, Deshabilitar, Habilitar, filtros de ambos estados, cálculos y Cerrar (confirmar y rechazar). Comprueba los datos directamente en MySQL y en la JTable. El flujo de GitHub Actions usa una base desechable.

La clase de ventana existente se conserva como JdiCotizacion. Los métodos de los puntos 28 y 29 son CotizacionDb.mostrarTabla(int status) y JdiCotizacion.llenarTabla(). Estado 0 = activo; 1 = inactivo.

En la revisión manual, repetir estos pasos desde NetBeans y comprobar que no se muestran mensajes de error. Los resultados de la ejecución automatizada se consultan en Actions.
