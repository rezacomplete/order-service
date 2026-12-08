# order-service

```bash
curl -i -X POST 'http://localhost:9002/orders' \
  -H 'Content-Type: application/json' \
  -d '{"isbn":"1234567891","quantity":3}'
```

```bash
curl http://localhost:9002/orders
```


Load docker image into minikube:

```bash
docker save order-service:latest | minikube -p polar image load -
minikube -p polar image ls | grep order-service
```
