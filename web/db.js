const { Pool } = require("pg");

const pool = new Pool({
    host: "localhost",
    port: 5432,
    database: "lms_db",
    user: "postgres",
    password: "1"
});

module.exports = pool;
