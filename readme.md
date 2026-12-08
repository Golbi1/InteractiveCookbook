
# InteractiveCookbook

## 1. Descrierea proiectului

InteractiveCookbook este o aplicație web destinată gestionării
interactive a cărților de bucate și a rețetelor culinare.

Aplicația permite organizarea informațiilor într-o structură
ierarhică, utilizând șablonul de proiectare Composite.

Utilizatorii pot adăuga cărți de bucate, rețete, componente,
ingrediente, instrucțiuni, fotografii și timere.

Datele sunt salvate permanent într-o bază de date H2 și sunt
accesibile prin intermediul unui REST API și al unei interfețe web.

## 2. Tehnologii utilizate

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API
- H2 Database
- Gradle
- HTML5
- CSS3
- JavaScript
- Git și GitHub
- IntelliJ IDEA

## 3. Obiectivele proiectului

- Implementarea șablonului de proiectare Composite.
- Gestionarea datelor într-o structură arborescentă.
- Implementarea unui REST API folosind Spring Boot.
- Integrarea unei baze de date relaționale.
- Implementarea funcționalităților ADD, VIEW și SUMMARY.
- Realizarea unei interfețe web interactive.
- Utilizarea Git pentru gestionarea versiunilor.

## 4. Design Pattern – Composite

Șablonul Composite permite organizarea obiectelor într-o
structură arborescentă și tratarea uniformă a obiectelor
individuale și a grupurilor de obiecte.

Clasa abstractă Element reprezintă baza structurii.

Clasele Composite sunt:

- Cookbook
- Recipe
- Component

Clasele Leaf sunt:

- Ingredient
- Instruction
- Photo
- Timer

Structura ierarhică a aplicației:

```text
Element
├── Cookbook
│   └── Recipe
│       └── Component
│           ├── Ingredient
│           ├── Instruction
│           ├── Photo
│           └── Timer
```

Metodele principale sunt:

- print() – afișarea structurii ierarhice.
- getWeight() – calcularea greutății totale.
- getTime() – calcularea timpului total.
- add() – adăugarea unui element în structură.
- remove() – eliminarea unui element din structură.

Metodele getWeight() și getTime() permit calcularea recursivă
a statisticilor pentru componente, rețete și cărți de bucate.

## 5. Arhitectura aplicației

Aplicația utilizează o arhitectură pe mai multe niveluri:

```text
Web Interface
      |
      v
REST Controller
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
H2 Database
```

### Model Layer

Conține clasele care reprezintă entitățile aplicației și
implementarea șablonului Composite.

### Controller Layer

Primește cererile HTTP și furnizează răspunsuri prin REST API.

### Service Layer

Conține logica aplicației, gestionează operațiile asupra
entităților și calculează statisticile.

### Repository Layer

Asigură comunicarea cu baza de date prin Spring Data JPA.

### Presentation Layer

Interfața web este implementată folosind HTML, CSS și JavaScript.

Comunicarea cu backend-ul se realizează prin Fetch API.

## 6. Structura proiectului

```text
InteractiveCookbook/
├── src/
│   ├── main/
│   │   ├── java/com/example/interactivecookbook/
│   │   │   ├── modles/
│   │   │   │   ├── Element.java
│   │   │   │   ├── Cookbook.java
│   │   │   │   ├── Recipe.java
│   │   │   │   ├── Component.java
│   │   │   │   ├── Ingredient.java
│   │   │   │   ├── Instruction.java
│   │   │   │   ├── Photo.java
│   │   │   │   └── Timer.java
│   │   │   ├── controllers/
│   │   │   │   └── CookbookController.java
│   │   │   ├── services/
│   │   │   │   └── CookbookService.java
│   │   │   ├── repositories/
│   │   │   │   ├── CookbookRepository.java
│   │   │   │   ├── RecipeRepository.java
│   │   │   │   ├── ComponentRepository.java
│   │   │   │   └── ElementRepository.java
│   │   │   ├── Main.java
│   │   │   └── InteractiveCookbookApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── style.css
│   │       │   ├── script.js
│   │       │   └── imagini culinare
│   │       └── application.properties
│   └── test/
├── build.gradle
├── settings.gradle
├── .gitignore
└── README.md
```

## 7. Funcționalitățile aplicației

### ADD

Permite adăugarea următoarelor tipuri de obiecte:

- Cookbook
- Recipe
- Component
- Ingredient
- Instruction
- Photo
- Timer

Fiecare obiect este asociat nivelului corespunzător din
structura ierarhică și este salvat în baza de date.

### VIEW

Permite vizualizarea:

- Tuturor cărților de bucate.
- Rețetelor asociate.
- Componentelor fiecărei rețete.
- Ingredientelor și cantităților.
- Instrucțiunilor de preparare.
- Fotografiilor.
- Timpilor de preparare.

### SUMMARY

Permite calcularea și afișarea statisticilor:

- Greutatea totală a ingredientelor.
- Timpul total în secunde.
- Timpul total în minute.
- Numărul de rețete.
- Numărul de componente.
- Numărul de elemente.

Statisticile sunt disponibile la nivel de Cookbook,
Recipe și Component.

## 8. REST API

URL de bază:

http://localhost:8080/api/cookbooks

### ADD Endpoints

