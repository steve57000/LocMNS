-- Table USER_
-- c'est fait
CREATE TABLE USERS(
    user_id INT AUTO_INCREMENT,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    adress VARCHAR(255) NOT NULL,
    phone VARCHAR(50) NOT NULL,
    uri VARCHAR(255) NOT NULL,
    created_at DATETIME,
    updated_at DATETIME,
    PRIMARY KEY(user_id),
    UNIQUE(email)
);

-- Table NOTIFICATION
-- c'est fait
CREATE TABLE NOTIFICATION(
    notification_id INT AUTO_INCREMENT,
    notification_date DATETIME,
    message TEXT,
    status VARCHAR(255),
    type VARCHAR(255),
    user_id INT NOT NULL,
    PRIMARY KEY(notification_id),
    FOREIGN KEY(user_id) REFERENCES USERS(user_id)
);

-- Table LOCATION
-- c'est fait
CREATE TABLE LOCATION(
    location_id INT AUTO_INCREMENT,
    site VARCHAR(255),
    floors VARCHAR(255),
    department VARCHAR(255),
    PRIMARY KEY(location_id)
);

-- Table EQUIPMENTCATEGORY
-- c'est fait
CREATE TABLE EQUIPMENTCATEGORY(
    category_id INT AUTO_INCREMENT,
    name VARCHAR(255),
    description TEXT,
    uri VARCHAR(255),
    PRIMARY KEY(category_id)
);

-- Table DOCUMENT
-- c'est fait
CREATE TABLE DOCUMENT(
    document_id INT AUTO_INCREMENT,
    title VARCHAR(255),
    document_type VARCHAR(255),
    path VARCHAR(255),
    PRIMARY KEY(document_id)
);

-- Table ROLE
-- c'est fait
CREATE TABLE ROLE(
    role_id INT AUTO_INCREMENT,
    role_name VARCHAR(50),
    role_description TEXT,
    PRIMARY KEY(role_id)
);

-- Table EQUIPMENTMODEL
-- c'est fait
CREATE TABLE EQUIPMENTMODEL(
    equipment_model_id INT AUTO_INCREMENT,
    reference VARCHAR(100),
    uri VARCHAR(255),
    description TEXT,
    PRIMARY KEY(equipment_model_id)
);

-- Table STATUSISSUE
-- c'est fait
CREATE TABLE STATUSISSUE(
    status_issue_id INT AUTO_INCREMENT,
    status VARCHAR(50),
    PRIMARY KEY(status_issue_id)
);

-- Table EQUIPMENTISSUE
-- c'est fait
CREATE TABLE EQUIPMENTISSUE(
    status_issue_id INT AUTO_INCREMENT,
    status VARCHAR(50),
    PRIMARY KEY(status_issue_id)
);

-- Table EQUIPMENT
-- c'est fait
CREATE TABLE EQUIPMENT(
    equipment_id INT AUTO_INCREMENT,
    name VARCHAR(255),
    warranty_expiry DATETIME,
    purchase_date DATETIME,
    equipment_model_id INT NOT NULL,
    location_id INT,
    category_id INT,
    status_issue_id INT NOT NULL,
    PRIMARY KEY(equipment_id),
    FOREIGN KEY(equipment_model_id) REFERENCES EQUIPMENTMODEL(equipment_model_id),
    FOREIGN KEY(location_id) REFERENCES LOCATION(location_id),
    FOREIGN KEY(category_id) REFERENCES EQUIPMENTCATEGORY(category_id),
    FOREIGN KEY(status_issue_id) REFERENCES EQUIPMENTISSUE(status_issue_id)
);

-- Table ISSUE
-- c'est fait
CREATE TABLE ISSUE(
    issue_id INT AUTO_INCREMENT,
    report_date DATETIME,
    resolution_date DATETIME,
    description TEXT,
    status_issue_id INT NOT NULL,
    equipment_id INT NOT NULL,
    reported_by INT NOT NULL,
    PRIMARY KEY(issue_id),
    FOREIGN KEY(status_issue_id) REFERENCES STATUSISSUE(status_issue_id),
    FOREIGN KEY(equipment_id) REFERENCES EQUIPMENT(equipment_id),
    FOREIGN KEY(reported_by) REFERENCES USERS(user_id)
);

-- Table LOAN (utilise loan_id comme clé primaire)
-- c'est fait
CREATE TABLE LOAN(
    loan_id INT AUTO_INCREMENT,
    request_date DATETIME,
    approval_date DATETIME,
    loan_date DATETIME,
    due_date DATETIME,
    return_date DATETIME,
    reason TEXT,
    return_condition VARCHAR(255),
    manager_id INT NOT NULL,
    borrower_id INT NOT NULL,
    equipment_id INT NOT NULL,
    PRIMARY KEY(loan_id),
    FOREIGN KEY(manager_id) REFERENCES USERS(user_id),
    FOREIGN KEY(borrower_id) REFERENCES USERS(user_id),
    FOREIGN KEY(equipment_id) REFERENCES EQUIPMENT(equipment_id)
);

-- Table RESERVATION
-- c'est fait
CREATE TABLE RESERVATION(
    reservation_id INT AUTO_INCREMENT,
    reservation_date DATETIME,
    start_date DATETIME,
    end_date DATETIME,
    status VARCHAR(255),
    user_id INT NOT NULL,
    equipment_id INT NOT NULL,
    PRIMARY KEY(reservation_id),
    FOREIGN KEY(user_id) REFERENCES USERS(user_id),
    FOREIGN KEY(equipment_id) REFERENCES EQUIPMENT(equipment_id)
);

-- Table EquipmentHistory
-- c'est fait
CREATE TABLE EquipmentHistory(
    history_id INT AUTO_INCREMENT,
    modification_date DATETIME,
    description TEXT,
    equipment_id INT NOT NULL,
    PRIMARY KEY(history_id),
    FOREIGN KEY(equipment_id) REFERENCES EQUIPMENT(equipment_id)
);

-- Table EquipmentDocument (association many-to-many entre EQUIPMENTMODEL et DOCUMENT)
-- c'est fait
CREATE TABLE EquipmentDocument(
    document_id INT,
    equipment_model_id INT,
    PRIMARY KEY(document_id, equipment_model_id),
    FOREIGN KEY(document_id) REFERENCES DOCUMENT(document_id),
    FOREIGN KEY(equipment_model_id) REFERENCES EQUIPMENTMODEL(equipment_model_id)
);

-- Table UserRole (association many-to-many entre USER_ et ROLE)
CREATE TABLE UserRole(
    user_id INT,
    role_id INT,
    PRIMARY KEY(user_id, role_id),
    FOREIGN KEY(user_id) REFERENCES USERS(user_id),
    FOREIGN KEY(role_id) REFERENCES ROLE(role_id)
);
