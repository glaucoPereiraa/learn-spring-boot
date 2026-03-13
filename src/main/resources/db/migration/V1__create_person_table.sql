CREATE TABLE `person_seq` (`next_val` bigint DEFAULT NULL);

INSERT INTO person_seq VALUES (1);

CREATE TABLE `person` (
  `id` bigint NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `birth_day` datetime(6) DEFAULT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
);