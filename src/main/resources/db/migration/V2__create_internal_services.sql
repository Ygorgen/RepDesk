
CREATE TABLE internal_services (
                                   id BIGINT NOT NULL AUTO_INCREMENT,
                                   device_model VARCHAR(100) NOT NULL,
                                   service_performed VARCHAR(255) NOT NULL,
                                   cost DECIMAL(10,2) NOT NULL,
                                   amount_charged DECIMAL(10,2) NOT NULL,
                                   protocol VARCHAR(30) NOT NULL,
                                   created_at DATE,

                                   PRIMARY KEY (id),
                                   CONSTRAINT uk_internal_services_protocol UNIQUE (protocol)
);
