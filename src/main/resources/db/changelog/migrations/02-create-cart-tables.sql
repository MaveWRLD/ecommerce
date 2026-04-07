-- =========================================
-- 01. CARTS TABLE
-- =========================================
CREATE TABLE carts (
    id UUID PRIMARY KEY,
    user_id BIGINT,
    date_created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_carts_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE SET NULL
);

CREATE INDEX idx_carts_user_id ON carts(user_id);
CREATE INDEX idx_carts_date_created ON carts(date_created);


CREATE TABLE cart_items (
    id BIGSERIAL PRIMARY KEY,
    cart_id UUID NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,

CONSTRAINT fk_cart_items_cart
FOREIGN KEY (cart_id)
REFERENCES carts(id)
ON DELETE CASCADE,

CONSTRAINT fk_cart_items_product
FOREIGN KEY (product_id)
REFERENCES products(id)
ON DELETE CASCADE,

CONSTRAINT uk_cart_items_cart_product
UNIQUE (cart_id, product_id)
);

CREATE INDEX idx_cart_items_cart_id ON cart_items(cart_id);
CREATE INDEX idx_cart_items_product_id ON cart_items(product_id);