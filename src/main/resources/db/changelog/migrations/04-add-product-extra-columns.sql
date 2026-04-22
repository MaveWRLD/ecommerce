ALTER TABLE products ADD COLUMN IF NOT EXISTS short_description text;
ALTER TABLE products ADD COLUMN IF NOT EXISTS weight numeric(8, 3);
ALTER TABLE products ADD COLUMN IF NOT EXISTS length numeric(8, 3);
ALTER TABLE products ADD COLUMN IF NOT EXISTS width numeric(8, 3);
ALTER TABLE products ADD COLUMN IF NOT EXISTS height numeric(8, 3);
ALTER TABLE products ADD COLUMN IF NOT EXISTS low_stock_threshold integer NOT NULL DEFAULT 10;
