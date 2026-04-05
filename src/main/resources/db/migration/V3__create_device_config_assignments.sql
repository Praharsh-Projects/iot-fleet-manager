CREATE TABLE IF NOT EXISTS device_config_assignments (
  id UUID PRIMARY KEY,
  device_id UUID NOT NULL REFERENCES devices(id) ON DELETE CASCADE,
  profile_id UUID NOT NULL REFERENCES config_profiles(id),
  assigned_at TIMESTAMPTZ NOT NULL,
  assigned_by VARCHAR(100),
  UNIQUE(device_id)
);
