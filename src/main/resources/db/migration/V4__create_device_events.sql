CREATE TABLE IF NOT EXISTS device_events (
  id UUID PRIMARY KEY,
  device_id UUID NOT NULL REFERENCES devices(id) ON DELETE CASCADE,
  event_type VARCHAR(30) NOT NULL,
  previous_value TEXT,
  new_value TEXT,
  occurred_at TIMESTAMPTZ NOT NULL
);
