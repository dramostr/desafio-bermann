CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- =============================================================================
-- USUARIOS
-- =============================================================================

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    dni VARCHAR(20) NOT NULL UNIQUE,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW()
);

CREATE INDEX idx_users_dni ON users(dni);

-- =============================================================================
-- VEHÍCULOS
-- =============================================================================

CREATE TABLE vehicles (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    license_plate VARCHAR(20) NOT NULL UNIQUE,
    brand VARCHAR(100) not null ,
    year INTEGER not null ,
    odometer double precision not null ,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW()
);

CREATE INDEX idx_vehicles_plate ON vehicles(license_plate);

-- =============================================================================
-- ASIGNACIÓN USUARIO - VEHÍCULO
-- =============================================================================

CREATE TABLE users_assign_vehicles (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL,
    vehicle_id UUID NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW(),
    CONSTRAINT fk_assignment_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_assignment_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicles(id) ON DELETE CASCADE
);

CREATE INDEX idx_users_assign_vehicles ON users_assign_vehicles(user_id, vehicle_id);

-- =============================================================================
-- EVENTOS GPS
-- =============================================================================

CREATE TABLE gps_events (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    vehicle_id UUID NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    vehicle_speed INTEGER NOT NULL,
    engine_status BOOLEAN NOT NULL,
    battery_level INTEGER,
    event_type VARCHAR(50) NOT NULL,
    event_timestamp TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT fk_gps_event_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicles(id) ON DELETE CASCADE
);

CREATE INDEX idx_gps_vehicle_timestamp ON gps_events(vehicle_id, event_timestamp DESC);
CREATE INDEX idx_gps_event_type ON gps_events(event_type);

-- =============================================================================
-- ALERTAS
-- =============================================================================

CREATE TABLE alerts (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    gps_event_id UUID NOT NULL,
    alert_type VARCHAR(50) NOT NULL,
    message VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT fk_alert_gps_event FOREIGN KEY (gps_event_id) REFERENCES gps_events(id) ON DELETE CASCADE
);

CREATE INDEX idx_alerts_created_at ON alerts(created_at DESC);
CREATE INDEX idx_alerts_gps_event ON alerts(gps_event_id);