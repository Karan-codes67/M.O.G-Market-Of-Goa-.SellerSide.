# Market of Goa – Seller App

Native Android app (Java) that lets food sellers in Goa list their products and showcase featured items.
It is the seller side of Market of Goa. The buyer side is a React Native app,
[Market of Goa – Buyer App]((https://github.com/Karan-codes67/M.O.G-Market-Of-Goa-.BuyerSide.)), and both share one Firebase backend.

## Features
- Seller registration and login with a required username
- Dashboard with a personal welcome and live product and order counts
- Add products with name, type, price, seller address and availability
- My Products list with multi-select delete
- Featured Products sections (Best Sellers, Today's Special, Must Try), with long-press to remove
- Products are tied to the seller's account, so each seller manages only their own listings

## Screenshots
| Login | Dashboard | My Products | Featured |
|---|---|---|---|
| <img width="180" alt="Login" src="https://github.com/user-attachments/assets/4582a5c1-f3b7-45aa-97c7-f70aa8f9ca10" /> | <img width="180" alt="Dashboard" src="https://github.com/user-attachments/assets/acc3cb81-9ed5-4b95-bb6e-14ce19eab855" /> | <img width="180" alt="My Products" src="https://github.com/user-attachments/assets/0e1d447a-9856-49c4-b2e9-09163af77fa1" /> | <img width="180" alt="Featured" src="https://github.com/user-attachments/assets/4bea721e-e053-4318-a1aa-56a3899d614b" /> |
## How the two apps connect
Both apps use the same Firebase project:
- **Authentication** for seller and buyer accounts
- **Cloud Firestore** for users, products and orders

A product a seller adds here shows up in the buyer app, and Firestore rules make sure
only the owner can edit or delete it.

## Tech Stack
Java · Android Studio · Firebase Authentication · Cloud Firestore · RecyclerView

## Roadmap
- Order management for sellers (accept, prepare, complete)
- Orders filtered per seller
- Buyer ordering from the React Native app
