/*David Lee 2430026099*/
/*a.*/
SELECT gpa FROM student WHERE sname = 'Goliath';
/*b.*/
SELECT DISTINCT program.division
FROM course, program
WHERE course.pname = program.pname
AND course.cname = 'Computer Organization';
/*c.*/
SELECT DISTINCT course.cname
FROM student, enroll, course
WHERE student.sID = enroll.sID
AND enroll.cID = course.cID
AND student.gpa = 4.0;
/*d.*/
SELECT DISTINCT student.sname
FROM student, enroll, course
WHERE student.sID = enroll.sID
AND enroll.cID = course.cID
AND student.gender = 'female'
AND course.cname = 'Database';
/*e.*/
SELECT DISTINCT student.sname
FROM student, enroll, course
WHERE student.sID = enroll.sID
AND enroll.cID = course.cID
AND student.gender = 'male'
AND (course.cname = 'Database' OR course.cname = 'Algorithm');
/*f.*/
SELECT DISTINCT student.sname
FROM student, enroll, course
WHERE student.sID = enroll.sID
AND enroll.cID = course.cID
AND course.credit = 1;
/*g.*/
SELECT DISTINCT student.sname
FROM student, enroll, course
WHERE student.sID = enroll.sID
AND enroll.cID = course.cID
AND enroll.grade = 'F'
AND course.credit = 3;
/*h.*/
SELECT student.sname
FROM student
WHERE student.sID IN (
    SELECT enroll.sID
    FROM enroll, course, program
    WHERE enroll.cID = course.cID
    AND course.pname = program.pname
    GROUP BY enroll.sID
    HAVING COUNT(DISTINCT program.division) > 1
);