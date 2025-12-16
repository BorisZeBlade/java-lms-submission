package com.example.lms.config;

public class AppConfig {


    public static final String REPO_TYPE = "MONGO"; // or "POSTGRES"


    //PostgreSQL
    public static final String PG_URL = "jdbc:postgresql://localhost:5432/lms_db";
    public static final String PG_USER = "postgres";
    public static final String PG_PASSWORD = "1";

    //MongoDB Atlas
    public static final String MONGO_URI =
            "mongodb+srv://lms_user:pas123@lms-cluster.qv9lopy.mongodb.net/?retryWrites=true&w=majority";

    public static final String MONGO_DB = "lms_db";
    public static final String MONGO_COLLECTION = "submissions";
}
