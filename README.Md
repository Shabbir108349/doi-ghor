### Routes
To check the health of the program
````bash
GET localhost:8080/public/health-check
````
To add a product as an admin
````bash
POST localhost:8080/admin/add-product
````
To delete a product as an admin

````bash
DELETE localhost:8080/admin/delete-product
````

To get All product

````bash
GET localhost:8080/public/get-all
````
To get a single product
````bash
GET localhost:8080/public/get-product-by-id/{id}
````
To place an order
````bash
POST localhost:8080/user/add-order
````