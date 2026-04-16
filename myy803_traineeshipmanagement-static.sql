DROP DATABASE IF EXISTS myy803_traineeshipmanagement;
CREATE DATABASE IF NOT EXISTS myy803_traineeshipmanagement;
USE myy803_traineeshipmanagement;


CREATE TABLE users (
    username VARCHAR(255) UNIQUE NOT NULL PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    role ENUM('STUDENT', 'COMPANY', 'PROFESSOR', 'COMMITTEE')
) ENGINE=InnoDB;


CREATE TABLE students (
    username VARCHAR(255) NOT NULL PRIMARY KEY,
    full_name VARCHAR(255),
    am INTEGER UNIQUE, 
    avg_grade DECIMAL(4,2) CHECK (avg_grade BETWEEN 0 AND 10), 
    location VARCHAR(255),
    looking_for_training BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (username) REFERENCES users(username)
) ENGINE=InnoDB;


CREATE TABLE companies (
    username VARCHAR(255) NOT NULL PRIMARY KEY,
    company_name VARCHAR(255), 
    location VARCHAR(255),
    FOREIGN KEY (username) REFERENCES users(username)
) ENGINE=InnoDB;


CREATE TABLE professors (
    username VARCHAR(255) NOT NULL PRIMARY KEY,
    full_name VARCHAR(255),
    FOREIGN KEY (username) REFERENCES users(username)
) ENGINE=InnoDB;


CREATE TABLE committee (
    username VARCHAR(255) NOT NULL PRIMARY KEY,
    full_name VARCHAR(255),
    FOREIGN KEY (username) REFERENCES users(username)
) ENGINE=InnoDB;


