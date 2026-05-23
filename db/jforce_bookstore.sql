-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: jforce_bookstore
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `books`
--

DROP TABLE IF EXISTS `books`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `books` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `active` bit(1) DEFAULT NULL,
  `author` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `genre` varchar(255) DEFAULT NULL,
  `inventory` bigint DEFAULT NULL,
  `publication_date` date DEFAULT NULL,
  `publisher` varchar(255) DEFAULT NULL,
  `reviews` double DEFAULT NULL,
  `status` bit(1) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `isbn` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_isbn` (`isbn`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `books`
--

LOCK TABLES `books` WRITE;
/*!40000 ALTER TABLE `books` DISABLE KEYS */;
INSERT INTO `books` VALUES (1,_binary '','F. Scott Fitzgerald','A classic American novel set in the Jazz Age. Follow Nick Carraway as he becomes entangled in the world of the mysterious Jay Gatsby.','Fiction',25,'1925-04-10','Scribner',4.5,_binary '','The Great Gatsby','9780743273565'),(2,_binary '','Harper Lee','A gripping tale of racial injustice and childhood innocence in the American South. Through Scout Finch, we explore themes of morality and prejudice.','Fiction',30,'1960-07-11','J.B. Lippincott & Co.',4.8,_binary '','To Kill a Mockingbird','9780061120084'),(3,_binary '','George Orwell','A dystopian masterpiece depicting a totalitarian society under constant surveillance. George Orwell\'s vision of a dark future remains remarkably relevant.','Dystopian',20,'1949-06-08','Secker and Warburg',4.6,_binary '','1984','9780451524935'),(4,_binary '','Jane Austen','Elizabeth Bennet navigates love, social class, and personal growth in this beloved romantic novel. A timeless story of wit and passion.','Romance',35,'1813-01-28','T. Egerton',4.7,_binary '','Pride and Prejudice','9780141439518'),(5,_binary '','J.D. Salinger','Follow Holden Caulfield through New York City as he grapples with adolescence, alienation, and the complexities of growing up.','Fiction',18,'1951-07-16','Little, Brown and Company',4,_binary '','The Catcher in the Rye','9780316769174'),(6,_binary '','Aldous Huxley','Aldous Huxley\'s visionary novel presents a future society built on stability, pleasure, and control. A thought-provoking exploration of utopia and dystopia.','Science Fiction',22,'1932-08-30','Chatto & Windus',4.4,_binary '','Brave New World','9780060085239'),(7,_binary '','J.R.R. Tolkien','Bilbo Baggins embarks on an unexpected adventure with dwarves and a wizard. A captivating fantasy quest filled with magic and wonder.','Fantasy',40,'1937-09-21','George Allen & Unwin',4.8,_binary '','The Hobbit','9780547928227'),(8,_binary '','J.K. Rowling','Young wizard Harry Potter discovers his magical heritage and attends Hogwarts School of Witchcraft and Wizardry. The beginning of an epic saga.','Fantasy',50,'1997-06-26','Bloomsbury Publishing',4.9,_binary '','Harry Potter and the Philosopher\'s Stone','9780439708180'),(9,_binary '','J.R.R. Tolkien','An epic fantasy trilogy following the journey of Frodo Baggins and the Fellowship as they seek to destroy the One Ring. A masterpiece of world-building.','Fantasy',35,'1954-07-29','George Allen & Unwin',4.9,_binary '','The Lord of the Rings','9780544003415'),(10,_binary '','Yuval Noah Harari','Yuval Noah Harari traces the history of humankind from the Stone Age to the modern day. A thought-provoking exploration of how we became human.','Non-Fiction',28,'2011-01-01','Harvill Secker',4.5,_binary '','Sapiens','9780062316097'),(11,_binary '','Tara Westover','Tara Westover\'s memoir of her escape from an abusive survivalist family and her journey toward education and self-discovery.','Biography',24,'2018-02-20','Random House',4.6,_binary '','Educated','9780399590504'),(12,_binary '','Matt Haig','Nora Seed discovers a magical library with books representing different versions of her life. A tale of hope and second chances.','Fiction',32,'2020-08-13','Viking',4.3,_binary '','The Midnight Library','9780020195238'),(13,_binary '','James Clear','James Clear reveals how tiny changes can lead to remarkable results. A practical guide to building good habits and breaking bad ones.','Self-Help',45,'2018-10-16','Avery',4.7,_binary '','Atomic Habits','9780735211292'),(14,_binary '','Frank Herbert','Frank Herbert\'s epic science fiction novel set on the desert planet Arrakis. A tale of politics, ecology, and human potential.','Science Fiction',19,'1965-06-01','Chilton Books',4.5,_binary '','Dune','9780441172719'),(15,_binary '','Henry Wadsworth Longfellow','A historical narrative poem by Henry Wadsworth Longfellow depicting the American Revolutionary events.','Poetry',10,'1860-01-01','Penguin Classics',4,_binary '','The Midnight Ride of Paul Revere','9780141436449'),(16,_binary '','Sarvesh','test','History',11,'2026-05-22','Sarvesh',12,_binary '','ABC','123231');
/*!40000 ALTER TABLE `books` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_role` (`role`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (1,'ADMIN'),(2,'USER');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) NOT NULL,
  `mobile` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `username` varchar(255) NOT NULL,
  `role_id` bigint DEFAULT NULL,
  `fullname` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_username` (`username`),
  UNIQUE KEY `uk_user_email` (`email`),
  KEY `FKp56c1712k691lhsyewcssf40f` (`role_id`),
  CONSTRAINT `FKp56c1712k691lhsyewcssf40f` FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'admin@gmail.com','8783192312','$2a$10$QpPPPwR4lb/5AMPQ1J2QveD9xHpCZKYJUC4Lc6OqTKdAbm4ubAC.u','admin',1,'admin'),(2,'sarvesh@gmail.com','82398028301','$2a$10$yOSNfFG/NwCVOElODuCll.QWy9Rh08o7dKMNPH5NCJcDxXPha93su','sarvesh',2,'sarvesh');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-23 13:43:41
