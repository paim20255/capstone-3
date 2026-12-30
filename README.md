<p align="center">
  <img src="frontend/assets/ninjava-avatar.png" alt="NinJava Game Store logo" width="140">
</p>

<h1 align="center">NinJava Game Store</h1>

<p align="center">
  A full-stack video game store built for Capstone 3 — browse games and gear,
  search and filter the catalog, manage your profile, and build your cart.
</p>

<!-- Add a screenshot of the home page here. Save it as docs/screenshot.png and uncomment:
![NinJava Game Store home page](docs/screenshot.png)
-->

## About

NinJava Game Store is a full-stack e-commerce style web application. A Java
REST API serves the product catalog, user accounts, profiles, and shopping
carts, and a custom-designed frontend consumes that API to present a bold,
editorial storefront for games and gaming gear.

## Features

- **Product catalog** — games and gear & accessories loaded live from the API
- **Search, filters, and sorting** — search as you type, filter by category,
  genre, and price, sort by price, name, rating, or discount, with removable
  filter chips and a live result count
- **Product quick view** — details, pricing, and savings at a glance
- **User accounts** — register and log in with token-based authentication
- **Profile management** — view and update your profile information
- **Shopping cart** — add items (login required), adjust quantities, apply
  promo codes, and check out through a guided demo checkout
- **Wishlist** — save products for later
- **Responsive design** — works on desktop and mobile

## Tech Stack

| Layer    | Technology                          |
| -------- | ----------------------------------- |
| Backend  | Java, Maven, REST API               |
| Frontend | HTML, CSS, JavaScript               |
| Auth     | Bearer token                        |
| Tools    | IntelliJ IDEA, Git, GitHub          |

## Project Structure

```text
capstone-3/
├── .github/          # GitHub workflows (must live at the repo root)
├── .gitignore
├── backend/          # Java REST API (Maven project)
│   └── pom.xml
├── docs/             # README images
└── frontend/         # Website
    ├── index.html    # Storefront (self-contained page)
    └── assets/       # Product images and logo
```

## Getting Started

### Prerequisites

- Java JDK (version used by the backend project)
- IntelliJ IDEA (or another Java IDE)
- A local database configured for the backend, if required by your setup

### 1. Run the backend

1. Open the `capstone-3` folder in IntelliJ IDEA (open the folder, not the
   `pom.xml`).
2. Right-click `backend/pom.xml` and choose **Add as Maven Project**.
3. Run the backend application. The API listens on `http://localhost:8080`.

### 2. Run the frontend

Open the `frontend` folder and open `index.html` in your browser.

The frontend automatically connects to the backend at
`http://localhost:8080`. Make sure the backend is running first.

## API Overview

| Method | Endpoint                    | Description                              |
| ------ | --------------------------- | ---------------------------------------- |
| GET    | `/products`                 | List products (supports `cat`, `subCategory`, `minPrice`, `maxPrice` filters) |
| GET    | `/categories`               | List product categories                  |
| POST   | `/register`                 | Create a user account                    |
| POST   | `/login`                    | Log in and receive an auth token         |
| GET    | `/profile`                  | Get the logged-in user's profile         |
| PUT    | `/profile`                  | Update the logged-in user's profile      |
| GET    | `/cart`                     | Get the logged-in user's cart            |
| POST   | `/cart/products/{id}`       | Add a product to the cart                |
| DELETE | `/cart`                     | Empty the cart                           |

Authenticated requests send the token as an `Authorization: Bearer <token>`
header. Checkout is a front-end demo flow; the API does not process orders
or payments.

## Interesting Code

One piece of code I found interesting is the product update method in the
backend service layer:

![Product update method](docs/interesting-code.png)


## Author

[Nate The Great!?] — Capstone 3
