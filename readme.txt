Restaurant Reservation System APIs

- Develop using Springboot and Java 17
- Used H2 database. No default entries during startup
- Added unit test
- Reservation reminders runs every 5 minutes

Postman collections:

1. Create a reservation

curl --location 'http://localhost:8001/v1/restaurant/reservation/' \
--header 'Content-Type: application/json' \
--data-raw '{
    "name": "Cv",
    "phoneNumber": "918",
    "email" : "c@x.com",
    "dateTime": "2027-01-18T19:15",
    "guestsCount": 5,
    "preferredCommunication": "SMS"
}'

2. Cancel a reservation

curl --location --request PATCH 'http://localhost:8001/v1/restaurant/reservation/cancel/1' \
--data ''

3. Fetch a reservation base on customer email address

curl --location 'http://localhost:8001/v1/restaurant/reservation/c@x.com'

4. Update a reservation date/time and guest count

curl --location 'http://localhost:8001/v1/restaurant/reservation/update' \
--header 'Content-Type: application/json' \
--data '{
    "id": 3,
    "dateTime": "2027-08-14T17:00:00",
    "guestsCount": 11
}'

