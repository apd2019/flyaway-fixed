-- FlyAway Local Database Setup
-- Run this script in your local MySQL server

CREATE DATABASE IF NOT EXISTS `flyaway` DEFAULT CHARACTER SET utf8 COLLATE utf8_unicode_ci;
USE `flyaway`;

-- Table structure for table `flight`
DROP TABLE IF EXISTS `flight`;
CREATE TABLE `flight` (
  `flight_id` varchar(64) COLLATE utf8_unicode_ci NOT NULL,
  `name` varchar(45) COLLATE utf8_unicode_ci DEFAULT NULL,
  `source` varchar(128) COLLATE utf8_unicode_ci DEFAULT NULL,
  `destination` varchar(128) COLLATE utf8_unicode_ci DEFAULT NULL,
  `days` varchar(128) COLLATE utf8_unicode_ci DEFAULT NULL,
  `ticket_price` varchar(45) COLLATE utf8_unicode_ci DEFAULT NULL,
  `creation_time` timestamp(6) NULL DEFAULT CURRENT_TIMESTAMP(6),
  PRIMARY KEY (`flight_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- Sample flight data
INSERT INTO `flight` VALUES 
('1','AIR India','India','USA','MONDAY, TUESDAY, THURSDAY, SATURDAY','43000','2022-05-14 04:49:17.124870'),
('2','USA Travel','USA','India','MONDAY, TUESDAY, THURSDAY, SATURDAY, FRIDAY ','32780','2022-05-14 04:54:02.736294'),
('3','IndiaEuropa','India','UK','MONDAY, TUESDAY, THURSDAY, SATURDAY, FRIDAY, WEDNESDAY ','54600','2022-05-14 04:55:12.009821'),
('4','UKAir','UK','India','MONDAY, TUESDAY, THURSDAY, SATURDAY, FRIDAY, WEDNESDAY ','43278','2022-05-14 04:55:42.344468'),
('5','US-UK Space','UK','USA','MONDAY, TUESDAY, THURSDAY, SATURDAY, FRIDAY, WEDNESDAY ','34325','2022-05-14 04:56:38.871060'),
('6','AmericanAirX','USA','UK','MONDAY, TUESDAY, THURSDAY, SATURDAY, FRIDAY, WEDNESDAY ','67000','2022-05-14 04:57:28.359174');

-- Create bookings table for future use
CREATE TABLE IF NOT EXISTS `booking` (
  `booking_id` varchar(64) COLLATE utf8_unicode_ci NOT NULL,
  `flight_id` varchar(64) COLLATE utf8_unicode_ci DEFAULT NULL,
  `passenger_name` varchar(128) COLLATE utf8_unicode_ci DEFAULT NULL,
  `passenger_email` varchar(128) COLLATE utf8_unicode_ci DEFAULT NULL,
  `passenger_phone` varchar(20) COLLATE utf8_unicode_ci DEFAULT NULL,
  `ticket_price` decimal(10,2) DEFAULT NULL,
  `booking_date` timestamp(6) NULL DEFAULT CURRENT_TIMESTAMP(6),
  PRIMARY KEY (`booking_id`),
  KEY `fk_booking_flight` (`flight_id`),
  CONSTRAINT `fk_booking_flight` FOREIGN KEY (`flight_id`) REFERENCES `flight` (`flight_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci; 