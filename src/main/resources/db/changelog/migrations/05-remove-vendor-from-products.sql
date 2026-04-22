ALTER TABLE products DROP CONSTRAINT IF EXISTS products_vendor_id_fkey;
DROP INDEX IF EXISTS idx_products_vendor_id;
ALTER TABLE products DROP COLUMN IF EXISTS vendor_id;
