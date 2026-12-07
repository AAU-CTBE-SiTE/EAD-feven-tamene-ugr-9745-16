DROP TABLE IF EXISTS `customers`;
CREATE TABLE `customers` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


LOCK TABLES `customers` WRITE;

INSERT INTO `customers` VALUES (1,'abebe@gmail.com','Abebe'),(2,'hana@example.com','Hana'),(3,'dawit@example.com','Dawit'),(4,'marta@example.com','Marta'),(5,'yohannes@example.com','Yohannes');

UNLOCK TABLES;



DROP TABLE IF EXISTS `orders`;

CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `customer_id` bigint DEFAULT NULL,
  `product_name` varchar(255) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


LOCK TABLES `orders` WRITE;

INSERT INTO `orders` VALUES (1,101,'Samsung',29),(2,2,'Headphones',2),(3,3,'Dell Laptop',1),(4,3,'Mouse',5),(5,4,'Keyboard',2),(6,4,'Monitor',1),(7,5,'Tablet',2),(8,5,'Printer',1);

UNLOCK TABLES;

