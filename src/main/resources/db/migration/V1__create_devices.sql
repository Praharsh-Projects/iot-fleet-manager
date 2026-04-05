CREATE TABLE IF NOT EXISTS devices (
  id UUID PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  mac_address VARCHAR(17) NOT NULL UNIQUE,
  ip_address VARCHAR(45),
  type VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL,
  firmware_version VARCHAR(50),
  registered_at TIMESTAMPTZ NOT NULL,
  last_seen_at TIMESTAMPTZ
);
