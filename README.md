# Item_management_system
# Item Management REST API

A simple Java Spring Boot application to manage a collection of items in memory.

## Features

- Add a new item
- Get an item by ID
- Input validation (name required, Description required)
- In-memory storage using ArrayList

## How to Run

1. Clone the repo
```bash
git clone <your-repo-url>

2. Navigate to the project folder

cd Product


3. Build and run

mvn spring-boot:run


4. Access the API at

http://localhost:8080/api
5. API Endpoints

6. Add Item:

POST /items
Request Body
json:
{
  "id": 1,
  "name": "Laptop",
  "description": "Dell Inspiron",
  "price": 54000,
  "quantity": 13
}
Responses

201 CREATED → Item added

400 BAD REQUEST → Validation error

7. GET /items/{id}
GET /items/{id}

200 OK → Returns the item

404 NOT FOUND → Item not found

This fulfills **all requirements in task**:  
- Item model 
- In-memory storage 
- Add/Get API  
- Input validation 
- Documentation  