| Metodă | Endpoint | Parametri |
|---|---|---|
| POST | /api/cookbooks | name |
| POST | /api/cookbooks/{id}/recipes | name |
| POST | /api/cookbooks/recipes/{id}/components | name |
| POST | /api/cookbooks/components/{id}/ingredients | name, grams |
| POST | /api/cookbooks/components/{id}/instructions | text |
| POST | /api/cookbooks/components/{id}/photos | url |
| POST | /api/cookbooks/components/{id}/timers | seconds |

### VIEW Endpoints

| Metodă | Endpoint | Descriere |
|---|---|---|
| GET | /api/cookbooks | Toate cărțile |
| GET | /api/cookbooks/{id} | O carte |
| GET | /api/cookbooks/recipes/{id} | O rețetă |
| GET | /api/cookbooks/components/{id} | O componentă |

### SUMMARY Endpoints

| Metodă | Endpoint | Descriere |
|---|---|---|
| GET | /api/cookbooks/{id}/summary | Statistici carte |
| GET | /api/cookbooks/recipes/{id}/summary | Statistici rețetă |
| GET | /api/cookbooks/components/{id}/summary | Statistici componentă |

## 9. Exemple de utilizare REST API

Adăugarea unei cărți de bucate:

```http
POST /api/cookbooks?name=ItalianRecipes
```

Adăugarea unei rețete:

```http
POST /api/cookbooks/1/recipes?name=Pizza
```

Adăugarea unei componente:

```http
POST /api/cookbooks/2/components?name=Dough
```

Pentru adăugarea unei componente se utilizează endpoint-ul:

```http
POST /api/cookbooks/recipes/2/components?name=Dough
```

Adăugarea unui ingredient:

```http
POST /api/cookbooks/components/3/ingredients?name=Flour&grams=300
```

Vizualizarea tuturor cărților:

```http
GET /api/cookbooks
```

Obținerea statisticilor unei cărți:

```http
GET /api/cookbooks/1/summary
```

Identificatorii utilizați în exemple trebuie înlocuiți
cu identificatorii existenți în baza de date.

## 10. Baza de date

Aplicația utilizează H2 Database în modul persistent.

Configurarea se realizează în application.properties.

```properties
spring.datasource.url=jdbc:h2:file:./data/cookbookdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

Tabelele principale sunt:

- ELEMENTS
- COOKBOOKS
- RECIPES
- COMPONENTS
- INGREDIENTS
- INSTRUCTIONS
- PHOTOS
- TIMERS

Pentru moștenirea entităților este utilizată strategia
InheritanceType.JOINED.

Consola bazei de date este disponibilă la:

http://localhost:8080/h2-console

Date de conectare:

- JDBC URL: jdbc:h2:file:./data/cookbookdb
- Username: sa
- Password: fără parolă

Configurația este destinată utilizării locale, în scop educațional.

## 11. Instalarea și rularea aplicației

### Cerințe

- Java JDK 21
- Git
- IntelliJ IDEA sau un alt IDE compatibil cu Java

### Clonarea repository-ului

```bash
git clone https://github.com/Golbi1/InteractiveCookbook.git
cd InteractiveCookbook
```

### Rularea pe Windows

```powershell
.\gradlew.bat bootRun
```

### Rularea pe Linux sau macOS

```bash
./gradlew bootRun
```

Alternativ, aplicația poate fi pornită din IntelliJ IDEA
prin rularea clasei InteractiveCookbookApplication.

### Accesarea aplicației

http://localhost:8080

Baza de date este creată automat la prima pornire.

## 12. Interfața web

Interfața web utilizează un design modern, cu temă întunecată.

Aceasta conține:

- Dashboard cu statistici generale.
- Vizualizarea structurii ierarhice.
- Formular dinamic pentru adăugarea elementelor.
- Afișarea fotografiilor culinare.
- Panou pentru afișarea statisticilor.
- Buton pentru actualizarea datelor.
- Mesaje de succes și de eroare.

## 13. Version Control – Git

Pentru dezvoltarea proiectului au fost utilizate branch-uri
separate pentru fiecare funcționalitate.

| Branch | Descriere |
|---|---|
| master | Versiunea principală |
| future/database | Integrarea bazei de date |
| feature/rest-api-add | Implementarea ADD |
| feature/rest-api-view | Implementarea VIEW |
| feature/rest-api-summary | Implementarea SUMMARY |
| feature/web-interface | Implementarea interfeței web |

După implementare și testare, fiecare funcționalitate
a fost integrată în branch-ul master.

## 14. Testarea aplicației

Au fost efectuate teste funcționale manuale prin REST API
și prin intermediul interfeței web.

| Test | Rezultat |
|---|---|
| Adăugare Cookbook | PASS |
| Adăugare Recipe | PASS |
| Adăugare Component | PASS |
| Adăugare Ingredient | PASS |
| Adăugare Instruction | PASS |
| Adăugare Photo | PASS |
| Adăugare Timer | PASS |
| Vizualizare structură ierarhică | PASS |
| Calculare statistici | PASS |
| Persistența datelor după restart | PASS |

Rezultat final: 10/10 teste funcționale manuale finalizate.

## 15. Concluzii

InteractiveCookbook demonstrează utilizarea șablonului
Composite pentru gestionarea structurilor arborescente.

Proiectul integrează programarea orientată pe obiecte,
servicii REST, persistența datelor și o interfață web
interactivă.

Funcționalitățile principale ADD, VIEW și SUMMARY permit
gestionarea și vizualizarea eficientă a informațiilor
culinare.

## 16. Autor

Sebastian Golban

Proiect academic – Șabloane de proiectare software.