CREATE TABLE positions (
    position_id INTEGER NOT NULL AUTO_INCREMENT PRIMARY KEY,
    company_username VARCHAR(255) NOT NULL,
    trainee_username VARCHAR(255) DEFAULT NULL,
    supervisor_username VARCHAR(255) DEFAULT NULL,
    title VARCHAR(255),
    description VARCHAR(500),
    start_date DATE NOT NULL,    
    end_date DATE NOT NULL,
    location VARCHAR(255) NOT NULL,
    FOREIGN KEY (company_username) REFERENCES companies(username) ON DELETE CASCADE,
    FOREIGN KEY (trainee_username) REFERENCES students(username) ON DELETE CASCADE,
    FOREIGN KEY (supervisor_username) REFERENCES professors(username) ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE skills (
    skill_id INTEGER NOT NULL PRIMARY KEY AUTO_INCREMENT,
    skill_name VARCHAR(255) UNIQUE
) ENGINE=InnoDB;


CREATE TABLE interests (
    interest_id INTEGER NOT NULL PRIMARY KEY AUTO_INCREMENT,
    interest_name VARCHAR(255) UNIQUE
) ENGINE=InnoDB;


CREATE TABLE student_skills (
    username VARCHAR(255) NOT NULL,
    skill_id INTEGER NOT NULL,
    PRIMARY KEY (username, skill_id),
    FOREIGN KEY (username) REFERENCES students(username) ON DELETE CASCADE,
    FOREIGN KEY (skill_id) REFERENCES skills(skill_id) ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE student_interests (
    username VARCHAR(255) NOT NULL,
    interest_id INTEGER NOT NULL,
    PRIMARY KEY (username, interest_id),
    FOREIGN KEY (username) REFERENCES students(username) ON DELETE CASCADE,
    FOREIGN KEY (interest_id) REFERENCES interests(interest_id) ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE professor_interests (
    username VARCHAR(255) NOT NULL,
    interest_id INTEGER NOT NULL,
    PRIMARY KEY (username, interest_id),
    FOREIGN KEY (username) REFERENCES professors(username) ON DELETE CASCADE,
    FOREIGN KEY (interest_id) REFERENCES interests(interest_id) ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE position_skills (
    position_id INTEGER NOT NULL,
    skill_id INTEGER NOT NULL,
    PRIMARY KEY (position_id, skill_id),
    FOREIGN KEY (position_id) REFERENCES positions(position_id) ON DELETE CASCADE,
    FOREIGN KEY (skill_id) REFERENCES skills(skill_id) ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE position_interests (
    position_id INTEGER NOT NULL,
    interest_id INTEGER NOT NULL,
    PRIMARY KEY (position_id, interest_id),
    FOREIGN KEY (position_id) REFERENCES positions(position_id) ON DELETE CASCADE,
    FOREIGN KEY (interest_id) REFERENCES interests(interest_id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE logbooks (
    logbook_id INTEGER NOT NULL AUTO_INCREMENT PRIMARY KEY,
    position_id INTEGER NOT NULL,
    FOREIGN KEY (position_id) REFERENCES positions(position_id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE logbook_entries (
    entry_id INTEGER NOT NULL AUTO_INCREMENT PRIMARY KEY,
    logbook_id INTEGER NOT NULL,
    entry_date DATE NOT NULL,
    description TEXT NOT NULL,
    FOREIGN KEY (logbook_id) REFERENCES logbooks(logbook_id) ON DELETE CASCADE,
    UNIQUE KEY (logbook_id, entry_date)
) ENGINE=InnoDB;

CREATE TABLE position_evaluations (
    position_id INTEGER NOT NULL PRIMARY KEY,
    
    -- Company's evaluation of the student 
    company_student_motivation INTEGER CHECK (company_student_motivation BETWEEN 1 AND 5),
    company_student_effectiveness INTEGER CHECK (company_student_effectiveness BETWEEN 1 AND 5),
    company_student_efficiency INTEGER CHECK (company_student_efficiency BETWEEN 1 AND 5),

    -- Professor's evaluation of the student 
    professor_student_motivation INTEGER CHECK (professor_student_motivation BETWEEN 1 AND 5),
    professor_student_effectiveness INTEGER CHECK (professor_student_effectiveness BETWEEN 1 AND 5),
    professor_student_efficiency INTEGER CHECK (professor_student_efficiency BETWEEN 1 AND 5),
    
    -- Professor's evaluation of the company
    professor_company_facilities INTEGER CHECK (professor_company_facilities BETWEEN 1 AND 5),
    professor_company_guidance INTEGER CHECK (professor_company_guidance BETWEEN 1 AND 5),

    passed BOOLEAN DEFAULT NULL,
    
    FOREIGN KEY (position_id) REFERENCES positions(position_id) ON DELETE CASCADE
) ENGINE=InnoDB;

---------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------


INSERT INTO skills (skill_name) VALUES 
-- Programming Languages
('Java'), 
('Python'), 
('C++'), 
('C#'), 
('JavaScript'), 
('TypeScript'), 
('Swift'), 
('Kotlin'), 
('Go'), 
('Rust'), 

-- Backend Frameworks & Technologies
('Spring Boot'), 
('Django'), 
('Flask'), 
('.NET Core'), 
('Node.js'), 
('Express.js'), 

-- Frontend Frameworks & Technologies
('React.js'), 
('Angular'), 
('Vue.js'), 
('Svelte'), 

-- Mobile Development
('Android Development'), 
('iOS Development'), 

-- Databases & Data Management
('MySQL'), 
('PostgreSQL'), 
('MongoDB'), 
('Firebase'), 
('Redis'), 

-- DevOps & Cloud Technologies
('Docker'), 
('Kubernetes'), 
('AWS'), 
('Google Cloud Platform'), 
('Azure'), 
('CI/CD'),

-- Cybersecurity & Networking
('Ethical Hacking'), 
('Penetration Testing'), 
('Network Security'), 
('Cryptography'), 

-- Software Engineering
('Agile Methodologies'), 
('Scrum'), 
('Test-Driven Development'), 

-- Hardware & Embedded Systems
('Arduino'), 
('Raspberry Pi'), 
('FPGA Development'), 
('Microcontroller Programming'), 

-- AI, Machine Learning & Data Science
('Machine Learning'), 
('Deep Learning'), 
('NLP'), 
('Computer Vision'), 
('Data Analytics'), 

-- Game Development
('Unity'), 
('Unreal Engine'), 

-- Other Skills
('UI/UX Design'), 
('Technical Writing'), 
('Public Speaking');



INSERT INTO interests (interest_name) VALUES 
('Web Development'), 
('Mobile App Development'), 
('Backend Development'), 
('Game Development'), 
('Artificial Intelligence'), 
('Machine Learning'), 
('Data Science'), 
('Cybersecurity'), 
('Cloud Computing'), 
('Embedded Systems'), 
('Networking'), 
('Blockchain Technology'), 
('Internet of Things (IoT)'), 
('DevOps'), 
('Software Engineering'), 
('UI/UX Design'), 
('Open Source Contributions'), 
('Startup & Entrepreneurship'), 
('Digital Marketing'), 
('Technical Writing'), 
('Public Speaking'), 
('Finance & Banking Technology'), 
('Healthcare Technology'), 
('Robotics'), 
('Environmental Sustainability'), 
('Augmented & Virtual Reality'), 
('Space Technology & Aerospace');

