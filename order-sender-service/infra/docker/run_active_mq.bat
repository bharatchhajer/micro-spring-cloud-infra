docker run -d --name activemq -p 61616:61616  -p 8161:8161  --network ecommerce-network -e ACTIVEMQ_ADMIN_LOGIN=admin -e ACTIVEMQ_ADMIN_PASSWORD=admin rmohr/activemq
