-- --------------------------------------------------
-- Table structure for table `student`
-- --------------------------------------------------
DROP TABLE IF EXISTS `student`;

CREATE TABLE `student` (
                           `id` INT NOT NULL AUTO_INCREMENT,
                           `firstName` VARCHAR(50) NOT NULL,
                           `lastName` VARCHAR(50) NOT NULL,
                           `email` VARCHAR(100) DEFAULT NULL,
                           `teacherId` INT,
                           PRIMARY KEY (`id`),
                           KEY `teacherId` (`teacherId`),
                           CONSTRAINT `student_ibfk_1` FOREIGN KEY (`teacherId`) REFERENCES `teacher`(`id`)
                               ON DELETE SET NULL
                               ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------
-- Sample data for table `student`
-- --------------------------------------------------
INSERT INTO `student` (`firstName`, `lastName`, `email`, `teacherId`) VALUES
                                                                          ('John', 'Doe', 'john.doe@example.com', 1),
                                                                          ('Jane', 'Smith', 'jane.smith@example.com', 2),
                                                                          ('Alice', 'Johnson', 'alice.johnson@example.com', 1),
                                                                          ('Bob', 'Brown', 'bob.brown@example.com', 3),
                                                                          ('Charlie', 'Davis', 'charlie.davis@example.com', 2);
