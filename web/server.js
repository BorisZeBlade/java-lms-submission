const express = require("express");
const cors = require("cors");
const pool = require("./db");

const app = express();
app.use(cors());
app.use(express.json());
app.use(express.static("public"));




app.get("/items", async (req, res) => {
    const result = await pool.query(
        "SELECT * FROM submissions ORDER BY id DESC"
    );
    res.json(result.rows);
});


app.get("/items/:id", async (req, res) => {
    const { id } = req.params;
    const result = await pool.query(
        "SELECT * FROM submissions WHERE id = $1",
        [id]
    );

    if (result.rows.length === 0) {
        return res.status(404).json({ error: "Not found" });
    }

    res.json(result.rows[0]);
});


app.post("/items", async (req, res) => {
    const { studentName, assignmentTitle, fileUrl, grade } = req.body;

    const result = await pool.query(
        `INSERT INTO submissions 
     (student_name, assignment_title, file_url, grade)
     VALUES ($1, $2, $3, $4)
     RETURNING *`,
        [studentName, assignmentTitle, fileUrl, grade ?? null]
    );

    res.status(201).json(result.rows[0]);
});


app.put("/items/:id", async (req, res) => {
    const { id } = req.params;
    const { studentName, assignmentTitle, fileUrl, grade } = req.body;

    const result = await pool.query(
        `UPDATE submissions
     SET student_name = $1,
         assignment_title = $2,
         file_url = $3,
         grade = $4
     WHERE id = $5
     RETURNING *`,
        [studentName, assignmentTitle, fileUrl, grade ?? null, id]
    );

    if (result.rows.length === 0) {
        return res.status(404).json({ error: "Not found" });
    }

    res.json(result.rows[0]);
});


app.delete("/items/:id", async (req, res) => {
    const { id } = req.params;

    const result = await pool.query(
        "DELETE FROM submissions WHERE id = $1 RETURNING *",
        [id]
    );

    if (result.rows.length === 0) {
        return res.status(404).json({ error: "Not found" });
    }

    res.json({ deleted: true });
});


const PORT = 3000;
app.listen(PORT, () => {
    console.log(`Server running on http://localhost:${PORT}`);
});
