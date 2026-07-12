# ColorCheck

Web-Anwendung zur Prüfung von Farbkontrast (nach WCAG) und zur Simulation von
Farbfehlsichtigkeit. Server-gerendert mit Spring Boot und Thymeleaf, ohne
zusätzliches clientseitiges JavaScript.

## Funktionen
- Kontrastprüfung zweier Farben mit Bewertung der WCAG-Stufen AA und AAA
  (jeweils für normalen und großen Text).
- Simulation eines hochgeladenen Bildes für Protanopie, Deuteranopie und Tritanopie.

## Technologie
- Java 25, Spring Boot 4.1.0, Thymeleaf, Maven. Basis-Package: `colorcheck`.
- Bildverarbeitung mit der Java-Standardbibliothek (java.awt / ImageIO), ohne
  zusätzliche Bibliotheken.

## Architektur
Die fachliche Logik ist bewusst frei von Framework-Abhängigkeiten:
- `color`    – Farbwert (RgbColor), Hex-Parsing, sRGB-Linearisierung
- `contrast` – relative Leuchtdichte, Kontrastverhältnis, WCAG-Bewertung
- `vision`   – Transformationsmatrizen sowie Pixel- und Bildsimulation

Spring wird nur in `web` (Controller) und `config` (Verdrahtung der Beans)
verwendet. Dadurch ist der Kern ohne Spring-Kontext testbar.

## Build und Start
    mvn spring-boot:run
Anschließend im Browser öffnen: http://localhost:8080

## Tests
    mvn test
Die fachliche Logik wurde testgetrieben entwickelt. Als Prüfwerte dienen
nachvollziehbare Referenzen, z. B. Schwarz auf Weiß = 21:1 sowie die bekannten
WCAG-Schwellen (4,5:1 / 3:1 / 7:1). Die Web-Ebene wird mit MockMvc geprüft.
