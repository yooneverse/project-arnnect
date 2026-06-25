SET @member_table_exists = (
    SELECT COUNT(*)
    FROM information_schema.tables
    WHERE table_schema = DATABASE()
      AND table_name = 'member'
);

SET @member_alter_sql = IF(
    @member_table_exists = 1,
    'ALTER TABLE member
        MODIFY COLUMN name VARCHAR(255) NOT NULL,
        MODIFY COLUMN email VARCHAR(64) NOT NULL,
        ADD COLUMN IF NOT EXISTS email_encrypted VARCHAR(512) NULL AFTER email,
        MODIFY COLUMN phone VARCHAR(64) NOT NULL,
        ADD COLUMN IF NOT EXISTS phone_encrypted VARCHAR(512) NULL AFTER phone,
        MODIFY COLUMN birth VARCHAR(255) NOT NULL',
    'SELECT 1'
);

PREPARE member_stmt FROM @member_alter_sql;
EXECUTE member_stmt;
DEALLOCATE PREPARE member_stmt;
