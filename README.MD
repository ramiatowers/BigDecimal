# BigDecimal & IntList Lab

## BigDecimal Operations
- `roundToHundredth(BigDecimal) -> double`  
  Redondea a **2 decimales** con `RoundingMode.HALF_UP`.  
  Ej.: `4.2545` → `4.25`.

- `flipSignAndRoundToTenth(BigDecimal) -> double`  
  Invierte el signo y redondea a **1 decimal** (`HALF_UP`).  
  Ej.: `1.2345` → `-1.2`, `-45.67` → `45.7`.

> Nota: crear `BigDecimal` desde **String** (`new BigDecimal("4.2545")`) para evitar errores binarios de `double`.

## IntList Interface
```java
public interface IntList {
    void add(int number);
    int get(int id);
    int size();
}