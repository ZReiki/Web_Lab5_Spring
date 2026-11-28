-- увага: рядок drop database лише для розробки
drop database if exists thesis_flow_lab4;

-- створення бази даних із підтримкою кирилиці (utf8mb4)
create database if not exists thesis_flow_lab4
  character set utf8mb4
  collate utf8mb4_unicode_ci;

-- перемикаємося на створену базу даних
use thesis_flow_lab4;

-- 1. таблиця викладачів (кураторів груп)
create table teachers (
  teacher_id bigint auto_increment primary key, -- унікальний номер викладача
  last_name varchar(100) not null, -- прізвище
  first_name varchar(100) not null, -- ім'я
  middle_name varchar(100) null, -- по батькові (необов'язкове поле)
  email varchar(150) not null unique, -- службова пошта, має бути унікальною
  academic_title varchar(100) null, -- вчене звання або посада (наприклад, доцент)
  degree varchar(100) null -- науковий ступінь (наприклад, к.т.н.)
);

-- 2. таблиця академічних груп
-- назва academic_groups замість groups, бо слово groups є зарезервованим у mysql 8
create table academic_groups (
  group_id bigint auto_increment primary key, -- унікальний номер групи
  name varchar(32) not null unique, -- шифр групи (наприклад, 4141)
  admission_year int not null, -- рік вступу
  specialty_code varchar(100) null, -- код або назва спеціальності
  department_name varchar(150) null, -- назва випускової кафедри
  curator_teacher_id bigint not null, -- викладач, який є куратором цієї групи
  -- restrict забороняє видаляти викладача, поки за ним закріплена хоча б одна група
  constraint fk_groups_curator foreign key (curator_teacher_id) references teachers(teacher_id) on delete restrict,
  constraint chk_groups_year check (admission_year between 2000 and 2100) -- рік вступу в розумних межах
);

-- 3. таблиця студентів
create table students (
  student_id bigint auto_increment primary key, -- унікальний номер студента
  group_id bigint not null, -- група, у якій навчається студент
  last_name varchar(100) not null, -- прізвище
  first_name varchar(100) not null, -- ім'я
  middle_name varchar(100) null, -- по батькові (необов'язкове поле)
  email varchar(150) not null unique, -- студентська пошта, має бути унікальною
  student_card_no varchar(32) null unique, -- номер студентського квитка (унікальний, якщо вказано)
  is_headman boolean not null default false, -- прапорець старости групи (true = староста)
  -- restrict забороняє видаляти групу, поки в ній є студенти
  constraint fk_students_group foreign key (group_id) references academic_groups(group_id) on delete restrict,
  index idx_students_group_id (group_id) -- індекс для швидкого пошуку всіх студентів певної групи
);
