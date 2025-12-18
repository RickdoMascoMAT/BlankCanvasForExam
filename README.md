# Java OOP Exam Blank Canvas

Canvas riutilizzabile per esami OOP con gerarchie semplici (classe base + 2 sottoclassi), gestore con due liste e CLI a 8 opzioni.

## 📚 DOCUMENTAZIONE

### 📄 Documenti Essenziali:
- **[PIANO_STUDIO.md](PIANO_STUDIO.md)** ⭐ - Piano completo di studio con tutti i concetti
- **[SNIPPETS_CODICE.md](SNIPPETS_CODICE.md)** 🚀 - Collezione snippet pronti da copiare (OPEN BOOK!)

## Struttura Canvas
- `src/it/exam/canvas/domain/BaseItem.java` — classe base con id autoincrementale, Comparable/Cloneable.
- `src/it/exam/canvas/domain/TypeA.java` — prima sottoclasse d'esempio (personalizza i campi).
- `src/it/exam/canvas/domain/TypeB.java` — seconda sottoclasse d'esempio (personalizza i campi).
- `src/it/exam/canvas/manager/Registry.java` — manager con due liste (primaria/secondaria), stubs di metodi comuni.
- `src/it/exam/canvas/util/InputUtils.java` — utility di input da terminale.
- `src/it/exam/canvas/App.java` — CLI menu 8 opzioni.

## Come usare
1. Rinomina il package `it.exam.canvas` (se necessario) e i nomi classi/campi secondo il tema dell'esame (es. Booking/DomesticBooking/InternationalBooking, Animal/Dog/Cat, ecc.).
2. In `TypeA`/`TypeB`: sostituisci i campi placeholder; override di `rangeKey()` per ricerche per prezzo/età/anno.
3. In `Registry`: adatta i metodi `addTypeAFromInput`/`addTypeBFromInput`, i testi e le operazioni (move/remove) al dominio richiesto.
4. In `App`: aggiorna le etichette del menu e l'instradamento delle opzioni.

## Compilazione ed esecuzione (senza build tool)
In PowerShell (Windows):

```powershell
# crea cartella out
New-Item -ItemType Directory -Force -Path out | Out-Null

# compila tutti i sorgenti in out
javac -d out -sourcepath src $(Get-ChildItem -Recurse -Filter *.java src | % { $_.FullName })

# esegui
java -cp out it.exam.canvas.App
```

Se `javac`/`java` non sono nel PATH, apri il terminale "Terminale Java" dell'IDE o configura JDK.

---

📌 **Consiglio per l'esame:** Tieni aperto `SNIPPETS_CODICE.md` e usa CTRL+F per trovare velocemente il codice che ti serve!
