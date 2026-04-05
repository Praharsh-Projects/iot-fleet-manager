CREATE TABLE IF NOT EXISTS config_profiles (
  id UUID PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  description TEXT,
  settings_json TEXT NOT NULL,
  created_at TIMESTAMPTZ NOT NULL
);
