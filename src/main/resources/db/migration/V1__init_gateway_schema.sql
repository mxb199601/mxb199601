create table device (
    id bigserial primary key,
    name varchar(128) not null,
    protocol_type varchar(32) not null,
    status varchar(32) not null,
    connection_config jsonb not null,
    enabled boolean not null default true,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create table point (
    id bigserial primary key,
    device_id bigint not null references device(id) on delete cascade,
    point_code varchar(128) not null,
    point_name varchar(128) not null,
    address varchar(256) not null,
    data_type varchar(64) not null,
    unit varchar(32),
    scan_rate integer not null,
    enabled boolean not null default true,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create table collect_task (
    id bigserial primary key,
    device_id bigint not null unique references device(id) on delete cascade,
    task_status varchar(32) not null,
    last_collect_time timestamp,
    last_success_time timestamp,
    error_message varchar(512),
    retry_count integer not null default 0,
    updated_at timestamp not null default current_timestamp
);

create table point_value (
    id bigserial primary key,
    device_id bigint not null references device(id) on delete cascade,
    point_id bigint not null references point(id) on delete cascade,
    value_text varchar(512),
    value_num numeric(20,6),
    value_bool boolean,
    quality varchar(32) not null,
    collect_time timestamp not null,
    source_protocol varchar(32) not null,
    source_path varchar(512) not null
);

create table collect_log (
    id bigserial primary key,
    device_id bigint,
    level varchar(16) not null,
    category varchar(64) not null,
    message varchar(1024) not null,
    created_at timestamp not null default current_timestamp
);

create index idx_point_device_id on point(device_id);
create index idx_point_value_device_collect_time on point_value(device_id, collect_time desc);
create index idx_point_value_point_collect_time on point_value(point_id, collect_time desc);
create index idx_collect_log_device_created_at on collect_log(device_id, created_at desc);
