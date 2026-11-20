#!/bin/bash
set -e
mysql -u root -p"$MYSQL_ROOT_PASSWORD" <<SQL
CREATE USER IF NOT EXISTS 'ollo_migrations'@'%' IDENTIFIED BY '$FLYWAY_PASSWORD';
GRANT ALL PRIVILEGES ON ollo.* TO 'ollo_migrations'@'%';
FLUSH PRIVILEGES;
SQL