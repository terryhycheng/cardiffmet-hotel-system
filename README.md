# Cardiff Met Hotel System

An academic project for designing a console-based hotel management system.

## Objectives

- Model everyday front-desk tasks, from guest check-in to check-out.
- Practise object-oriented design by separating the console interface, hotel operations, reporting, and data storage.

## Scope

The design covers these workflows:

- **Staff:** Sign in and out, check guests in, and check guests out.
- **Managers:** Perform staff tasks, view occupied rooms, search and amend or delete bookings, manage room categories and nightly rates, and view occupancy reports.
- **Storage:** Save booking records to a local CSV file.

## Tech Stack

- **Java 26** and **Apache Maven**
- **OpenCSV** for CSV storage, **Lombok** for Java boilerplate, and **JUnit 4** for unit testing
- **Mermaid** for design diagrams

## Getting Started

Install JDK 26 and Apache Maven, then run the following from the project root to check the Maven setup:

```sh
mvn test
```

The [Java source files](src/main/java/com/terryhycheng/hotel/) are a scaffold for the class diagram. The methods are still unimplemented, so there is no working application to launch yet.

## Diagrams

Browse the [Mermaid source files](docs/diagrams/) for the system design:

- [System architecture](docs/diagrams/system-architecture.mmd), [class diagram](docs/diagrams/class-diagram.mmd), and [use cases](docs/diagrams/usecase.mmd)
- Guest check-in: [activity diagram](docs/diagrams/check-in-activity-diagram.mmd) and [sequence diagram](docs/diagrams/check-in-sequence.mmd)
- Booking updates: [activity diagram](docs/diagrams/update-booking-activity-diagram.mmd) and [sequence diagram](docs/diagrams/update-booking-sequence-diagram.mmd)

## Disclaimer

This project is for academic use only. Its security safeguards are limited. Do not deploy or use it in production, and do not enter real guest data.
