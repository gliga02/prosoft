/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - rentskioprema
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`rentskioprema` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `rentskioprema`;

/*Table structure for table `klijent` */

DROP TABLE IF EXISTS `klijent`;

CREATE TABLE `klijent` (
  `sifraKlijenta` int(11) NOT NULL AUTO_INCREMENT,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  `telefon` varchar(20) NOT NULL,
  PRIMARY KEY (`sifraKlijenta`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `klijent` */

insert  into `klijent`(`sifraKlijenta`,`ime`,`prezime`,`telefon`) values 
(1,'Marko','Markovic','064123456'),
(2,'Jovana','Jovanovic','065987654'),
(3,'Nikola','Nikolic','061111222');

/*Table structure for table `oprema` */

DROP TABLE IF EXISTS `oprema`;

CREATE TABLE `oprema` (
  `sifraOpreme` int(11) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(50) NOT NULL,
  `cena` decimal(10,2) NOT NULL,
  `sifraTipa` int(11) NOT NULL,
  PRIMARY KEY (`sifraOpreme`),
  KEY `sifraTipa` (`sifraTipa`),
  CONSTRAINT `oprema_ibfk_1` FOREIGN KEY (`sifraTipa`) REFERENCES `tipopreme` (`sifraTipa`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `oprema` */

insert  into `oprema`(`sifraOpreme`,`naziv`,`cena`,`sifraTipa`) values 
(6,'Fischer RC3',250.00,1),
(9,'Atomic Redster',300.00,1),
(10,'Burton',280.00,2),
(11,'Salomon',150.00,3),
(12,'Uvex',100.00,4);

/*Table structure for table `rezervacija` */

DROP TABLE IF EXISTS `rezervacija`;

CREATE TABLE `rezervacija` (
  `sifraRezervacije` int(11) NOT NULL AUTO_INCREMENT,
  `sifraKlijenta` int(11) NOT NULL,
  `sifraZaposlenog` int(11) NOT NULL,
  `datum` date NOT NULL,
  `ukupnaCena` decimal(10,2) NOT NULL,
  `opis` text DEFAULT NULL,
  `brojSati` int(11) NOT NULL,
  PRIMARY KEY (`sifraRezervacije`),
  KEY `sifraKlijenta` (`sifraKlijenta`),
  KEY `sifraZaposlenog` (`sifraZaposlenog`),
  CONSTRAINT `rezervacija_ibfk_1` FOREIGN KEY (`sifraKlijenta`) REFERENCES `klijent` (`sifraKlijenta`) ON UPDATE CASCADE,
  CONSTRAINT `rezervacija_ibfk_2` FOREIGN KEY (`sifraZaposlenog`) REFERENCES `zaposleni` (`sifraZaposlenog`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `rezervacija` */

insert  into `rezervacija`(`sifraRezervacije`,`sifraKlijenta`,`sifraZaposlenog`,`datum`,`ukupnaCena`,`opis`,`brojSati`) values 
(13,3,3,'2025-11-11',500.00,'Klijent ce zakasniti 15 minuta',645);

/*Table structure for table `stavkarezervacije` */

DROP TABLE IF EXISTS `stavkarezervacije`;

CREATE TABLE `stavkarezervacije` (
  `sifraStavke` int(11) NOT NULL AUTO_INCREMENT,
  `sifraRezervacije` int(11) NOT NULL,
  `sifraOpreme` int(11) NOT NULL,
  `cena` decimal(10,2) NOT NULL,
  PRIMARY KEY (`sifraStavke`,`sifraRezervacije`,`sifraOpreme`),
  KEY `sifraOpreme` (`sifraOpreme`),
  KEY `stavkarezervacije_ibfk_1` (`sifraRezervacije`),
  CONSTRAINT `stavkarezervacije_ibfk_1` FOREIGN KEY (`sifraRezervacije`) REFERENCES `rezervacija` (`sifraRezervacije`) ON DELETE CASCADE,
  CONSTRAINT `stavkarezervacije_ibfk_2` FOREIGN KEY (`sifraOpreme`) REFERENCES `oprema` (`sifraOpreme`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `stavkarezervacije` */

insert  into `stavkarezervacije`(`sifraStavke`,`sifraRezervacije`,`sifraOpreme`,`cena`) values 
(22,13,12,100.00),
(23,13,11,150.00),
(24,13,6,250.00);

/*Table structure for table `tipopreme` */

DROP TABLE IF EXISTS `tipopreme`;

CREATE TABLE `tipopreme` (
  `sifraTipa` int(11) NOT NULL AUTO_INCREMENT,
  `nazivTipa` varchar(50) NOT NULL,
  PRIMARY KEY (`sifraTipa`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `tipopreme` */

insert  into `tipopreme`(`sifraTipa`,`nazivTipa`) values 
(1,'Skije'),
(2,'Snowboard'),
(3,'Pancerice'),
(4,'Kacige');

/*Table structure for table `zaposleni` */

DROP TABLE IF EXISTS `zaposleni`;

CREATE TABLE `zaposleni` (
  `sifraZaposlenog` int(11) NOT NULL AUTO_INCREMENT,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  PRIMARY KEY (`sifraZaposlenog`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `zaposleni` */

insert  into `zaposleni`(`sifraZaposlenog`,`ime`,`prezime`,`username`,`password`) values 
(1,'Marko','Marković','marko','12345'),
(2,'Ivana','Petrović','ivana','12345'),
(3,'Djordje','Gligorijevic','djordje','12345');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
