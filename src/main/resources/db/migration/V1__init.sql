CREATE TABLE t_category(
    category_id BIGSERIAL PRIMARY KEY,
    category_name VARCHAR(255) NOT NULL,
);

CREATE TABLE t_item(
    item_id BIGSERIAL PRIMARY KEY,
    item_name VARCHAR(255) NOT NULL,
    item_price FLOAT NOT NULL,
    category_id BIGINT NOT NULL,
    CONSTRAINT fk_item_category FOREIGN KEY category_id REFERENCES t_category(category_id);
);

CREATE TABLE t_customer(
    customer_id BIGSERIAL PRIMARY KEY,
    customer_name VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL
);

CREATE TABLE t_customer_cart(
    customer_id BIGINT NOT NULL,
    item_id BIGINT NOT NULL,
    PRIMARY KEY(customer_id, item_id),
    CONSTRAINT fk_customer_cart_customer FOREIGN KEY customer_id REFERENCES t_customer(customer_id) ON DELETE CASCADE,
    CONSTRAINT fk_customer_cart_item FOREIGN KEY item_id REFERENCES t_item(item_id) ON DELETE CASCADE
);