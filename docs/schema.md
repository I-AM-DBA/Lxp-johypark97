# Database Schema

- DBMS: MySQL / MariaDB

## Database and User

```sql
CREATE DATABASE lxp;

CREATE USER 'lxp'@'%' IDENTIFIED BY 'lxp';

GRANT ALL PRIVILEGES ON lxp.* TO 'lxp'@'%';
```

## Courses

```sql
CREATE TABLE courses (
    course_id       bigint          PRIMARY KEY AUTO_INCREMENT,
    course_title    varchar(255)    NOT NULL,
    description     text            NULL,
    created_at      timestamp       NOT NULL DEFAULT current_timestamp,
    updated_at      timestamp       NULL,
    deleted_at      timestamp       NULL,
    is_public       boolean         NOT NULL DEFAULT false,
    is_deleted      boolean         NOT NULL DEFAULT false
);
```

## Sections

```sql
CREATE TABLE sections (
    section_id      bigint          PRIMARY KEY AUTO_INCREMENT,
    course_id       bigint          NOT NULL,
    section_title   varchar(255)    NOT NULL,
    created_at      timestamp       NOT NULL DEFAULT current_timestamp,
    updated_at      timestamp       NULL,
    deleted_at      timestamp       NULL,
    is_public       boolean         NOT NULL DEFAULT false,
    is_deleted      boolean         NOT NULL DEFAULT false,
    FOREIGN KEY (course_id) REFERENCES courses (course_id)
);
```

## Contents

```sql
CREATE TABLE contents (
    content_id      bigint          PRIMARY KEY AUTO_INCREMENT,
    section_id      bigint          NOT NULL,
    course_id       bigint          NOT NULL,
    content_title   varchar(255)    NOT NULL,
    content_url     varchar(255)    NOT NULL,
    time            int             NULL,
    created_at      timestamp       NOT NULL DEFAULT current_timestamp,
    updated_at      timestamp       NULL,
    deleted_at      timestamp       NULL,
    is_public       boolean         NOT NULL DEFAULT false,
    is_deleted      boolean         NOT NULL DEFAULT false,
    is_free         boolean         NOT NULL DEFAULT false,
    FOREIGN KEY (section_id) REFERENCES sections (section_id),
    FOREIGN KEY (course_id) REFERENCES sections (course_id)
);
```
