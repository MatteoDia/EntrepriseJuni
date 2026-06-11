# Enterprise Apps matteo.diaz.niembro

Werkend prototype van een vernieuwde website voor **Solidariteit Anderlecht**, een NGO die zich inzet voor gemeenschapsopbouw en hulp aan mensen die het minder breed hebben.

## Architectuur-overzicht

```mermaid
flowchart TB
    subgraph pages [Pagina's]
        Index["/  Index"]
        New["/new  Nieuw evenement"]
        Details["/details/{id}  Details"]
        About["/about  Over ons"]
        Contact["/contact  Contact"]
    end

    subgraph spring [Spring Boot]
        Controllers[Controllers]
        Services[Services]
        Repositories[JPA Repositories]
    end

    subgraph data [Data]
        H2[(H2 Database)]
        Mailtrap[Mailtrap SMTP]
    end

    Index --> Controllers
    New --> Controllers
    Details --> Controllers
    About --> Controllers
    Contact --> Controllers
    Controllers --> Services
    Services --> Repositories
    Repositories --> H2
    Contact --> Mailtrap
```

| Pagina   | Route            | Beschrijving                                      |
|----------|------------------|---------------------------------------------------|
| Index    | `/`              | Tabel met 10 laatste evenementen (titel + org.)   |
| New      | `/new`           | Formulier met validatie om evenement toe te voegen|
| Details  | `/details/{id}`  | Alle details van één evenement (niet in navigatie)|
| About    | `/about`         | Adres, contact en beschrijving van de NGO         |
| Contact  | `/contact`       | Contactformulier met e-mail via Mailtrap          |

### Datamodel

- **Event**: tijdstip, titel, omschrijving, organisatie, e-mail contactpersoon, locatie (FK)
- **Location**: id, naam, adres, capaciteit (personen)

## Gebruikte frameworks en libraries

| Technologie              | Versie   | Doel                              |
|--------------------------|----------|-----------------------------------|
| Java                     | 21       | Programmeertaal                   |
| Spring Boot              | 3.4.5    | Backend framework                 |
| Spring Web MVC           | —        | HTTP controllers en routing       |
| Spring Data JPA          | —        | Database-persistentie             |
| Spring Validation        | —        | Formuliervalidatie                |
| Spring Mail              | —        | E-mail verzenden via Mailtrap     |
| Thymeleaf                | —        | Server-side HTML templates        |
| H2 Database              | —        | In-memory database (prototype)  |
| Tailwind CSS (CDN)       | 3.x      | Styling en responsive layout      |
| Google Fonts (Inter)     | —        | Typografie                        |

## Documentatie en tutorials

- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/reference/)
- [Spring MVC – Form Validation](https://spring.io/guides/gs/validating-form-input/)
- [Spring Boot + Thymeleaf](https://www.thymeleaf.org/doc/tutorials/3.1/thymeleafspring.html)
- [Spring Boot Email with Mailtrap](https://mailtrap.io/blog/spring-boot-send-email/)
- [Tailwind CSS Documentation](https://tailwindcss.com/docs)
- [H2 Database Console](https://www.h2database.com/html/main.html)


## Geschiedenis AI-chats

### Chat 1 – Opmaak en CSS-design

**Gebruiker:**
Ik wil dat mijn website een professionele en moderne uitstraling heeft die past bij een NGO. Welke kleurencombinaties, lettertypes en CSS-opmaak raad je aan?

**AI:**
Gebruik een rustige en professionele kleurencombinatie zoals groen en wit om vertrouwen en gemeenschapsgevoel uit te stralen. Kies voor een duidelijk lettertype zoals Roboto of Open Sans. Maak gebruik van CSS Flexbox voor de navigatie, card-layouts voor evenementen en subtiele hover-effecten voor een moderne gebruikerservaring.

---

### Chat 2 – Responsief ontwerp

**Gebruiker:**
Hoe kan ik ervoor zorgen dat mijn Thymeleaf-pagina's goed werken op mobiele apparaten met CSS?

**AI:**
Gebruik media queries om de lay-out aan te passen aan kleinere schermen. Werk met flexibele breedtes (`max-width: 100%`), Flexbox of CSS Grid en zorg ervoor dat navigatie-elementen en formulieren gebruiksvriendelijk blijven op smartphones.

---

### Chat 3 – Formulier validatie

**Gebruiker:**
Hoe implementeer ik invoervalidatie in een Spring Boot-applicatie voor een formulier om evenementen toe te voegen?

**AI:**
Gebruik Jakarta Validation annotaties zoals `@NotBlank`, `@Size`, `@Future` en `@Valid` in je modelklassen. Vang validatiefouten op via een `BindingResult` in je controller en toon de foutmeldingen in Thymeleaf met `th:errors`.

---

### Chat 4 – Repository en databasevragen

**Gebruiker:**
Wat is de beste manier om gegevens uit een H2-database op te halen in Spring Boot?

**AI:**
Maak gebruik van Spring Data JPA repositories door interfaces te laten erven van `JpaRepository`. Hierdoor krijg je standaard CRUD-functionaliteiten en kun je eenvoudig extra query-methodes definiëren indien nodig.

---

### Chat 5 – Thymeleaf-vragen

**Gebruiker:**
Hoe kan ik een lijst met evenementen dynamisch weergeven in Thymeleaf?

**AI:**
Gebruik `th:each` om door een collectie te itereren die vanuit de controller wordt meegegeven aan het model.



## Project uitvoeren

### Vereisten

- **Java 21** (of hoger — JDK 23 werkt ook)
- **Maven 3.9+** (inbegrepen via `mvnw` / `mvnw.cmd`)
- **IntelliJ IDEA** 2022.3 of nieuwer (aanbevolen)
- Optioneel: [Mailtrap](https://mailtrap.io) account voor het contactformulier

### IntelliJ IDEA — project openen

1. Start IntelliJ IDEA
2. Kies **File → Open** en selecteer de map `EntrepriseJuni` (of het `pom.xml`-bestand)
3. Kies **Open as Project** en wacht tot Maven alle dependencies heeft gedownload
4. Ga naar **File → Project Structure → Project** en stel de **SDK** in op **Java 21** of hoger  
   (bijv. `C:\Users\<jouw-naam>\.jdks\openjdk-23.0.1`)
5. Klik rechts op `NgoApplication.java` → **Run 'NgoApplication'**  
   Of gebruik de vooraf aangemaakte run-configuratie **NgoApplication** (map `.run/`)
6. Open de browser op **http://localhost:8080**

> **Tip:** Als IntelliJ Maven niet herkent, klik op het Maven-icoon rechts → **Reload All Maven Projects**.

### Build verifiëren (optioneel)

```bash
# Windows
.\mvnw.cmd clean verify

# macOS / Linux
./mvnw clean verify
```

### Stap 1 – Repository clonen

```bash
git clone https://github.com/<jouw-gebruikersnaam>/EntrepriseJuni.git
cd EntrepriseJuni
```

### Stap 2 – Mailtrap configureren (optioneel maar aanbevolen)

1. Maak een gratis account op [mailtrap.io](https://mailtrap.io)
2. Ga naar **Email Testing → Inboxes → SMTP Settings**
3. Stel de credentials in via omgevingsvariabelen:

**Windows (PowerShell):**
```powershell
$env:MAILTRAP_USERNAME="jouw-username"
$env:MAILTRAP_PASSWORD="jouw-password"
```

**macOS / Linux:**
```bash
export MAILTRAP_USERNAME="jouw-username"
export MAILTRAP_PASSWORD="jouw-password"
```

Of pas `src/main/resources/application.properties` aan met je eigen Mailtrap-gegevens.

### Stap 3 – Applicatie starten

```bash
mvn spring-boot:run
```

De applicatie draait op: **http://localhost:8080**

### Stap 4 – Pagina's testen

| Actie                         | URL                          |
|-------------------------------|------------------------------|
| Homepagina (index)            | http://localhost:8080/       |
| Nieuw evenement               | http://localhost:8080/new    |
| Details (klik op tabelknop)   | http://localhost:8080/details/1 |
| Over ons                      | http://localhost:8080/about  |
| Contact                       | http://localhost:8080/contact|
| H2 database console           | http://localhost:8080/h2-console |

**H2 login:** JDBC URL `jdbc:h2:mem:ngodb`, username `sa`, password leeg.

### Validatie testen

1. Ga naar `/new` en klik **Opslaan** zonder velden in te vullen → foutmeldingen verschijnen
2. Vul een ongeldig e-mailadres in → validatiefout op e-mailveld
3. Vul alles correct in → redirect naar index met succesmelding

## Projectstructuur

```
src/main/java/be/ehb/ngo/
├── NgoApplication.java          # Startpunt
├── config/DataSeeder.java       # Voorbeelddata
├── controller/                  # MVC controllers
├── dto/                         # Formulier-DTO's met validatie
├── model/                       # JPA entities (Event, Location)
├── repository/                  # Spring Data repositories
└── service/                     # Businesslogica en mail

src/main/resources/
├── application.properties       # Configuratie
└── templates/                   # Thymeleaf HTML-pagina's
```

## Auteur

**Matteo Diaz Niembro** – EHB Student  
E-mail: matteo.diaz.niembro@student.ehb.be
