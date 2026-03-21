INSERT INTO instructors
VALUES (default, 'Tong Bopha', 'bopha12@gmail.com'),
       (default, 'Chann Kanhchana', 'kchana@gmail.com'),
       (default, 'Nob Vanna', 'vanna@gamil.com'),
       (default, 'Sok Meas', 'meas.sok@gmail.com'),
       (default, 'Keo Saravuth', 'saravuth.keo@gmail.com'),
       (default, 'Chea Sreyneath', 'neath.chea@gmail.com'),
       (default, 'Lanh Raksmey', 'raksmey.lanh@gmail.com'),
       (default, 'Thorn Sopheap', 'sopheap.thorn@gmail.com'),
       (default, 'Morm Sovann', 'sovann.morm@gmail.com'),
       (default, 'Heng Chanrithea', 'rithea.heng@gmail.com'),
       (default, 'Pech Piseth', 'piseth.pech@gmail.com'),
       (default, 'Noun Serey', 'serey.noun@gmail.com'),
       (default, 'Khim Channary', 'channary.khim@gmail.com');


INSERT INTO students
VALUES (default, 'Serey Bunnath', 'nath@gmail.com', '016953425'),
       (default, 'Chhorn Sreyka', 'sreyka.chhorn@gmail.com', '012884433'),
       (default, 'Long Sophea', 'sophea.long@gmail.com', '010556677'),
       (default, 'Vann Sakada', 'sakada.vann@gmail.com', '099223344'),
       (default, 'Meas Rotha', 'rotha.meas@gmail.com', '015778899'),
       (default, 'Kheng Somaly', 'somaly.kheng@gmail.com', '088445566'),
       (default, 'Phan Sotheara', 'sotheara.phan@gmail.com', '011990011'),
       (default, 'Yim Chantha', 'chantha.yim@gmail.com', '017334455'),
       (default, 'Ouk Boramy', 'boramy.ouk@gmail.com', '093667788'),
       (default, 'Seng Sovannary', 'sovannary.seng@gmail.com', '012112233'),
       (default, 'Lim Channara', 'channara.lim@gmail.com', '010445566'),
       (default, 'Ros Samnang', 'samnang.ros@gmail.com', '095778899'),
       (default, 'Nguon Thida', 'thida.nguon@gmail.com', '016889900'),
       (default, 'Chea Vandeth', 'vandeth.chea@gmail.com', '011223344'),
       (default, 'Sok Panha', 'panha.sok@gmail.com', '092556677'),
       (default, 'Bun Sreyleak', 'sreyleak.bun@gmail.com', '015112233');

INSERT INTO courses
VALUES (default, 'Java', 'Java is a powerful language.', 1),
       (default, 'Advanced Java', 'Mastering multithreading and streams.', 2),
       (default, 'Microservices', 'Designing distributed systems with Spring Cloud.', 3),
       (default, 'Responsive UI', 'Building layouts that work on all devices.', 4),
       (default, 'PostgreSQL Pro', 'Advanced indexing and query optimization.', 5),
       (default, 'Next.js App Router', 'Dynamic rendering and server components.', 6),
       (default, 'System Design', 'Scaling applications for millions of users.', 7),
       (default, 'Figma Prototyping', 'Creating high-fidelity interactive designs.', 8),
       (default, 'Clean Code', 'Best practices for readable and maintainable code.', 9),
       (default, 'Docker & K8s', 'Containerization for modern developers.', 10),
       (default, 'State Management', 'Handling complex data flow in React.', 11),
       (default, 'Cyber Security', 'Protecting web applications from common attacks.', 12),
       (default, 'Python for AI', 'Introduction to machine learning basics.', 13),
       (default, 'Mobile UX', 'User research and testing for mobile apps.', 2),
       (default, 'DevOps Basics', 'CI/CD pipelines and automated testing.', 4),
       (default, 'Portfolio Building', 'Showcasing your work to get hired.', 8);

INSERT INTO student_courses
VALUES (1, 3),
       (2, 5),
       (3, 10),
       (4, 9),
       (5, 12),
       (6, 13),
       (7, 4),
       (8, 6),
       (9, 1),
       (10, 2),
       (11, 7),
       (12, 14),
       (13, 8),
       (14, 1),
       (15, 9),
       (16, 12);


INSERT INTO student_courses
VALUES (1, 5),
       (4, 6),
       (8, 2);

SELECT *
FROM student_courses sc
         INNER JOIN courses c ON sc.course_id = c.course_id
WHERE student_id = 1;
