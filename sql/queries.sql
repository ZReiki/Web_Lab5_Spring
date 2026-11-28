-- запити, які виконуються зі сторінки «Запити»; у застосунку вони записані мовою JPQL у репозиторіях
use thesis_flow_lab4;

-- 1. студенти вибраної групи (група з id = 1)
select s.student_id, s.last_name, s.first_name, s.middle_name, s.email, s.student_card_no, s.is_headman, g.name as group_name
from students s
join academic_groups g on g.group_id = s.group_id
where s.group_id = 1
order by s.last_name, s.first_name;

-- 2. групи, які курує вибраний викладач (викладач з id = 1)
select g.group_id, g.name, g.admission_year, g.specialty_code, g.department_name
from academic_groups g
where g.curator_teacher_id = 1
order by g.name;

-- 3. статистика по групах: куратор, кількість студентів і староста
select g.name, g.admission_year,
       concat(t.last_name, ' ', t.first_name) as curator,
       count(s.student_id) as students_count,
       max(case when s.is_headman then concat(s.last_name, ' ', s.first_name) end) as headman
from academic_groups g
join teachers t on t.teacher_id = g.curator_teacher_id
left join students s on s.group_id = g.group_id
group by g.group_id, g.name, g.admission_year, t.last_name, t.first_name
order by g.name;

-- 4. пошук студентів за частиною прізвища (наприклад, 'ко')
select s.student_id, s.last_name, s.first_name, s.middle_name, s.email, s.student_card_no, s.is_headman, g.name as group_name
from students s
join academic_groups g on g.group_id = s.group_id
where s.last_name like concat('%', 'ко', '%')
order by s.last_name;

-- 5. викладачі, які не курують жодної групи
select t.teacher_id, t.last_name, t.first_name, t.middle_name, t.email, t.academic_title, t.degree
from teachers t
left join academic_groups g on g.curator_teacher_id = t.teacher_id
where g.group_id is null
order by t.last_name;

-- 6. групи вибраного року вступу з кількістю студентів (рік 2022)
select g.name, g.admission_year,
       concat(t.last_name, ' ', t.first_name) as curator,
       count(s.student_id) as students_count,
       max(case when s.is_headman then concat(s.last_name, ' ', s.first_name) end) as headman
from academic_groups g
join teachers t on t.teacher_id = g.curator_teacher_id
left join students s on s.group_id = g.group_id
where g.admission_year = 2022
group by g.group_id, g.name, g.admission_year, t.last_name, t.first_name
order by g.name;
