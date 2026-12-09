
flowchart TB
UI[Angular Frontend]
GW[Spring Cloud API Gateway]

    UI --> GW

    GW --> AUTH[Auth Service]
    GW --> PAT[Patient Service]
    GW --> DOC[Doctor Service]
    GW --> APP[Appointment Service]
    GW --> MED[Medical Record Service]
    GW --> BILL[Billing Service]

    PAT --> PDB[(Patient DB)]
    DOC --> DDB[(Doctor DB)]
    AUTH --> ADB[(Auth DB)]
    APP --> APDB[(Appointment DB)]
    MED --> MDB[(Medical Record DB)]
    BILL --> BDB[(Billing DB)]

    APP -->|REST| DOC
    APP -->|REST| PAT

    APP -->|Publish events| KAFKA[Apache Kafka]
    KAFKA --> NOTIF[Notification Service]
    NOTIF --> NDB[(Notification DB)]
    NOTIF --> EMAIL[Email Provider]

    MED -->|Consultation completed event| KAFKA
