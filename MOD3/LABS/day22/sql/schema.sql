
-- schema script
CREATE TABLE `rsvp` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `full_name` VARCHAR(255) NOT NULL,
  `email` VARCHAR(100) NOT NULL,
  `phone` VARCHAR(60) NULL,
  `confirmation_date` DATE NULL,
  `comment` MEDIUMTEXT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `email_UNIQUE` (`email` ASC) VISIBLE,
  UNIQUE INDEX `id_UNIQUE` (`id` ASC) VISIBLE
  );


  -- alteration script
  ALTER TABLE `rsvp` 
CHANGE COLUMN `phone` `phone2` VARCHAR(60) NULL DEFAULT NULL ;

-- insert data
INSERT INTO `rsvp`.`rsvp` (`full_name`, `email`, `phone`, `confirmation_date`, `comment`) VALUES ('Kenneth', 'a@a.com', '3245435435', '2006-03-22 16:04:28', 'sdfdf');
INSERT INTO `rsvp`.`rsvp` (`full_name`, `email`, `phone`, `confirmation_date`, `comment`) VALUES ('Kelvin', 'b@b.com', '324432342', '2006-03-22 16:04:28', 'sfdfdsfs');
