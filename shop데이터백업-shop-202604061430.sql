/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.19-11.7.2-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: shop
-- ------------------------------------------------------
-- Server version	10.6.23-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*M!100616 SET @OLD_NOTE_VERBOSITY=@@NOTE_VERBOSITY, NOTE_VERBOSITY=0 */;

--
-- Table structure for table `cart`
--

DROP TABLE IF EXISTS `cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `cart` (
  `user_id` varchar(50) DEFAULT NULL,
  `product_code` varchar(20) DEFAULT NULL,
  `quantity` int(11) DEFAULT NULL,
  `cart_time` datetime DEFAULT NULL,
  `option` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart`
--

LOCK TABLES `cart` WRITE;
/*!40000 ALTER TABLE `cart` DISABLE KEYS */;
INSERT INTO `cart` VALUES
('rhssun','1000002',1,'2026-03-17 06:15:41',0),
('rhssun','1000003',1,'2026-03-17 15:03:24',1006),
('rhssun','1000004',1,'2026-03-20 17:08:07',0),
('rhssun','1000005',2,'2026-03-11 16:52:03',NULL),
('topmajor','1000002',1,'2026-03-19 16:04:55',0),
('topmajor','1000003',1,'2026-03-23 14:34:52',0),
('topmajor','1000005',2,'2026-03-15 02:18:53',1000),
('topmajor','2000006',2,'2026-03-20 13:35:50',1000),
('topmajor','9000007',2,'2026-03-20 02:44:31',1006);
/*!40000 ALTER TABLE `cart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `category` (
  `id` varchar(4) DEFAULT NULL,
  `name` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category`
--

LOCK TABLES `category` WRITE;
/*!40000 ALTER TABLE `category` DISABLE KEYS */;
INSERT INTO `category` VALUES
('1000','떡 선물세트'),
('2000','계절상품'),
('3000','한과 선물세트'),
('9000','기타1');
/*!40000 ALTER TABLE `category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `options`
--

DROP TABLE IF EXISTS `options`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `options` (
  `product_code` int(11) DEFAULT NULL,
  `item_code` int(11) DEFAULT NULL,
  `item_name` varchar(30) DEFAULT NULL,
  `price` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `options`
--

LOCK TABLES `options` WRITE;
/*!40000 ALTER TABLE `options` DISABLE KEYS */;
INSERT INTO `options` VALUES
(0,1000,'광목(1단)',7000),
(1000002,1001,'광목(1단)',8000),
(1000002,1002,'광목(2단)',10000),
(0,1001,'광목(2단)',10000),
(0,1002,'홑양단(1단)',13000),
(0,1004,'홑양단(2단)',16000),
(0,1005,'겹양단(1단)',20000),
(0,1006,'겹양단(1단)',26000);
/*!40000 ALTER TABLE `options` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orderitems`
--

DROP TABLE IF EXISTS `orderitems`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `orderitems` (
  `order_no` varchar(20) DEFAULT NULL,
  `product_code` varchar(8) DEFAULT NULL,
  `option` varchar(20) DEFAULT NULL,
  `quantity` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orderitems`
--

LOCK TABLES `orderitems` WRITE;
/*!40000 ALTER TABLE `orderitems` DISABLE KEYS */;
INSERT INTO `orderitems` VALUES
('20260319_000012','1000002','null','3'),
('20260319_000012','1000003','1006','1'),
('20260319_000012','1000005','1000','2'),
('20260319_000013','1000002','null','3'),
('20260319_000013','1000003','1006','1'),
('20260319_000013','1000005','1000','2'),
('20260319_000001','1000002','null','3'),
('20260319_000001','1000003','1006','1'),
('20260319_000001','1000005','1000','2'),
('20260319_000015','1000002','null','3'),
('20260319_000015','1000003','1006','1'),
('20260319_000015','1000005','1000','2'),
('20260319_000016','9000007','1000','2'),
('20260319_000017','9000007','1000','2'),
('20260319_000018','2000006','null','1'),
('20260320_000019','1000003','1006','1'),
('20260320_000019','9000007','1006','2'),
('20260320_000020','2000006','1000','2'),
('20260320_000021','1000002','null','1'),
('20260320_000021','1000005','null','2'),
('20260321_000022','1000003','1006','1'),
('20260321_000022','2000006','1000','2'),
('20260323_000023','1000005','1000','2'),
('20260323_000023','2000006','1000','2'),
('20260323_000022','1000005','1000','2'),
('20260323_000022','2000006','1000','2'),
('20260406_000025','1000003','1006','1');
/*!40000 ALTER TABLE `orderitems` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` int(11) DEFAULT NULL,
  `order_no` varchar(20) DEFAULT NULL,
  `order_name` varchar(20) DEFAULT NULL,
  `order_phone` varchar(20) DEFAULT NULL,
  `order_email` varchar(20) DEFAULT NULL,
  `receiver` varchar(20) DEFAULT NULL,
  `receiver_phone` varchar(20) DEFAULT NULL,
  `zip_code` varchar(10) DEFAULT NULL,
  `receiver_address` varchar(50) DEFAULT NULL,
  `receiver_address2` varchar(50) DEFAULT NULL,
  `card_num` varchar(20) DEFAULT NULL,
  `pay_type` varchar(10) DEFAULT NULL,
  `pay` varchar(2) DEFAULT NULL,
  `order_date` datetime DEFAULT NULL,
  `orderer` varchar(20) DEFAULT NULL,
  `price` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES
(14,'20260319_000001','류흥선','010-4146-9931','topmajor@naver.com','류흥선','010-4146-9931','31100','충남 천안시 서북구 부성6길 11','11','1234-5678-9123-4567','card','N','2026-03-19 04:49:33',NULL,85000),
(19,'20260320_000019','류흥선','010-4146-9931','topmajor@naver.com','라해심','010-9104-9931','31100','충남 천안시 서북구 부성6길 11','102동309','1234-5678-9123-4567','bank','Y','2026-03-20 02:47:02','topmajor',162500),
(20,'20260320_000020','류흥선','010-4146-9931','topmajor@naver.com','류흥선','010-4146-9931','31100','충남 천안시 서북구 부성6길 11','102동309','1234-5678-9123-4567','bank','Y','2026-03-20 13:36:01','topmajor',85000),
(21,'20260320_000021','라해심','010-9104-9931','rhssun@naver.com','라해심','010-9104-9931','31100','충남 천안시 서북구 부성6길 11','102동309','2345-6789-1234-5678','card','N','2026-03-20 17:37:14','rhssun',108000),
(24,'20260323_000022','류흥선','010-4146-9931','topmajor@naver.com','류성훈','010-4146-9931','31100','충남 천안시 서북구 부성6길 11','102동309','1234-5678-9123-4567','bank','N','2026-03-23 14:35:51','topmajor',248000),
(NULL,'20260406_000025','라해심','010-9104-9931','rhssun@naver.com','라해심','010-9104-9931','31100','충남 천안시 서북구 부성6길 11','102-309','1234-4567-1111-2232','card','N','2026-04-06 14:24:13','rhssun',80000);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `product`
--

DROP TABLE IF EXISTS `product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `product` (
  `product_code` varchar(8) DEFAULT NULL,
  `product_name` varchar(100) DEFAULT NULL,
  `brand` varchar(100) DEFAULT NULL,
  `category` char(4) DEFAULT NULL,
  `price` varchar(100) DEFAULT NULL,
  `description` text DEFAULT NULL,
  `detail_info` text DEFAULT NULL,
  `shipping_type` varchar(100) DEFAULT NULL,
  `shipping_cost` varchar(100) DEFAULT NULL,
  `purchase_limit` varchar(100) DEFAULT NULL,
  `shipping_info` varchar(200) DEFAULT NULL,
  `receive_method` varchar(100) DEFAULT NULL,
  `image` varchar(255) DEFAULT NULL,
  `free_limit` varchar(100) DEFAULT NULL,
  `option` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product`
--

LOCK TABLES `product` WRITE;
/*!40000 ALTER TABLE `product` DISABLE KEYS */;
INSERT INTO `product` VALUES
('1000001','약과세트','해담해담','2000','56000','<p>상품</p>',NULL,'1','2500','옵션당 최소 1개','','1','http://localhost:9931/photo/1773770959857154_약과.jpg','30000',0),
('1000002','유밀과세트','해담','1000','55000','<p>상품</p>',NULL,'2','2500','','','2','http://localhost:9931/photo/1773770979857146_유밀과.jpg',NULL,0),
('1000003','대추찰편','해담12','1000','54000','<figure class=\"image\"><img style=\"aspect-ratio:500/500;\" src=\"http://localhost:9931/photo/6ba0858a-937e-4ec2-8666-02a833a41050_대추.jpg\" width=\"500\" height=\"500\"></figure><p>111</p>','<figure class=\"image\"><img style=\"aspect-ratio:500/500;\" src=\"http://localhost:9931/photo/241a2bce-84e3-4690-9873-7aba356586ab_9구.jpg\" width=\"500\" height=\"500\"></figure>','3','22','한개','','2','http://localhost:9931/photo/1773770997240129_대추.jpg','1',0),
('1000004','사과단자','해담','9000','55000','<p>상품</p>',NULL,'1','2500','','','2','http://localhost:9931/photo/1773771017972393_사과.jpg',NULL,0),
('1000005','수수팥경단','해담','1000','55000','<p>상품</p>',NULL,'1','2500','','','','http://localhost:9931/photo/1773771036798844_수수팥.jpg',NULL,0),
('2000006','프리미엄 한과세트','해담','2000','55000','상품',NULL,'1','2500','','','','http://localhost:9931/photo/1771638918381727_1000000027_main_011.jpg',NULL,0),
('2000007','9구 한과세트','해담','2000','55000','상품',NULL,'1','2500','','','','http://localhost:9931/photo/177163894461937_1000000026_main_056.jpg',NULL,0),
('9000007','새우포','해담','9000','77000',NULL,NULL,'1',NULL,'10개 아성','','1','http://localhost:9931/photo/1771637068666963_1000000031_detail_09.jpg',NULL,0);
/*!40000 ALTER TABLE `product` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `product2`
--

DROP TABLE IF EXISTS `product2`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `product2` (
  `product_code` varchar(8) DEFAULT NULL,
  `product_name` varchar(100) DEFAULT NULL,
  `brand` varchar(100) DEFAULT NULL,
  `category` char(4) DEFAULT NULL,
  `price` varchar(100) DEFAULT NULL,
  `description` varchar(100) DEFAULT NULL,
  `shipping_type` varchar(100) DEFAULT NULL,
  `shipping_cost` varchar(100) DEFAULT NULL,
  `purchase_limit` varchar(100) DEFAULT NULL COMMENT '구매제한',
  `shipping_info` varchar(100) DEFAULT NULL,
  `receive_method` varchar(100) DEFAULT NULL COMMENT '수령방법',
  `image` varchar(255) DEFAULT NULL,
  `free_limit` varchar(100) DEFAULT NULL COMMENT '무료조건금액'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product2`
--

LOCK TABLES `product2` WRITE;
/*!40000 ALTER TABLE `product2` DISABLE KEYS */;
INSERT INTO `product2` VALUES
('1000001','프리미엄 한과세트','해담해담','2000','56000','상품','1','2500','옵션당 최소 1개','제품상세정보','1','https://godomall-storage.cdn-nhncommerce.com/de97ab12bf2aa746ea9729412927bf9e/goods/1000000019/image/main/1000000015_main_076.png','30000'),
('1000002','유밀과세트','해담','1000','55000','상품','1','2500','','','','https://godomall-storage.cdn-nhncommerce.com/de97ab12bf2aa746ea9729412927bf9e/goods/1000000018/image/detail/1000000018_detail_073.jpg',NULL),
('1000003','대추찰편','해담12','5000','400','111','3','22','한개','222','2','https://godomall-storage.cdn-nhncommerce.com/de97ab12bf2aa746ea9729412927bf9e/goods/1000000017/image/main/1000000017_main_06.jpg','1'),
('1000004','유밀과세트','해담','1000','55000','상품','1','2500','','','2','https://godomall-storage.cdn-nhncommerce.com/de97ab12bf2aa746ea9729412927bf9e/goods/1000000016/image/detail/1000000016_detail_01.jpg',NULL),
('1000005','유밀과세트','해담','1000','55000','상품','1','2500','','','','https://godomall-storage.cdn-nhncommerce.com/de97ab12bf2aa746ea9729412927bf9e/goods/1000000015/image/main/1000000015_main_089.jpg',NULL),
('2000006','프리미엄 한과세트','해담','2000','55000','상품','1','2500','','','',NULL,NULL),
('2000007','9구 한과세트','해담','2000','55000','상품','1','2500','','','',NULL,NULL),
('2000008','유밀과세트','해담','2000','55000','상품','1','2500','','','',NULL,NULL);
/*!40000 ALTER TABLE `product2` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sample`
--

DROP TABLE IF EXISTS `sample`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `sample` (
  `ID` varchar(20) NOT NULL COMMENT '아이디',
  `NAME` varchar(100) NOT NULL COMMENT '이름',
  `DESCRIPTION` varchar(200) DEFAULT NULL COMMENT '설명',
  `USE_YN` char(1) NOT NULL COMMENT '사용여부 (Y/N)',
  `REG_USER` varchar(50) NOT NULL COMMENT '등록자',
  `REG_DATE` datetime NOT NULL DEFAULT current_timestamp() COMMENT '등록일시'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sample`
--

LOCK TABLES `sample` WRITE;
/*!40000 ALTER TABLE `sample` DISABLE KEYS */;
INSERT INTO `sample` VALUES
('1','성훈','아들','Y','topmajuor','2026-02-03 22:13:49');
/*!40000 ALTER TABLE `sample` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sample2`
--

DROP TABLE IF EXISTS `sample2`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `sample2` (
  `ID` varchar(20) NOT NULL COMMENT '아이디',
  `NAME` varchar(100) NOT NULL COMMENT '이름',
  `DESCRIPTION` varchar(200) DEFAULT NULL COMMENT '설명',
  `USE_YN` char(1) NOT NULL COMMENT '사용여부 (Y/N)',
  `REG_USER` varchar(50) NOT NULL COMMENT '등록자',
  `REG_DATE` datetime NOT NULL DEFAULT current_timestamp() COMMENT '등록일시',
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sample2`
--

LOCK TABLES `sample2` WRITE;
/*!40000 ALTER TABLE `sample2` DISABLE KEYS */;
INSERT INTO `sample2` VALUES
('1','성훈','아들','Y','topmajuor','2026-02-03 22:13:49');
/*!40000 ALTER TABLE `sample2` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `user_id` varchar(20) DEFAULT NULL,
  `user_name` varchar(20) DEFAULT NULL,
  `password` varchar(60) DEFAULT NULL,
  `email` varchar(30) DEFAULT NULL,
  `hp` varchar(20) DEFAULT NULL,
  `address` varchar(100) DEFAULT NULL,
  `address2` varchar(100) DEFAULT NULL,
  `zip_code` varchar(10) DEFAULT NULL,
  `role` varchar(10) DEFAULT NULL,
  `kakao_id` varchar(20) DEFAULT NULL,
  `naver_id` varchar(50) DEFAULT NULL,
  `point` decimal(10,0) DEFAULT NULL,
  `card_num` varchar(20) DEFAULT NULL,
  `card_exp` varchar(10) DEFAULT NULL,
  `card_cvc` decimal(10,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES
('topmajor','류흥선','$2a$10$KBNcBeOhCPaF38DGGH85IOLmCQnnaeX.wL7t5q5NhKddTNJ7l79Aq','topmajor@naver.com','010-4146-9931','충남 천안시 서북구 부성6길 11','102동309','31100','admin','4759326795','m8taP0dE6WeiUfNDFShZ1fQuLF9jyDgh5OlDIryYMzc',NULL,NULL,NULL,NULL),
('topmajor2','류성훈','$2a$10$pXFDnq3oXB.10HHOYEwqy.qe7mTOaZdM/Mx/8oCS61tmZJv9HJmpW','topmajor@naver.com','010-1234-4512','경기 성남시 분당구 내정로 54','111-1208','13607','user','','',NULL,NULL,NULL,NULL),
('rhssun','라해심','$2a$10$9dK53brqvH6OVO154qZ1xeSI6p7LqIfsPEDbk6XDIbR0nydiaYSh6','rhssun@naver.com','010-9104-9931','충남 천안시 서북구 부성6길 11','102-309','31100','user','22','33',NULL,'1','08/21',NULL);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'shop'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*M!100616 SET NOTE_VERBOSITY=@OLD_NOTE_VERBOSITY */;

-- Dump completed on 2026-04-06 14:30:20
