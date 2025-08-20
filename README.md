# Conversor de Monedas en Java 💱

Este proyecto es un conversor de monedas desarrollado en **Java** que consume una API pública de tasas de cambio, analiza la respuesta en **JSON** utilizando la librería **Gson**, y permite convertir valores desde USD a otras monedas de interés.

## 🚀 Tecnologías utilizadas
- Java 11+
- Gradle
- Gson (Google JSON library)
- HttpClient (incluido en Java 11+)

## 📂 Estructura del proyecto
```
src
 └── main
      └── java
           └── com.millo.conversor
                 ├── ApiService.java        # Cliente HTTP para consumir la API
                 ├── ExchangeRate.java      # Modelo de datos para mapear JSON
                 └── CurrencyConverter.java # Clase principal con lógica de conversión
build.gradle                                # Configuración del proyecto
```

## ⚙️ Instalación y configuración

1. Clona este repositorio o descarga el ZIP.  
   ```bash
   git clone https://github.com/tuusuario/conversor_monedas.git
   cd conversor_monedas
   ```

2. Asegúrate de tener instalado **Java 11+** y **Gradle**.  

3. Compila el proyecto:  
   ```bash
   gradle build
   ```

4. Ejecuta el programa:  
   ```bash
   gradle run
   ```

## 💡 Uso

1. El programa pedirá que ingreses una **moneda de destino** (ej: EUR, COP, MXN, BRL, ARS).  
2. Luego solicitará una **cantidad en USD**.  
3. Finalmente mostrará el resultado de la conversión.  

Ejemplo:  
```
Ingrese la moneda destino (EUR, COP, MXN, BRL, ARS): COP
Ingrese cantidad en USD: 10
10.0 USD = 39700.0 COP
```

## 🌍 API utilizada
[ExchangeRate.host](https://exchangerate.host) - API gratuita para tasas de cambio.

---
✍️ Desarrollado como parte de un desafío de programación en Java.
