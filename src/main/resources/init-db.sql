-- Инициализация БД в локальном контейнере Docker
-- Создание пользователя
create user admin with password 'admin';
-- crud by default
alter default privileges in schema public grant usage on sequences to admin;
alter default privileges in schema public grant select, insert, update, delete on tables to admin;