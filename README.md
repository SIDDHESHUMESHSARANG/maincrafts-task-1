# DevSummit 2026 – Event Landing Page & Contact Form

A full-stack project featuring a modern event landing page (HTML/CSS) with a contact/inquiry form connected to a Java Spring Boot backend.

## Project Structure
```text
event-contact-app/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/devsummit/event/
        │       ├── EventAppApplication.java
        │       ├── ContactController.java
        │       └── ContactForm.java
        └── resources/
            ├── application.properties
            └── static/
                ├── index.html
                └── style.css
```

## How to Run in IntelliJ IDEA
1. Unzip `event-contact-app.zip`.
2. Open **IntelliJ IDEA** → **File > Open** → select the `event-contact-app` folder (containing `pom.xml`).
3. Wait for Maven to finish loading dependencies.
4. Run `src/main/java/com/devsummit/event/EventAppApplication.java`.
5. Open `http://localhost:8080` in your browser, fill out the form, and check the IntelliJ **Run** console for the printed submission.
