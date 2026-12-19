import numpy as np
import matplotlib.pyplot as plt

# 1. Datos del problema
theta_grados = np.array([25.0, 27.0, 29.0, 31.0, 33.0, 35.0, 37.0, 39.0, 41.0, 43.0, 45.0])
aceleracion = np.array([1.69, 2.10, 2.41, 2.89, 3.18, 3.49, 3.78, 4.15, 4.33, 4.72, 5.11])

# 2. Cálculos matemáticos
theta_rad = np.radians(theta_grados)
x = np.tan(theta_rad)
y = aceleracion / np.cos(theta_rad)

# 3. Regresión lineal (Calcula la pendiente 'm' y el corte 'b')
m, b = np.polyfit(x, y, 1)

# Imprimir los resultados numéricos en consola
print("--- EJERCICIO 66: Resultados ---")
print(f"Gravedad experimental (pendiente): {m:.2f} m/s²")
print(f"Coeficiente de fricción (mu_c): {-b / m:.3f}")
print(f"Porcentaje de error en g: {abs(9.81 - m) / 9.81 * 100:.2f}%")

# 4. CREACIÓN DE LA GRÁFICA
# Calculamos los puntos "Y" perfectos de la recta para poder dibujarla
y_recta = (m * x) + b

# Configurar el lienzo
plt.figure(figsize=(8, 6))

# Dibujar los puntos de la tabla (Puntos rojos)
plt.scatter(x, y, color='red', label='Datos del experimento')

# Dibujar la línea de tendencia (Línea azul)
plt.plot(x, y_recta, color='blue', label=f'Línea de tendencia: y = {m:.2f}x {b:.2f}')

# Adornos de la gráfica (títulos, cuadrícula, etc)
plt.title('Gráfico de $a_x / \cos\\theta$ vs $\\tan\\theta$', fontsize=14)
plt.xlabel('$\\tan\\theta$', fontsize=12)
plt.ylabel('$a_x / \cos\\theta$ (m/s²)', fontsize=12)
plt.grid(True, linestyle='--', alpha=0.6) # Cuadrícula de fondo
plt.legend() # Mostrar leyendas

# ¡Mostrar la gráfica en pantalla!
plt.show()