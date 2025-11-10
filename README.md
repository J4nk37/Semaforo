# 🚗 Control de Acceso Concurrente a un Aparcamiento con Semaphore

## 🧠 Descripción
Proyecto sencillo en **Java** que simula el acceso concurrente a un aparcamiento con plazas limitadas, usando la clase `Semaphore` de `java.util.concurrent`.

Solo **3 coches pueden aparcar al mismo tiempo**, aunque haya **7 coches en total** intentando entrar.  
Cada coche ocupa una plaza durante un tiempo aleatorio y luego sale, liberando su plaza.

---

## 🧩 Clases del proyecto

### 🔹 Aparcamiento.java
Gestiona las plazas del parking mediante un `Semaphore`.  
- Controla cuántos coches pueden entrar a la vez.  
- Muestra por consola los coches que entran, salen y el número de plazas ocupadas.

### 🔹 Coche.java
Representa a cada coche (un hilo).  
- Intenta aparcar.  
- Espera dentro del parking un tiempo aleatorio.  
- Sale y libera la plaza.

### 🔹 PrincipalParking.java
Clase principal que:
- Crea el aparcamiento con 3 plazas.  
- Lanza 7 hilos (uno por coche).  
- Espera a que todos terminen para finalizar la simulación.

---

## ⚙️ Requisitos
- **Java 17 o superior**
- (Opcional) **Visual Studio Code** con *Java Extension Pack* o cualquier IDE Java.

---

## ▶️ Ejecución
1. Coloca los tres archivos `.java` en la misma carpeta.  
2. Abre una terminal en esa carpeta.  
3. Compila y ejecuta:
   ```bash
   javac *.java
   java PrincipalParking
