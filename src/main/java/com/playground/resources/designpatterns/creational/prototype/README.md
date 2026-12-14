# Prototype Pattern

## Definiție

Prototype este un **pattern de proiectare creațional** care permite **crearea de obiecte noi prin clonarea unor obiecte existente**, fără a depinde direct de clasele lor concrete.
Este utilizat atunci când crearea unui obiect de la zero este costisitoare sau complicată. Patternul definește o interfață comună pentru clonare și oferă, de regulă, două forme de copiere: **Shallow Copy** (copiere superficială), în care obiectele interne sunt partajate cu originalul, și **Deep Copy** (copiere profundă), în care și obiectele interne sunt copiate.

> Prototype înseamnă crearea unor obiecte noi prin copierea unui obiect deja configurat, în loc de a-l construi din nou de la zero.

## Scop

Scopul principal este evitarea repetării unor operații de inițializare costisitoare, reducerea dependenței clientului de clasele concrete și generarea rapidă a unor variații pornind de la o stare inițială. Patternul oferă control asupra modului de copiere, astfel încât copiile pot partaja sau nu datele interne cu obiectul original.

## Structură

![Prototype Pattern](../../../../../../../resources/diagrams/creational/prototype-pattern.png)

- **Prototype** declară metodele de clonare a obiectului (`shallowCopy()` și `deepCopy()`).
- **ConcretePrototype** implementează metodele de clonare și decide ce părți ale obiectului sunt copiate și în ce mod.
- **Client** creează obiecte noi prin clonarea unui prototip existent, fără a apela constructorul clasei concrete.

## Problema identificată

Aplicația lucrează cu documente PDF, iar citirea unui document este o operație costisitoare, deoarece presupune încărcarea fișierului și extragerea informațiilor (titlu, autor, conținut).
Dacă pentru fiecare instanță nouă documentul ar fi citit din nou, aplicația ar repeta aceeași operație lentă de fiecare dată. În plus, la copierea obiectului există riscul ca mai multe instanțe să partajeze din greșeală aceleași date interne, astfel încât modificarea unei instanțe să le afecteze și pe celelalte.

## Soluția propusă

Prototype introduce interfața `DocumentPrototype`, care declară metodele `shallowCopy()` și `deepCopy()`. Clasa concretă `PDFReader` citește documentul o singură dată prin metoda `read()`, iar instanțele noi sunt obținute prin clonarea obiectului deja inițializat.
`shallowCopy()` folosește mecanismul `clone()` din Java și copiază doar referința către `DocumentInfo`, deci copia și originalul partajează aceleași informații. `deepCopy()` creează în plus un obiect `DocumentInfo` nou prin constructorul de copiere, astfel încât copia devine complet independentă de original. Clientul (`PrototypePatternDemo`) poate alege tipul de copiere potrivit, fără a repeta citirea documentului.

## Cazuri de utilizare

- Crearea unui obiect este costisitoare (inițializare complexă, citire de fișiere, conexiuni, parsare de date) și este mai eficient să fie clonat un obiect existent.
- Se dorește evitarea dependenței directe de clasele concrete, iar instanțele trebuie create dinamic.
- Numărul de combinații posibile de obiecte este mare, iar folosirea constructorilor ar complica mult codul.
- Sisteme care folosesc documente, template-uri sau configurații reutilizabile (ex. documente PDF, configurații grafice, obiecte UI).
- Framework-uri care trebuie să creeze obiecte fără a cunoaște tipul concret la compilare.
- Se dorește păstrarea unei stări inițiale (baseline) și generarea unor variații ale acesteia.

## Avantaje

- Permite clonarea obiectelor fără o dependență directă de clasele lor concrete
- Elimină repetarea codului de inițializare prin reutilizarea unor prototipuri deja configurate
- Facilitează crearea obiectelor complexe într-un mod mai simplu și mai eficient
- Oferă o alternativă la moștenire pentru presetări sau configurații predefinite

## Dezavantaje

- Clonarea obiectelor complexe, în special a celor cu referințe circulare, poate fi dificil de implementat corect
- Copierea profundă devine complicată atunci când obiectele conțin structuri interne complexe
- Copierea profundă a obiectelor mari poate crește consumul de memorie

## Concluzie

Prototype este util atunci când crearea unui obiect este costisitoare și este mai eficient să fie copiat un obiect deja inițializat. Copierea superficială este rapidă, dar partajează datele interne cu originalul, în timp ce copierea profundă oferă copii complet independente, cu un cost mai mare de memorie și implementare. Alegerea între cele două depinde de cât de independente trebuie să fie copiile.