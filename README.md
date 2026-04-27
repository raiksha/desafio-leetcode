# 238. Product of Array Except Self

**Plataforma:** [LeetCode](https://leetcode.com/problems/product-of-array-except-self/) &nbsp;|&nbsp; **Dificultad:** Medium &nbsp;|&nbsp; **Lenguaje:** Java

---

## 📋 Descripción del problema

Dado un arreglo de enteros `nums`, retornar un arreglo `resultado` tal que `resultado[i]` sea igual al producto de todos los elementos de `nums` **excepto** `nums[i]`.

El algoritmo debe ejecutarse en tiempo **O(n)** y **sin usar la operación de división**.

**Ejemplo:**
```
Entrada:   [1, 2, 3, 4]
Salida:    [24, 12, 8, 6]
```

**Caso borde contemplado:**
```
Entrada:   [-1, 1, 0, 3, -3]
Salida:    [0, 0, 9, 0, 0]
```

---

## 💡 Enfoque y solución

Se utilizan dos arreglos auxiliares:

- **`izq[i]`** → producto de todos los elementos a la *izquierda* de `i`
- **`der[i]`** → producto de todos los elementos a la *derecha* de `i`

El resultado final para cada posición `i` es simplemente `izq[i] * der[i]`.

```
nums  =  [  1,  2,  3,  4 ]
izq   =  [  1,  1,  2,  6 ]   (prefijos)
der   =  [ 24, 12,  4,  1 ]   (sufijos)
res   =  [ 24, 12,  8,  6 ]
```

### Complejidad
| | Complejidad |
|---|---|
| Tiempo | O(n) |
| Espacio | O(n) |

---

## 📁 Estructura del repositorio

```
├── src/
│   └── Main.java
├── .gitignore
└── README.md
```

---

## 🚀 Cómo ejecutar

```bash
# Compilar
javac src/Main.java -d out

# Ejecutar
java -cp out Main
```

---

## 👥 Equipo — System.out.Five()

| Integrante |
|---|
| Alexander Canario |
| Angela Galleguillos |
| Diego Castillo |
| Julio Oyarzún |
| María Constanza Riquelme |
| Pablo Fuentes |