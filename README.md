# api-gateway
The API Gateway acts as the single point of entry for your Angular frontend. It intercepts all incoming traffic, validates OAuth2/JWT security tokens against your running Keycloak server, handles Cross-Origin Resource Sharing (CORS), and routes requests cleanly to your internal microservices.

Open your web browser and go to `http://localhost:8089/actuator/prometheus