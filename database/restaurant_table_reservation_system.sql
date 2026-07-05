-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 05, 2025 at 12:23 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `restaurant_table_reservation_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `customers_table`
--

CREATE TABLE `customers_table` (
  `customer_id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL COMMENT 'Customer''s name.',
  `phone` varchar(15) NOT NULL COMMENT 'Contact phone number.',
  `email` varchar(255) NOT NULL COMMENT 'Customer''s email address.'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `customers_table`
--

INSERT INTO `customers_table` (`customer_id`, `name`, `phone`, `email`) VALUES
(1, 'John Doe', '1234567890', 'johndoe@example.com'),
(2, 'Jane Smith', '0987654321', 'janesmith@example.com'),
(3, 'Alice Johnson', '1112223333', 'alice.johnson@example.com'),
(4, 'jon', '0549933333', 'ggi@gmai.com'),
(7, 'ahmed', '0557084912', 'ahmed@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `reservations_table`
--

CREATE TABLE `reservations_table` (
  `reservation_id` int(11) NOT NULL,
  `table_id` int(11) NOT NULL COMMENT 'Reserved table ID.',
  `customer_id` int(11) NOT NULL COMMENT 'Customer ID.',
  `reservation_time` datetime NOT NULL COMMENT 'Reservation start time.',
  `duration` int(11) NOT NULL COMMENT 'Duration of reservation (in minutes).'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `reservations_table`
--

INSERT INTO `reservations_table` (`reservation_id`, `table_id`, `customer_id`, `reservation_time`, `duration`) VALUES
(1, 101, 202, '2023-10-01 18:30:00', 120),
(2, 102, 203, '2023-10-01 19:00:00', 90),
(3, 103, 204, '2023-10-01 20:15:00', 60),
(4, 12, 34, '2023-10-01 00:00:00', 59),
(5, 23, 1, '2023-10-01 18:30:00', 60),
(7, 56, 20, '2023-10-03 23:15:00', 90);

-- --------------------------------------------------------

--
-- Table structure for table `tables_table`
--

CREATE TABLE `tables_table` (
  `table_id` int(11) NOT NULL,
  `table_number` varchar(10) DEFAULT NULL,
  `capacity` int(11) DEFAULT NULL,
  `location` varchar(50) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tables_table`
--

INSERT INTO `tables_table` (`table_id`, `table_number`, `capacity`, `location`, `status`) VALUES
(3, 'T3', 6, 'Corner', 'reserved'),
(4, 'T4', 4, 'Near entrance', 'available'),
(5, 'T5', 8, 'Balcony', 'reserved'),
(7, 'T1', 3, 'bar', 'Available'),
(8, '11', 34, 'bar', 'Available'),
(9, 'T2', 2, 'bar', 'Available'),
(11, '9', 12, 'corner', 'Available');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `customers_table`
--
ALTER TABLE `customers_table`
  ADD PRIMARY KEY (`customer_id`);

--
-- Indexes for table `reservations_table`
--
ALTER TABLE `reservations_table`
  ADD PRIMARY KEY (`reservation_id`),
  ADD KEY `FK1` (`table_id`),
  ADD KEY `FK2` (`customer_id`);

--
-- Indexes for table `tables_table`
--
ALTER TABLE `tables_table`
  ADD PRIMARY KEY (`table_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `customers_table`
--
ALTER TABLE `customers_table`
  MODIFY `customer_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `reservations_table`
--
ALTER TABLE `reservations_table`
  MODIFY `reservation_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `tables_table`
--
ALTER TABLE `tables_table`
  MODIFY `table_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
