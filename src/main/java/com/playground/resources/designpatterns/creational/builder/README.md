# Builder Pattern

## Definiție

Builder este un **pattern de proiectare creațional** care permite construirea unui **obiect complex pas cu pas**, separând procesul de construcție de reprezentarea finală a obiectului.
Același proces de construcție poate produce astfel variante diferite ale produsului, fără a modifica logica din client. Construcția este împărțită în etape clare, iar fiecare builder concret decide cum se realizează fiecare etapă.

> Builder înseamnă construirea unui obiect complex prin pași bine definiți, astfel încât același proces să poată genera reprezentări diferite ale produsului.

## Scop

Scopul principal este separarea logicii de construcție a unui obiect de logica produsului și de cea a clientului, controlul asupra ordinii etapelor de construire și reutilizarea aceluiași proces pentru a obține reprezentări diferite. Patternul elimină nevoia de constructori cu foarte mulți parametri și permite adăugarea unor variante noi de produs fără a modifica procesul existent.

## Structură

![Builder Pattern](../../../../../../../resources/diagrams/creational/builder-pattern.png)

- **Product** este obiectul complex care se construiește pas cu pas.
- **Builder** declară metodele pentru construirea fiecărei părți a produsului.
- **ConcreteBuilder** implementează pașii de construcție pentru o anumită reprezentare și păstrează produsul rezultat.
- **Director** (opțional) definește ordinea în care sunt apelați pașii de construcție, lucrând doar cu interfața `Builder`.
- **Client** creează builderul concret, îl transmite directorului și obține produsul final.

## Problema identificată

Aplicația trebuie să construiască mesaje email care conțin mai multe părți: destinatarul, subiectul și conținutul. Același mesaj poate fi trimis în mai multe formate, de exemplu **text simplu** sau **HTML**, iar fiecare format completează aceste părți în mod diferit.
Dacă mesajele ar fi create direct în client, logica de construcție s-ar repeta pentru fiecare format, iar clientul ar depinde de detaliile fiecărei variante. Adăugarea unui format nou ar necesita modificarea codului existent, iar obiectele cu multe opțiuni ar duce la constructori mari, greu de citit și de întreținut.

## Soluția propusă

Builder introduce o clasă abstractă, `EmailBuilder`, care declară pașii de construcție `BuildTo()`, `BuildSubject()` și `BuildBody()` și păstrează produsul `EmailMessage`. Fiecare builder concret implementează pașii pentru propriul format: `SimpleTextEmailBuilder` construiește un email text, iar `HtmlEmailBuilder` construiește un email HTML.
Directorul (`EmailService`) definește ordinea pașilor prin metoda `Construct()` și lucrează doar cu interfața abstractă, fără să știe ce format este construit. Astfel, același proces produce reprezentări diferite ale mesajului, iar formate noi (de exemplu Markdown) pot fi adăugate fără a modifica `EmailService` sau clientul.

## Cazuri de utilizare

- Procesul de creare al unui obiect este complex și implică mai mulți pași.
- Obiectele trebuie construite pas cu pas, cu control asupra ordinii etapelor de construire.
- Același proces de construire trebuie să genereze reprezentări diferite ale aceluiași produs (ex. email text și email HTML).
- Se dorește separarea logicii de construcție de logica de utilizare a obiectului.
- Se dorește evitarea constructorilor foarte mari (telescoping constructors).
- Sisteme în care obiectele trebuie configurate gradual, cu validări intermediare.

## Avantaje

- Permite construirea obiectelor pas cu pas și oferă control asupra procesului de construcție
- Permite reutilizarea aceluiași cod de construire pentru reprezentări diferite ale produsului
- Respectă Single Responsibility Principle, separând logica de construcție de logica produsului
- Oferă flexibilitate în configurarea obiectelor complexe
- Îmbunătățește lizibilitatea codului pentru obiectele cu multe opțiuni de configurare

## Dezavantaje

- Crește complexitatea aplicației, deoarece necesită mai multe clase (Builder, ConcreteBuilder, Director)
- Poate introduce un overhead inutil în cazul obiectelor simple
- Necesită mai mult cod comparativ cu instanțierea directă prin constructor

## Concluzie

Builder este util atunci când un obiect complex trebuie construit în mai mulți pași, iar același proces trebuie să producă variante diferite ale produsului. Deși introduce clase suplimentare, oferă un control clar asupra construcției, face codul mai ușor de citit și permite extinderea aplicației cu reprezentări noi fără a modifica logica existentă.