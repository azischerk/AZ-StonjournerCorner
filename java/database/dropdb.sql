-- **************************************************************
-- This script destroys the database and associated users
-- **************************************************************

-- The following line terminates any active connections to the database so that it can be destroyed
SELECT pg_terminate_backend(pid)
FROM pg_stat_activity
WHERE datname = 'draft_league_manager';

DROP DATABASE draft_league_manager;

DROP USER final_capstone_owner;
DROP USER final_capstone_appuser;
