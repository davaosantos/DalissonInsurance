create table customers (
    id uuid primary key,
    name varchar(120) not null,
    document varchar(20) not null unique,
    email varchar(180) not null unique,
    created_at timestamp with time zone not null
);

create table vehicles (
    id uuid primary key,
    customer_id uuid not null,
    plate varchar(10) not null unique,
    brand varchar(80) not null,
    model varchar(100) not null,
    manufacture_year integer not null,
    model_year integer not null,
    value numeric(15,2) not null,
    created_at timestamp with time zone not null,
    constraint fk_vehicle_customer
        foreign key (customer_id) references customers(id)
);

create table quotes (
    id uuid primary key,
    customer_id uuid not null,
    vehicle_id uuid not null,
    coverage_type varchar(40) not null,
    premium numeric(15,2) not null,
    status varchar(30) not null,
    created_at timestamp with time zone not null,
    expires_at timestamp with time zone not null,
    constraint fk_quote_customer
        foreign key (customer_id) references customers(id),
    constraint fk_quote_vehicle
        foreign key (vehicle_id) references vehicles(id)
);

create index idx_vehicle_customer on vehicles(customer_id);
create index idx_quote_customer on quotes(customer_id);
