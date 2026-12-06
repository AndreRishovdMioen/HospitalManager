API Documentation for hospital room management

Port:<br>
localhost:8080
<details>
    <summary>Building</summary>

    /api/v1/building

    - GET
        Get all buildings
            /all
            Return 200 OK
            Response body:
            [
                {
                    "buildingId": 1,
                    "buildingName": "A",
                    "floorList": []
                }
            ]

        Get building from ID
            /buildingId/{buildingId}
            Return 200 OK
            Response body:
            {
                "buildingId": 1,
                "buildingName": "A",
                "floorList": []
            }

    - POST
        Create new building
            /create
            Return 201 CREATED
            Request body:
            {
                "name": "Name A"
            }

            Response body:
            {
                "buildingId": 1,
                "buildingName": "A",
                "floorList": []
            }

    - PUT
        Update existing building from ID
        NOTE: can not update child objects, use appropriate api
            /update/buildingId/{buildingId}
            Request body:
            {
                "name": "D"
            }
            
            Return 200 OK
            Response body:
            {
                "buildingId": 1,
                "buildingName": "D",
                "floorList": []
            }

    - DELETE
        Delete existing building from ID
        NOTE: Will delete child objects
            /delete/buildingId/{buildingId}
            Return 200 OK
</details>
<details>
    <summary>
    Floor
    </summary>
    /api/v1/floor

    - GET
        Get all floors
            /all
            Return 200 OK
            Response body:
            [
                {
                    "floorId": 1,
                   "floorNumber": 1,
                    "roomList": []
                }
            ]

        Get floor from ID
            /floorId/{floorId}
            Return 200 OK
            Response body:
            {
                "floorId": 1,
                "floorNumber": 1,
                "roomList": []
            }

    - POST
        Create new floor
            /create
            Request body:
            {
                "floorNumber": 5,
                "buildingId": 1
            }
            Return 201 Created
            Response body:
            {
                "floorId": 11,
                "floorNumber": 5,
                "roomList": []
            }

    - PUT
        Update existing floor from ID
        NOTE: can not update child objects, use appropriate api
            /update/floorID/{floorId}
            Request body:
            {
                "floorNumber": 15,
                "buildingId": 3
            }
            Return 200 OK
            Response body:
            {
                "floorId": 11,
                "floorNumber": 15,
                "roomList": []
            }
            
    - DELETE
        Delete existing floor from ID
        NOTE: Will delete child objects
            /delete/floorId/{floorId}
            Return 200 OK
</details>
<details>
    <summary>
    Room
    </summary>
    /api/v1/room

    - GET
        Get all rooms
            /all
            Return 200 OK
            Response body:
            [
                {
                    "roomId": 1,
                    "roomNumber": 105,
                    "patientCapacity": 2,
                    "roomType": "PATIENT_ROOM"
                }
            ]

        Get room from ID
            /roomId/{roomId}
            Return 200 OK
            Response body:
            {
                "roomId": 1,
                "roomNumber": 105,
                "patientCapacity": 2,
                "roomType": "PATIENT_ROOM"
            }

    - POST
        Create new room
            /create
            Request body:
            {
                "roomNumber": "110",
                "patientCapacity": 1,
                "roomType": "PATIENT_ROOM",
                "floorId": 1
            }
            Return 201 Created
            Response body:
            {
                "roomId": 1,
                "roomNumber": 110,
                "patientCapacity": 1,
                "roomType": "PATIENT_ROOM"
            }

    - PUT
        Update existing room from ID
            /update/roomID/{roomId}
            Request body:
            {
                "roomNumber": "110",
                "patientCapacity": 12,
                "roomType": "PATIENT_ROOM",
                "floorId": 1
            }
            Return 200 OK
            Response body:
            {
                "roomId": 1,
                "roomNumber": 110,
                "patientCapacity": 12,
                "roomType": "PATIENT_ROOM"
            }
            
    - DELETE
        Delete existing room from ID
            /delete/roomId/{roomId}
            Return 200 OK
</details>