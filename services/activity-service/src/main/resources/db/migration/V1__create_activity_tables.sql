CREATE TABLE activity_type (
id_activity_type BIGINT GENERATED ALWAYS AS IDENTITY,
code VARCHAR(30) NOT NULL,
name VARCHAR(200) NOT NULL
);

CREATE TABLE activity (
id_activity BIGINT GENERATED ALWAYS AS IDENTITY,
id_activity_type BIGINT NOT NULL,
start_date TIMESTAMPTZ NOT NULL,
duration_seconds BIGINT NOT NULL CHECK (duration_seconds > 0),
average_heart_rate INTEGER CHECK (average_heart_rate > 0)
);

CREATE TABLE activity_endurance (
id_activity BIGINT NOT NULL,
distance_meters BIGINT NOT NULL CHECK (distance_meters > 0)
);

COMMENT ON COLUMN activity_type.id_activity_type IS 'PK activity type id';
COMMENT ON COLUMN activity_type.code IS 'Activity code';
COMMENT ON COLUMN activity_type.name IS 'Activity name';

COMMENT ON COLUMN activity.id_activity IS 'Id activity PK';
COMMENT ON COLUMN activity.id_activity_type IS 'Id activity type, FK to activity_type table';
COMMENT ON COLUMN activity.start_date IS 'Activity start time';
COMMENT ON COLUMN activity.duration_seconds IS 'Activity duration in seconds';
COMMENT ON COLUMN activity.average_heart_rate IS 'Average heart rate';

COMMENT ON COLUMN activity_endurance.id_activity IS 'PK and FK to activity';
COMMENT ON COLUMN activity_endurance.distance_meters IS 'Distance in meters';

ALTER TABLE activity_type ADD CONSTRAINT pk_activity_type PRIMARY KEY (id_activity_type);
ALTER TABLE activity_type ADD CONSTRAINT activity_type_unique UNIQUE (code);
ALTER TABLE activity ADD CONSTRAINT pk_activity PRIMARY KEY (id_activity);
ALTER TABLE activity ADD CONSTRAINT fk_activity_activity_type FOREIGN KEY(id_activity_type) REFERENCES activity_type (id_activity_type);
ALTER TABLE activity_endurance ADD CONSTRAINT pk_activity_endurance PRIMARY KEY (id_activity);
ALTER TABLE activity_endurance ADD CONSTRAINT fk_activity_endurance_activity FOREIGN KEY(id_activity) REFERENCES activity (id_activity);

CREATE INDEX idx_activity_start_date ON activity (start_date);
CREATE INDEX idx_activity_id_activity_type ON activity (id_activity_type);
