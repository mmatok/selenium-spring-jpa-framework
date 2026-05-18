DROP TABLE IF EXISTS tenant_case;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50),
                       password VARCHAR(50),
                       account_status VARCHAR(20)
);

CREATE TABLE tenant_case (
                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             brand_name VARCHAR(100),
                             brand_url VARCHAR(255),
                             crm_user_id BIGINT,
                             FOREIGN KEY (crm_user_id) REFERENCES users(id)
);

-- Seed Data for Testing
INSERT INTO users (username, password, account_status) VALUES
                                                           ('standard_user', 'secret_sauce', 'active'),
                                                           ('locked_out_user', 'secret_sauce', 'locked'),
                                                           ('problem_user', 'secret_sauce', 'active'),
                                                           ('performance_glitch_user', 'secret_sauce', 'active'),
                                                           ('error_user', 'secret_sauce', 'active'),
                                                           ('visual_user', 'secret_sauce', 'active');

INSERT INTO tenant_case (brand_name, brand_url, crm_user_id) VALUES
    ('Swag Labs', 'https://www.saucedemo.com/', 1);