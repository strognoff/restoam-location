# RestoAM Location
Location module for RestoAM (Asset Management).

## API

### Location fields
- name
- addressLine1
- addressLine2
- city
- state
- postcode
- country
- notes
- createdDate (ISO-8601)

### Endpoints
- GET /restoam/locations/{id}
- GET /restoam/locations?page=0&size=10&sortBy=createdDate&sortDir=desc&name=&city=&country=
- POST /restoam/locations
- PUT /restoam/locations/{id}
- DELETE /restoam/locations/{id}

### OpenAPI
- /v3/api-docs
- /swagger-ui.html

## Notes
Assets should reference Location by `locationId` (UUID). The UI should allow lookup between Assets and Locations.

## Running the Application with Docker

```bash
docker build -t restoam-location:latest .
# redirect the port
docker run -d -p 8081:8080 --name restoam-location-container restoam-location:latest
```
