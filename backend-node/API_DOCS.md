# API Documentation

## Authentication
### Register User
**POST** `/api/auth/register`
Body:
```json
{
  "name": "Nurse Joy",
  "email": "nurse@example.com",
  "password": "password123",
  "role": "Nurse" // Admin, Doctor, Nurse
}
```

### Login User
**POST** `/api/auth/login`
Body:
```json
{
  "email": "nurse@example.com",
  "password": "password123"
}
```
Response:
```json
{
  "_id": "651...",
  "name": "Nurse Joy",
  "email": "nurse@example.com",
  "role": "Nurse",
  "token": "eyJhbG..."
}
```

## Patients
### Create Patient
**POST** `/api/patients`
Headers: `Authorization: Bearer <token>`
Body:
```json
{
  "name": "John Doe",
  "age": 45,
  "gender": "Male",
  "contactNumber": "1234567890",
  "diagnosis": "Hypertension",
  "assignedDoctor": "<Doctor_ID>"
}
```

### Get All Patients
**GET** `/api/patients`

## Vitals
### Add Vitals
**POST** `/api/vitals`
Body:
```json
{
  "patientId": "<patient_id>",
  "heartRate": 80,
  "bloodPressureSystolic": 120,
  "bloodPressureDiastolic": 80,
  "oxygenLevel": 98,
  "temperature": 36.5
}
```
*Note: Alerts are automatically generated if values are critical.*

### Get Vitals History
**GET** `/api/vitals/:patientId`

## Instructions
### Create Instruction
**POST** `/api/instructions`
Body:
```json
{
  "patientId": "<patient_id>",
  "title": "Administer Medication",
  "description": "Give 500mg Paracetamol",
  "priority": "High"
}
```

### Update Status
**PUT** `/api/instructions/:id/status`
Body:
```json
{
  "status": "Completed"
}
```

## Alerts
### Get Active Alerts
**GET** `/api/alerts`

### Acknowledge Alert
**PUT** `/api/alerts/:id/acknowledge`

### Resolve Alert
**PUT** `/api/alerts/:id/resolve`
