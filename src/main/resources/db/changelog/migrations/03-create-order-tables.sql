CREATE TABLE IF NOT EXISTS public.orders
(
    id          uuid DEFAULT gen_random_uuid()
        CONSTRAINT orders_pk
            PRIMARY KEY,
    customer_id bigint             NOT NULL
        CONSTRAINT orders_users_id_fk
            REFERENCES public.users,
    status      varchar(20)        NOT NULL,
    created_at  timestamp DEFAULT now() NOT NULL,
    total_price decimal(10, 2)     NOT NULL
);

CREATE TABLE IF NOT EXISTS public.order_items
(
    id          uuid DEFAULT gen_random_uuid()
        CONSTRAINT order_items_pk
            PRIMARY KEY,
    order_id    uuid               NOT NULL
        CONSTRAINT order_items_orders_id_fk
            REFERENCES public.orders (id),
    product_id  bigint             NOT NULL
        CONSTRAINT order_items_products_id_fk
            REFERENCES public.products,
    unit_price  decimal(10, 2)     NOT NULL,
    quntity     int                NOT NULL,
    total_price decimal(10, 2)     NOT NULL
);
