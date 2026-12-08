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
| <img src="screenshots/login.png" width="180"> | <img src="screenshots/dashboard.png" width="180"> | <img src="screenshots/my-products.png" width="180"> | <img src="screenshots/featured.png" width="180"> |

## How the two apps connect
Both apps use the same Firebase project:
- **Authentication** for seller and buyer accounts
- **Cloud Firestore** for users, products and orders

A product a seller adds here shows up in the buyer app, and Firestore rules make sure
only the owner can edit or delete it.

## Tech Stack
Java · Android Studio · Firebase Authentication · Cloud Firestore · RecyclerView

## Run it yourself
1. Clone the repo and open it in Android Studio.
2. Create a Firebase project, add an Android app with package name `com.example.myapplication`,
   and place its `google-services.json` in the `app/` folder.
3. Enable **Email/Password** sign-in and create a **Cloud Firestore** database.
4. Run the app on an emulator or device.

## Roadmap
- Order management for sellers (accept, prepare, complete)
- Orders filtered per seller
- Buyer ordering from the React Native app
