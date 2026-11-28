-- тестові дані; виконувати після schema.sql; усі імена та дані вигадані
use thesis_flow_lab4;

-- очищення таблиць, щоб скрипт можна було запускати повторно
set foreign_key_checks = 0;
truncate table students;
truncate table academic_groups;
truncate table teachers;
set foreign_key_checks = 1;

-- викладачі (останні два поки не курують жодної групи)
insert into teachers (teacher_id, last_name, first_name, middle_name, email, academic_title, degree) values
  (1, 'Коваленко', 'Олег', 'Петрович', 'o.kovalenko@nuos.edu.ua', 'професор', 'д.т.н.'),
  (2, 'Мельник', 'Ірина', 'Василівна', 'i.melnyk@nuos.edu.ua', 'доцент', 'к.т.н.'),
  (3, 'Шевчук', 'Андрій', 'Миколайович', 'a.shevchuk@nuos.edu.ua', 'доцент', 'к.т.н.'),
  (4, 'Бондаренко', 'Наталія', 'Олександрівна', 'n.bondarenko@nuos.edu.ua', 'доцент', 'к.т.н.'),
  (5, 'Ткаченко', 'Сергій', 'Іванович', 's.tkachenko@nuos.edu.ua', 'старший викладач', null),
  (6, 'Лисенко', 'Тетяна', 'Сергіївна', 't.lysenko@nuos.edu.ua', 'асистент', null);

-- академічні групи та їхні куратори
insert into academic_groups (group_id, name, admission_year, specialty_code, department_name, curator_teacher_id) values
  (1, '4141', 2022, '122 Комп''ютерні науки', 'кафедра програмного забезпечення автоматизованих систем', 1),
  (2, '4142', 2022, '121 Інженерія програмного забезпечення', 'кафедра програмного забезпечення автоматизованих систем', 2),
  (3, '3141', 2023, '122 Комп''ютерні науки', 'кафедра програмного забезпечення автоматизованих систем', 3),
  (4, '2141', 2024, '122 Комп''ютерні науки', 'кафедра програмного забезпечення автоматизованих систем', 1);

-- студенти; перший у кожній групі староста, у групі 2141 старосту ще не обрано
insert into students (student_id, group_id, last_name, first_name, middle_name, email, student_card_no, is_headman) values
  (1, 1, 'Федорук', 'Микола', 'Олександрович', 'm.fedoruk@stud.nuos.edu.ua', 'КВ12345601', true),
  (2, 1, 'Онищенко', 'Марія', 'Іванівна', 'm.onyshchenko@stud.nuos.edu.ua', 'КВ12345602', false),
  (3, 1, 'Гнатюк', 'Денис', 'Сергійович', 'd.hnatiuk@stud.nuos.edu.ua', 'КВ12345603', false),
  (4, 1, 'Савченко', 'Юлія', 'Андріївна', 'y.savchenko@stud.nuos.edu.ua', 'КВ12345604', false),
  (5, 1, 'Поліщук', 'Артем', 'Вікторович', 'a.polishchuk@stud.nuos.edu.ua', 'КВ12345605', false),
  (6, 1, 'Кузьменко', 'Анна', 'Олегівна', 'a.kuzmenko@stud.nuos.edu.ua', null, false),
  (7, 2, 'Руденко', 'Владислав', 'Петрович', 'v.rudenko@stud.nuos.edu.ua', 'КВ12345607', true),
  (8, 2, 'Марченко', 'Софія', 'Дмитрівна', 's.marchenko@stud.nuos.edu.ua', 'КВ12345608', false),
  (9, 2, 'Захарченко', 'Ілля', 'Романович', 'i.zakharchenko@stud.nuos.edu.ua', 'КВ12345609', false),
  (10, 2, 'Білик', 'Дарина', 'Сергіївна', 'd.bilyk@stud.nuos.edu.ua', 'КВ12345610', false),
  (11, 2, 'Коваль', 'Максим', 'Ігорович', 'm.koval@stud.nuos.edu.ua', 'КВ12345611', false),
  (12, 3, 'Павленко', 'Олександр', 'Юрійович', 'o.pavlenko@stud.nuos.edu.ua', 'КВ22345612', true),
  (13, 3, 'Гончаренко', 'Вікторія', 'Олександрівна', 'v.honcharenko@stud.nuos.edu.ua', 'КВ22345613', false),
  (14, 3, 'Литвиненко', 'Богдан', 'Миколайович', 'b.lytvynenko@stud.nuos.edu.ua', 'КВ22345614', false),
  (15, 3, 'Кравець', 'Олена', 'Василівна', 'o.kravets@stud.nuos.edu.ua', null, false),
  (16, 4, 'Мороз', 'Тарас', 'Андрійович', 't.moroz@stud.nuos.edu.ua', 'КВ32345616', false),
  (17, 4, 'Ковальчук', 'Ірина', 'Петрівна', 'i.kovalchuk@stud.nuos.edu.ua', 'КВ32345617', false),
  (18, 4, 'Петренко', 'Назар', 'Олегович', 'n.petrenko@stud.nuos.edu.ua', 'КВ32345618', false);
