FROM mysql:8.0

ENV MYSQL_ROOT_PASSWORD=${MYSQL_ROOT_PASSWORD_DEFAULT}
ENV MYSQL_DATABASE=${MYSQL_DATABASE_DEFAULT}
ENV MYSQL_USER=${MYSQL_USER_DEFAULT}
ENV MYSQL_PASSWORD=${MYSQL_PASSWORD_DEFAULT}

COPY init.sql /docker-entrypoint-initdb.d/
COPY src/main/resources/activities_db_activity.csv /docker-entrypoint-initdb.d/activities_db_activity.csv