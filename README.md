# Pizza restaurant

A small Java program about threads. A chef and a waiter run as two separate threads and share one table that holds at most five pizzas.

- The chef makes ten pizzas and puts them on the table. If the table is full, the chef waits.
- The waiter takes ten pizzas from the table. If the table is empty, the waiter waits.
- `Bord` (the table) is the shared monitor. Both methods are `synchronized` and use `wait()` and `notifyAll()`, so the two threads never touch the table at the same time and neither of them spins while waiting.

The chef is a bit faster than the waiter, so pizzas slowly pile up on the table.

## Run it

```
javac *.java
java Main
```

```
kokk: la på en pizza  ('1' på bordet)
Servitør: hentet en pizza  ('0' på bordet)
kokk: la på en pizza  ('1' på bordet)
...
```
