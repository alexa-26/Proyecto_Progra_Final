package com.edu.uptc.ejerciciosdidacticos.login.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UserDatabaseHelper(context: Context): SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object{
        private const val DATABASE_NAME = "users.db"
        private const val DATABASE_VERSION = 2
        private const val TABLE_NAME = "user"
        private const val COLUMN_ID = "id"
        private const val COLUMN_USERNAME = "username"
        private const val COLUMN_PASSWORD = "password"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        /* Crea la tabla */
        val queryCreate = "CREATE TABLE $TABLE_NAME($COLUMN_ID INTEGER PRIMARY KEY, $COLUMN_USERNAME TEXT, $COLUMN_PASSWORD TEXT)"
        db?.execSQL(queryCreate)

        /*Crea un usuario por defecto */
        val queryInsert = "INSERT INTO $TABLE_NAME ($COLUMN_USERNAME, $COLUMN_PASSWORD) VALUES ('jose', '1234')"
        db?.execSQL(queryInsert)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        /*Elimina la tabla anterior */
        val sqlDrop = "DROP TABLE IF EXISTS $TABLE_NAME"
        db?.execSQL(sqlDrop)
        /*Crea de nuevo la tabla */
        this.onCreate(db)
    }

    /*valida si un usuario existe en la tabla */
    fun validateUser(user: UserDTO): Boolean{
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_USERNAME = ? AND $COLUMN_PASSWORD = ?"
        val cursor = db.rawQuery(query, arrayOf(user.username, user.password))
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    /*verifica si un nombre de usuario ya existe */
    fun userExists(username: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COLUMN_USERNAME = ?",
            arrayOf(username)
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }
    fun insertUser(user: UserDTO): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_USERNAME, user.username)
            put(COLUMN_PASSWORD, user.password)
        }
        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result != -1L // Retorna true si se insertó correctamente
    }

    fun updateUser(user: UserDTO): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_USERNAME, user.username)
            put(COLUMN_PASSWORD, user.password)
        }
        val whereClause = "$COLUMN_ID = ?"
        val whereArgs = arrayOf(user.id.toString())
        val result = db.update(TABLE_NAME, values, whereClause, whereArgs)
        db.close()
        return result > 0 // Retorna true si se actualizó al menos una fila
    }

    fun getUsers(): List<UserDTO>{
        val usersList = mutableListOf<UserDTO>()
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME"
        val cursor = db.rawQuery(query, null)
        while(cursor.moveToNext()){
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME))
            val password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD))
            val user = UserDTO(id, username, password)
            usersList.add(user)
        }
        cursor.close()
        db.close()
        return usersList
    }

    fun deleteUserById(nodeId: Int): Boolean {
        val db = writableDatabase
        val whereClause = "$COLUMN_ID = ?"
        val whereArgs = arrayOf(nodeId.toString())
        val result = db.delete(TABLE_NAME, whereClause, whereArgs)
        db.close()
        return result > 0 // Retorna true si se eliminó al menos una fila
    }

    fun getUserById(userId: Int): UserDTO? {
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_ID = ?"
        val cursor = db.rawQuery(query, arrayOf(userId.toString()))

        var user: UserDTO? = null
        if (cursor.moveToFirst()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME))
            val password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD))
            user = UserDTO(id, username, password)
        }

        cursor.close()
        db.close()
        return user
    }
}