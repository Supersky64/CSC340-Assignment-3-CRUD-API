# CSC340-Assignment-3-CRUD-API

## API Endpoints

All endpoints use the base URL: `http://localhost:8080/api/characters`

### 1. Get All Characters

```http
GET /api/characters
````

**Response:**

```json
[
  {
		"id": 1,
		"name": "Sonic",
		"universe": "Sonic the Hedgehog",
		"role": "Hedgehog",
		"description": "Fastest Thing Alive",
		"createdAt": "2026-07-06 18:14"
	},
  {
	    "id": 2,
	    "name": "Rex",
	    "universe": "Xenoblade",
	    "role": "Salvager",
	    "description": "The Driver of the Aegis.",
	    "createdAt": "2026-07-06 18:08"
    }
]
```

### 2. Get Characters by ID

```http
GET /api/characters/{id}
```

**Response:**

```json
    {
        "id": 1,
	    "name": "Sonic",
		"universe": "Sonic the Hedgehog",
		"role": "Hedgehog",
		"description": "Fastest Thing Alive",
		"createdAt": "2026-07-06 18:14"
    }
```


### 3. Create a New Post

```http
POST /api/characters
request body:
{
    "name": "Shulk",
    "universe": "Xenoblade",
    "role": "Engineer",
    "description": "Wielder of the Monado."
}
```

**Response:**

```json
{
    "id": 3,
	"name": "Shulk",
	"universe": "Xenoblade",
	"role": "Engineer",
	"description": "Wielder of the Monado.",
	"createdAt": "2026-07-06 18:08"
}
```

### 4. Update an Existing Post

```http
PUT /api/characters/{id}
request body:
{
	"name": "Sonic",
    "universe": "Sonic the Hedgehog",
    "role": "Updated Role",
    "description": "Updated Description"
}
```

**Response:**

```json
{
    "id": 1,
	"name": "Sonic",
	"universe": "Sonic the Hedgehog",
	"role": "Updated Role",
	"description": "Updated Description",
	"createdAt": "2026-07-06 19:23"
}
```

### 5. Delete a Character

```http
DELETE /api/characters/{id}
```

**Response:** <Empty>

### 6. Search Character by Name or Description

```http
GET /api/characters/search?query={monado}
```

**Response:**

```json
[
  {
    "id": 3,
	"name": "Shulk",
	"universe": "Xenoblade",
	"role": "Engineer",
	"description": "Wielder of the Monado.",
	"createdAt": "2026-07-06 18:08"
  }
]
```

### 7. Search Characters by Role

```http
GET /api/posts/role?role=salvager
```

**Response:**

```json
[
  {
        "id": 2,
	    "name": "Rex",
	    "universe": "Xenoblade",
	    "role": "Salvager",
	    "description": "The Driver of the Aegis.",
	    "createdAt": "2026-07-06 18:08"
  }
]
```

### 7. Search Characters by Universe

```http
GET /api/posts/universe?universe=xenoblade
```

**Response:**

```json
[
  {
        "id": 2,
	    "name": "Rex",
	    "universe": "Xenoblade",
	    "role": "Salvager",
	    "description": "The Driver of the Aegis.",
	    "createdAt": "2026-07-06 18:08"
  },
  {
		"id": 3,
		"name": "Shulk",
		"universe": "Xenoblade",
		"role": "Engineer",
		"description": "Wielder of the Monado.",
		"createdAt": "2026-07-06 18:08"
	}
]
```

## Link to Render
```http
https://csc340-assignment-3-crud-api-2.onrender.com/api/characters
```