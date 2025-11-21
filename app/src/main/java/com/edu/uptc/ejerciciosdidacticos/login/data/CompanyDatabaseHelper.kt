package com.edu.uptc.ejerciciosdidacticos.company.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class CompanyDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "companies.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_NAME = "company"

        private const val COLUMN_ID = "id"
        private const val COLUMN_NIT = "nit"
        private const val COLUMN_NOMBRE = "nombre"
        private const val COLUMN_DIRECCION = "direccion"
        private const val COLUMN_TELEFONO = "telefono"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_SECTOR = "sector"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val query = """
            CREATE TABLE $TABLE_NAME(
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NIT TEXT UNIQUE,
                $COLUMN_NOMBRE TEXT,
                $COLUMN_DIRECCION TEXT,
                $COLUMN_TELEFONO TEXT,
                $COLUMN_EMAIL TEXT,
                $COLUMN_SECTOR TEXT
            )
        """.trimIndent()

        db?.execSQL(query)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    //CRUD

    fun insertCompany(company: CompanyDTO): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NIT, company.nit)
            put(COLUMN_NOMBRE, company.nombre)
            put(COLUMN_DIRECCION, company.direccion)
            put(COLUMN_TELEFONO, company.telefono)
            put(COLUMN_EMAIL, company.email)
            put(COLUMN_SECTOR, company.sector)
        }

        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result != -1L
    }

    fun updateCompany(company: CompanyDTO): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NIT, company.nit)
            put(COLUMN_NOMBRE, company.nombre)
            put(COLUMN_DIRECCION, company.direccion)
            put(COLUMN_TELEFONO, company.telefono)
            put(COLUMN_EMAIL, company.email)
            put(COLUMN_SECTOR, company.sector)
        }

        val result = db.update(
            TABLE_NAME,
            values,
            "$COLUMN_ID = ?",
            arrayOf(company.id.toString())
        )

        db.close()
        return result > 0
    }

    fun getCompanies(): List<CompanyDTO> {
        val list = mutableListOf<CompanyDTO>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)

        while (cursor.moveToNext()) {
            list.add(
                CompanyDTO(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    nit = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NIT)),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)),
                    direccion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIRECCION)),
                    telefono = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONO)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)),
                    sector = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SECTOR))
                )
            )
        }

        cursor.close()
        db.close()
        return list
    }

    fun getCompanyById(id: Int): CompanyDTO? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COLUMN_ID = ?",
            arrayOf(id.toString())
        )

        var company: CompanyDTO? = null

        if (cursor.moveToFirst()) {
            company = CompanyDTO(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                nit = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NIT)),
                nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)),
                direccion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIRECCION)),
                telefono = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONO)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)),
                sector = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SECTOR)),
            )
        }

        cursor.close()
        db.close()
        return company
    }

    fun deleteCompany(id: Int): Boolean {
        val db = writableDatabase
        val result = db.delete(TABLE_NAME, "$COLUMN_ID = ?", arrayOf(id.toString()))
        db.close()
        return result > 0
    }

    //VALIDACIONES
    fun companyExistsByNit(nit: String, excludeId: Int? = null): Boolean {
        val db = readableDatabase
        val cursor = if (excludeId == null) {
            db.rawQuery("SELECT * FROM $TABLE_NAME WHERE $COLUMN_NIT = ?", arrayOf(nit))
        } else {
            db.rawQuery(
                "SELECT * FROM $TABLE_NAME WHERE $COLUMN_NIT = ? AND $COLUMN_ID != ?",
                arrayOf(nit, excludeId.toString())
            )
        }

        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }
}
