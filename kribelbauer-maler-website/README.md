# Kribelbauer GbR – Website (Redesign)

Neue, mobil-optimierte Website für die Ludwig Kribelbauer GbR (Maler &amp; Tapezierer, Augsburg) als Ersatz für die alte, technisch veraltete Seite. Reines HTML/CSS/JS ohne Build-Schritt – lässt sich auf jedem einfachen Webspace hosten.

## Struktur

```
index.html        Startseite
leistungen.html    Wärmedämmung, Altbausanierung, Tapezieren, weitere Leistungen
referenzen.html     Projekt-Galerie (aktuell mit Platzhaltern)
kontakt.html        Angebotsformular, Öffnungszeiten, Anfahrt
impressum.html      Impressum & Datenschutzerklärung
404.html            Fehlerseite
assets/css/style.css  Design-System (Farben, Typografie, Komponenten)
assets/js/main.js     Mobile Navigation, Formular-Validierung & -Versand
assets/img/          Favicon / Monogramm
```

## Lokal ansehen

```bash
cd kribelbauer-maler-website
python3 -m http.server 8080
# dann im Browser: http://localhost:8080
```

## Vor dem Livegang unbedingt erledigen

1. **Formular anbinden** – in `kontakt.html` das `<form id="contact-form" action="https://formspree.io/f/YOUR_FORM_ID" …>` mit einer echten [Formspree](https://formspree.io)-Formular-ID (oder einem anderen Formular-Dienst) ersetzen. Bis dahin zeigt das Formular beim Absenden nur einen Hinweis, statt zu versenden.
2. **Echte Fotos einsetzen** – die Referenzgalerie (`referenzen.html`, Startseiten-Teaser) und der Hero-Bereich nutzen aktuell gestaltete Platzhalter, da für die alte Seite keine Bilddateien vorlagen (nur tote Links auf einen nicht mit exportierten `_files`-Ordner). Sobald Projektfotos vorliegen, die `.gallery-tile`-Platzhalter durch `<img>`-Tags ersetzen.
3. **Rechtstexte prüfen lassen** – Impressum wurde unverändert aus der alten Seite übernommen. Die Datenschutzerklärung wurde inhaltlich an den neuen technischen Aufbau angepasst (kein Kartendienst-Embed mehr, keine Tracking-Cookies, externer Formular-Dienstleister) und sollte vor Veröffentlichung von einem Rechtsbeistand geprüft werden – insbesondere sobald der konkrete Formular-Anbieter feststeht.
4. Optional: fehlende Inhalte ergänzen, die auf der alten Seite nur als Platzhaltertext existierten (Team, Stellenangebote, Lieferanten, konkrete Referenzprojekte) – dafür gibt es aktuell bewusst keine eigenen Seiten/Sektionen.

## Design

- Ein Akzentton (Terrakotta/Orange) auf neutralem Grau/Weiß, ein Radius-System (Buttons/Badges = Pill, Karten = 16px, Formularfelder = 10px).
- Schriftart: System-Font-Stack (kein Google Fonts-Einbindung, dadurch keine Drittanbieter-Anfrage und ein einfacheres Datenschutz-Kapitel). Bei Bedarf lässt sich später eine selbst gehostete Webfont-Datei ergänzen.
- Vollständig responsiv, mobile Navigation als Vollbild-Drawer, Formular mit Inline-Validierung und Live-Status statt `alert()`.
