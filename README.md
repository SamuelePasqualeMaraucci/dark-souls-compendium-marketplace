# Dark Souls Compendium & Marketplace

A Spring Boot web application that combines a Dark Souls knowledge base with a player-to-player trading marketplace.

The project allows users to explore detailed information about bosses, areas, enemies, items, rings and boss souls from the original Dark Souls, while also providing a marketplace where players can create trade posts and communicate with each other through an integrated messaging system.

---

## Features

### Compendium

- Browse all Dark Souls bosses
- Browse areas and locations
- Browse enemies and unique enemies
- Browse consumable items
- Browse key items
- Browse upgrade materials
- Browse rings
- Browse boss souls
- Search entities by name
- Detailed pages with images, lore and drop information
- Navigation between related entities (bosses, areas, enemies and items)

### Marketplace

- User registration
- User login and logout
- Create trade posts
- Edit trade posts
- Delete trade posts
- View personal trade posts
- Contact other users
- Private conversations linked to trade posts
- Integrated messaging system

### User Interface

- Responsive design with Bootstrap 5
- Shared navigation bar
- Modern card-based layouts
- Detailed pages with images
- Consistent styling across the application

---

## Technologies Used

### Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

### Frontend

- Thymeleaf
- Bootstrap 5
- HTML5
- CSS3

### Database

- H2 Database

### Build Tool

- Maven

---

## Project Structure

```text
src/main/java
├── controller
├── model
├── repository
├── service
└── seed

src/main/resources
├── templates
├── static
└── application.properties
```

---

## Main Entities

- Boss
- Enemy
- Area
- Item
- Ring
- Soul
- TradePost
- TradeMessage
- User

---

## Running the Project

Clone the repository:

```bash
git clone https://github.com/SamuelePasqualeMaraucci/dark-souls-compendium-marketplace.git
```

Open the project with your preferred IDE (Eclipse or IntelliJ IDEA).

Run:

```text
SoulsApplication.java
```

The application will be available at:

```text
http://localhost:8080
```

---

## Future Improvements

### Security & Infrastructure

- Spring Security integration
- BCrypt password encryption
- User roles and permissions
- MySQL or PostgreSQL support
- Online deployment

### Marketplace

- Improved conversation management
- Image upload for trade posts
- Notifications for new messages

### User Experience

- Further UI/UX improvements
- Additional responsive design enhancements
- Improved navigation and search experience

### Compendium Expansion

The current database was primarily designed to validate the application's data model and entity relationships. Future versions will significantly expand the amount of game content available.

- Expansion of the Dark Souls database
- Additional bosses, enemies, NPCs and items
- More detailed lore and gameplay information
- Additional relationships between game entities
- Greater coverage of the original game's content
- More images

### Internationalization

- Italian / English language support

## Author

**Samuele Maraucci**

Bachelor's Degree in Computer Science  
University of Naples Parthenope

GitHub: https://github.com/SamuelePasqualeMaraucci

## Disclaimer

Dark Souls and all related assets belong to FromSoftware and Bandai Namco Entertainment.

This project was created for educational and portfolio purposes only.
