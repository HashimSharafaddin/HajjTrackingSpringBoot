# API Documentation

## Base URL
`http://localhost:8080`

## Response Structure
All API responses follow a standard format:
```json
{
  "Data": { ... },
  "_status": {
    "success": true,
    "errorNo": 0,
    "errorMsg": "successful"
  }
}
```

## Request Wrapper
Most POST requests expect the body to be wrapped in a `Value` key:
```json
{
  "Value": {
    ... request fields ...
  }
}
```

---

## 1. Authentication (`/auth`)

### 1.1 Register User
**Endpoint:** `POST /auth/register`

**Request Body:**
```json
{
  "Value": {
    "username": "user123",
    "password": "password123",
    "u_first_name": "John",
    "u_last_name": "Doe",
    "email": "john@example.com",
    "mobile": "1234567890",
    "u_age": "30",
    "u_gender": "Male",
    "firebaseToken": "fcm_token_here",
    "latLong": "21.4225,39.8262"
  }
}
```

### 1.2 Login
**Endpoint:** `POST /auth/checkLogin`

**Request Body:**
```json
{
  "Value": {
    "username": "user123",
    "password": "password123",
    "mobile": "optional"
  }
}
```

### 1.3 Get User Info
**Endpoint:** `POST /auth/getUser`

**Request Body:**
```json
{
  "Value": {
    "username": "user123"
  }
}
```

### 1.4 Upload Image
**Endpoint:** `POST /auth/uploadImage`  
**Content-Type:** `multipart/form-data`

**Parameters:**
- `file`: The image file to upload.

### 1.5 Get Image
**Endpoint:** `GET /auth/{filename}`

---

## 2. Groups (`/group`)

### 2.1 Add New Group
**Endpoint:** `POST /group/addNewGroup`

**Request Body:**
```json
{
  "Value": {
    "gName": "Hajj Group A",
    "gDesc": "Group for families",
    "circleArea": "500",
    "gId": "unique_group_id",
    "groupType": "Hajj",
    "currentStep": "Tawaf",
    "userId": "owner_user_id",
    "latLong": "21.4225,39.8262"
  }
}
```

### 2.2 Get Group Info
**Endpoint:** `POST /group/getGroupInfo`

**Request Body:**
```json
{
  "Value": {
    "userId": "user_id_here",
    "gCode": "group_code_here",
    "latLong": "current_coordinates"
  }
}
```

### 2.3 Join Group
**Endpoint:** `POST /group/joinGroup`

**Request Body:**
```json
{
  "Value": {
    "userId": "user_id",
    "gCode": "group_code_from_qr",
    "latLong": "current_coordinates"
  }
}
```

### 2.4 Update Tracking Info
**Endpoint:** `POST /group/updateTrackingGroup`

**Request Body:**
```json
{
  "Value": {
    "gId": "group_id",
    "circleArea": "1000",
    "userId": "admin_id",
    "latLong": "center_coordinates"
  }
}
```

### 2.5 Exit/Leave Group
**Endpoint:** `POST /group/exitGroup`

**Request Body:**
```json
{
  "Value": {
    "userId": "user_id",
    "gId": "group_id",
    "latLong": "..."
  }
}
```

### 2.6 Delete Group
**Endpoint:** `POST /group/deleteGroup`

**Request Body:**
```json
{
  "Value": {
    "gId": "group_id",
    "userId": "owner_id",
    "latLong": "..."
  }
}
```

### 2.7 Add Gathering Point
**Endpoint:** `POST /group/addNewGatherPoint`

**Request Body:**
```json
{
  "Value": {
    "name": "Meeting Point A",
    "desc": "Near Gate 1",
    "gCode": "group_code",
    "gatherDate": "2024-06-15 14:00:00",
    "userId": "creator_id"
  }
}
```

### 2.8 Update Gathering Point
**Endpoint:** `POST /group/updateGatherPoint`

**Request Body:**
```json
{
  "Value": {
    "gatheringPointId": "id_to_update",
    "name": "Updated Name",
    "desc": "Updated Description",
    "gCode": "group_code",
    "gatherDate": "2024-06-15 15:00:00",
    "latLong": "21.42,39.82",
    "userId": "creator_id"
  }
}
```

---

## 3. Messaging (`/messaging`)

### 3.1 Send Message
**Endpoint:** `POST /messaging/sendMessage`

**Request Body:**
```json
{
  "Value": {
    "gCode": "group_code",
    "fMember": "sender_id",
    "toMember": "receiver_id_or_all",
    "title": "Recall",
    "body": "Please gather now",
    "userId": "sender_id",
    "latLong": "..."
  }
}
```

### 3.2 Get Messages
**Endpoint:** `POST /messaging/getMessages`

**Request Body:**
```json
{
  "Value": {
    "userId": "user_id",
    "latLong": "..."
  }
}
```

### 3.3 Update Message Status
**Endpoint:** `POST /messaging/updateMessageStatus`

**Request Body:**
```json
{
  "Value": {
    "msgID": "message_id",
    "status": "READ",
    "userId": "user_id",
    "latLong": "..."
  }
}
```

---

## 4. Tracking (`/track`)

### 4.1 Save GPS Point
**Endpoint:** `POST /track/saveGpsPoint`

**Request Body:**
```json
{
  "Value": {
    "gCode": "group_code",
    "pointDesc": "User location update",
    "batLevel": "85",
    "userId": "user_id",
    "latLong": "21.4225,39.8262"
  }
}
```
