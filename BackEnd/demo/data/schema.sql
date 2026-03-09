CREATE TABLE person (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20),
    birth_day DATE
);


CREATE TABLE users(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,

    person_id BIGINT,
    CONSTRAINT fk_users_person
                  FOREIGN KEY (person_id)
                  REFERENCES person(id)
);

CREATE TABLE category(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    name VARCHAR(255) NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE post(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    title VARCHAR(150) NOT NULL,
    content TEXT NOT NULL,

    author_id BIGINT NOT NULL,
    CONSTRAINT fk_post_author FOREIGN KEY (author_id) REFERENCES users(id)
);

CREATE TABLE post_categories(
    post_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,

    PRIMARY KEY (post_id, category_id),

    CONSTRAINT fk_post_categories_post
                            FOREIGN KEY (post_id)
                            REFERENCES post(id),

    CONSTRAINT fk_post_categories_category
                            FOREIGN KEY (category_id)
                            REFERENCES category(id)
);

CREATE TABLE comment (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     created_at TIMESTAMP,
     updated_at TIMESTAMP,
     content TEXT NOT NULL,
     commented_at TIMESTAMP,
     edited_at TIMESTAMP,

     author_id BIGINT NOT NULL,
     post_id BIGINT NOT NULL,
     edited_by_id BIGINT,

     CONSTRAINT fk_comment_author FOREIGN KEY (author_id) REFERENCES users(id),
     CONSTRAINT fk_comment_post FOREIGN KEY (post_id) REFERENCES post(id),
     CONSTRAINT fk_comment_edited_by FOREIGN KEY (edited_by_id) REFERENCES users(id)
);

CREATE TABLE user_allowed_categories (
    user_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,

    PRIMARY KEY (user_id, category_id),

    CONSTRAINT fk_uac_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_uac_category FOREIGN KEY (category_id) REFERENCES category(id)
);

CREATE TABLE post_allowed_users (
    post_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,

    PRIMARY KEY (post_id, user_id),

    CONSTRAINT fk_pau_post FOREIGN KEY (post_id) REFERENCES post(id),
    CONSTRAINT fk_pau_user FOREIGN KEY (user_id) REFERENCES users(id)
);


