# OwnStoreApp API Documentation

This project contains a REST API for managing **Categories**, **Products**, and **Orders**. Below are examples of how to interact with the new `Order` endpoints we just created.

## 📦 1. Create an Order with Products

When a customer checks out, you send a `POST` request to create the order along with the products (and quantities) they purchased.

**Endpoint:** `POST /ownstoreapp/api/orders`
**Header:** `Content-Type: application/json`

**Request Body Example:**
```json
{
  "customerName": "John Doe",
  "customerEmail": "john.doe@example.com",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 3,
      "quantity": 1
    }
  ]
}
```

**What it does:** 
It creates a new `OrderEntity` for John Doe. It then looks up Product `1` and Product `3` in the database, grabs their current prices, and creates two `OrderProductEntity` records linking them to the order. It returns the full order object.

---

## 🔍 2. Get All Orders

Retrieves a list of all orders placed in the system.

**Endpoint:** `GET /ownstoreapp/api/orders`

**Response Example:**
```json
[
  {
    "id": 1,
    "customerName": "John Doe",
    "customerEmail": "john.doe@example.com",
    "status": "PENDING",
    "createdAt": "2026-03-02T19:45:00.000",
    "orderProducts": [
      {
        "id": 1,
        "quantity": 2,
        "unitPrice": 25.0,
        "product": {
          "id": 1,
          "name": "Wireless Mouse",
          "price": 25.0
        }
      },
      {
        "id": 2,
        "quantity": 1,
        "unitPrice": 95.0,
        "product": {
          "id": 3,
          "name": "Mechanical Keyboard",
          "price": 95.0
        }
      }
    ]
  }
]
```

---

## 🛒 3. Get Details of a Specific Order

Retrieves a specific order.

**Endpoint:** `GET /ownstoreapp/api/orders/1`

**Response Example:**
```json
{
  "id": 1,
  "customerName": "John Doe",
  "customerEmail": "john.doe@example.com",
  "status": "PENDING",
  "createdAt": "2026-03-02T19:45:00.000",
  "orderProducts": [
    {
      "id": 1,
      "quantity": 2,
      "unitPrice": 25.0,
      "product": {
        "id": 1,
        "name": "Wireless Mouse",
        "price": 25.0
      }
    },
    {
      "id": 2,
      "quantity": 1,
      "unitPrice": 95.0,
      "product": {
        "id": 3,
        "name": "Mechanical Keyboard",
        "price": 95.0
      }
    }
  ]
}
```

---

## ✉️ 4. Get Orders for a Specific Customer

If you want to view a history of orders for a single user, you can query by their email.

**Endpoint:** `GET /ownstoreapp/api/orders/by-email?email=john.doe@example.com`

**Response Example:**
*(Returns a JSON array of orders identical to the format in #2 above)*

---

## 🚦 5. Update Order Status

When an order ships or is delivered, you can update its textual status (e.g., from `PENDING` to `SHIPPED`).

**Endpoint:** `PATCH /ownstoreapp/api/orders/1/status?status=SHIPPED`

**Response Example:**
```json
{
  "id": 1,
  "customerName": "John Doe",
  "customerEmail": "john.doe@example.com",
  "status": "SHIPPED",
  "updatedAt": "2026-03-02T19:50:00.000"
}
```

---

## 🧾 6. View Line Items for an Order

If you simply want to retrieve the specific products, quantities, and snapshotted prices for an order, you can hit this endpoint.

**Endpoint:** `GET /ownstoreapp/api/orders/1/items`

**Response Example:**
```json
[
  {
    "id": 1,
    "product": {
      "id": 1,
      "name": "Wireless Mouse",
      "price": 25.0
    },
    "quantity": 2,
    "unitPrice": 25.0
  }
]
```
*(Notice how `unitPrice` is stored directly on the line item. If the price of the Wireless Mouse changes to `30.0` tomorrow, this order will still correctly show that the user bought it for `25.0`!)*

---

## 🗑️ 7. Delete an Order

Deleting an order automatically deletes all associated `OrderProduct` records from the join table to avoid orphaned data!

**Endpoint:** `DELETE /ownstoreapp/api/orders/1`
