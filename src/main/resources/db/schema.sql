create table if not exists cars (
    id bigserial primary key,
    brand varchar(80) not null,
    model varchar(80) not null,
    year integer not null,
    price numeric(12, 2) not null
);
