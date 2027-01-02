CREATE TABLE institution (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    code VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE app_user (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institution(id),
    username VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    display_name VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    UNIQUE (institution_id, username)
);

CREATE TABLE role (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE user_role (
    user_id BIGINT NOT NULL REFERENCES app_user(id),
    role_id BIGINT NOT NULL REFERENCES role(id),
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE course (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institution(id),
    name VARCHAR(100) NOT NULL,
    code VARCHAR(20) NOT NULL,
    UNIQUE (institution_id, code)
);

CREATE TABLE seat_matrix (
    id BIGSERIAL PRIMARY KEY,
    course_id BIGINT NOT NULL REFERENCES course(id),
    academic_year INT NOT NULL,
    route VARCHAR(10) NOT NULL CHECK (route IN ('FY','DSY')),
    category VARCHAR(20) NOT NULL,
    seats INT NOT NULL CHECK (seats >= 0),
    UNIQUE (course_id, academic_year, route, category)
);

CREATE TABLE applicant (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institution(id),
    full_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender VARCHAR(10) NOT NULL,
    mobile VARCHAR(15) NOT NULL
);

CREATE TABLE application (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institution(id),
    applicant_id BIGINT NOT NULL REFERENCES applicant(id),
    academic_year INT NOT NULL,
    application_no VARCHAR(20) NOT NULL,
    route VARCHAR(10) NOT NULL CHECK (route IN ('FY','DSY')),
    qualifying_exam VARCHAR(30) NOT NULL,
    declared_category VARCHAR(20) NOT NULL,
    effective_category VARCHAR(20) NOT NULL,
    domicile_state VARCHAR(50) NOT NULL,
    raw_marks NUMERIC(8,2),
    marks_scale NUMERIC(8,2),
    marks_pct NUMERIC(5,2) CHECK (marks_pct BETWEEN 0 AND 100),
    maths_marks INT,
    iti_duration_years INT,
    eligibility_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    status VARCHAR(20) NOT NULL DEFAULT 'SUBMITTED',
    source VARCHAR(20) NOT NULL DEFAULT 'ONLINE',
    historical_status VARCHAR(30),
    submitted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (institution_id, academic_year, application_no),
    UNIQUE (applicant_id, academic_year, route)
);

CREATE TABLE application_preference (
    application_id BIGINT NOT NULL REFERENCES application(id),
    course_id BIGINT NOT NULL REFERENCES course(id),
    preference_no INT NOT NULL CHECK (preference_no >= 1),
    PRIMARY KEY (application_id, preference_no),
    UNIQUE (application_id, course_id)
);

CREATE TABLE document (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT NOT NULL REFERENCES application(id),
    doc_type VARCHAR(30) NOT NULL,
    storage_key VARCHAR(500) NOT NULL,
    original_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100),
    size_bytes BIGINT CHECK (size_bytes <= 2097152),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    rejection_reason VARCHAR(500),
    verified_by BIGINT REFERENCES app_user(id),
    verified_at TIMESTAMP,
    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CHECK (status <> 'REJECTED' OR rejection_reason IS NOT NULL)
);

CREATE TABLE admission_round (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institution(id),
    academic_year INT NOT NULL,
    route VARCHAR(10) NOT NULL CHECK (route IN ('FY','DSY')),
    round_no INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    UNIQUE (institution_id, academic_year, route, round_no)
);

CREATE TABLE merit_result (
    id BIGSERIAL PRIMARY KEY,
    round_id BIGINT NOT NULL REFERENCES admission_round(id),
    application_id BIGINT NOT NULL REFERENCES application(id),
    merit_no INT NOT NULL,
    tie_break_value VARCHAR(100),
    UNIQUE (round_id, application_id),
    UNIQUE (round_id, merit_no)
);

CREATE TABLE allotment (
    id BIGSERIAL PRIMARY KEY,
    round_id BIGINT NOT NULL REFERENCES admission_round(id),
    application_id BIGINT NOT NULL REFERENCES application(id),
    course_id BIGINT NOT NULL REFERENCES course(id),
    preference_no INT NOT NULL,
    category_used VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ALLOTTED',
    accept_deadline TIMESTAMP,
    UNIQUE (round_id, application_id)
);

CREATE TABLE fee_receipt (
    id BIGSERIAL PRIMARY KEY,
    allotment_id BIGINT NOT NULL REFERENCES allotment(id),
    receipt_no VARCHAR(30) NOT NULL UNIQUE,
    amount NUMERIC(10,2) NOT NULL CHECK (amount >= 0),
    mode VARCHAR(20) NOT NULL,
    received_by BIGINT REFERENCES app_user(id),
    received_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE import_job (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institution(id),
    file_name VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    total_rows INT NOT NULL DEFAULT 0,
    success_rows INT NOT NULL DEFAULT 0,
    failed_rows INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE import_row (
    id BIGSERIAL PRIMARY KEY,
    import_job_id BIGINT NOT NULL REFERENCES import_job(id),
    row_number INT NOT NULL,
    raw_data TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    error_message VARCHAR(500),
    application_id BIGINT REFERENCES application(id),
    UNIQUE (import_job_id, row_number)
);