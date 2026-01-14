create type continent_enum as enum ('AFRICA', 'EUROPA', 'ASIA', 'AMERICA');

create table team
(
    id        serial
        constraint team_primary_key primary key,
    name      varchar(255),
    continent continent_enum
);


create type position_enum as enum ('GK', 'DEF', 'MIDF', 'STR');

create table player
(
    id       serial
        constraint player_pk primary key,
    name     varchar(255),
    age      int,
    position position_enum,
    team_id  int references team (id)
);

alter table player
    add column if not exists goal_nb int;