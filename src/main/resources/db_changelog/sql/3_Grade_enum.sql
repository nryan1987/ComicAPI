--liquibase formatted sql
--changeset ryan:3_Grade_enum
ALTER TABLE `Comics`
ADD COLUMN `Grade` ENUM(
     'MT 10.0',
     'MT 9.9',
     'NM/M 9.8',
	 'NM+ 9.6',
	 'NM 9.4',
	 'NM- 9.2',
	 'VF/NM 9.0',
	 'VF+ 8.5',
	 'VF 8.0',
	 'VF- 7.5',
	 'FN/VF 7.0',
	 'FN+ 6.5',
	 'FN 6.0',
	 'FN- 5.5',
	 'VG/FN 5.0',
	 'VG+ 4.5',
	 'VG 4.0',
	 'VG- 3.5',
	 'GD/VG 3.0',
	 'GD+ 2.5',
	 'GD 2.0',
	 'GD- 1.8',
	 'F/GD 1.5',
	 'F 1.0',
	 'PR 0.5'
) NOT NULL DEFAULT 'MT 10.0' AFTER `Value`;

UPDATE `Comics`
SET `Grade` = `Condition`;

ALTER TABLE `Comics` DROP FOREIGN KEY `Comics_ibfk_2`;
ALTER TABLE `Comics` DROP COLUMN `Condition`;
DROP TABLE `Condition`;

