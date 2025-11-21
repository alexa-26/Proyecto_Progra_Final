package com.edu.uptc.ejerciciosdidacticos.worker.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class WorkerDatabaseHelper(context: Context)
    : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "empresaWorker.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_NAME = "worker"
        const val COLUMN_ID = "id"
        const val COLUMN_NOMBRE = "nombre"
        const val COLUMN_APELLIDO = "apellido"
        const val COLUMN_CEDULA = "cedula"
        const val COLUMN_CARGO = "cargo"
        const val COLUMN_SALARIO = "salario"
        const val COLUMN_FECHA_INGRESO = "fechaIngreso"
        const val COLUMN_EMPRESA_ID = "empresaId"
    }

    override fun onCreate(db: SQLiteDatabase?) {

        val sql = """
            CREATE TABLE $TABLE_NAME (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOMBRE TEXT,
                $COLUMN_APELLIDO TEXT,
                $COLUMN_CEDULA TEXT UNIQUE,
                $COLUMN_CARGO TEXT,
                $COLUMN_SALARIO REAL,
                $COLUMN_FECHA_INGRESO TEXT,
                $COLUMN_EMPRESA_ID INTEGER
            )
        """
        db?.execSQL(sql)

        db?.execSQL("""
            INSERT INTO $TABLE_NAME 
            ($COLUMN_NOMBRE, $COLUMN_APELLIDO, $COLUMN_CEDULA, $COLUMN_CARGO, 
             $COLUMN_SALARIO, $COLUMN_FECHA_INGRESO, $COLUMN_EMPRESA_ID)
            VALUES ('Carlos', 'Ramírez', '1029384756', 'Ingeniero', 4500000, '2020-01-10', 1)
        """)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertWorker(worker: WorkerDTO) {
        val db = writableDatabase

        val values = ContentValues().apply {
            put(COLUMN_NOMBRE, worker.nombre)
            put(COLUMN_APELLIDO, worker.apellido)
            put(COLUMN_CEDULA, worker.cedula)
            put(COLUMN_CARGO, worker.cargo)
            put(COLUMN_SALARIO, worker.salario)
            put(COLUMN_FECHA_INGRESO, worker.fechaIngreso)
            put(COLUMN_EMPRESA_ID, worker.empresaId)
        }

        db.insert(TABLE_NAME, null, values)
        db.close()
    }

    fun getWorkers(): List<WorkerDTO> {
        val list = mutableListOf<WorkerDTO>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)

        while(cursor.moveToNext()) {
            list.add(
                WorkerDTO(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)),
                    apellido = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_APELLIDO)),
                    cedula = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CEDULA)),
                    cargo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CARGO)),
                    salario = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SALARIO)),
                    fechaIngreso = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA_INGRESO)),
                    empresaId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_EMPRESA_ID))
                )
            )
        }

        cursor.close()
        db.close()
        return list
    }

    fun deleteWorker(id: Int) {
        val db = writableDatabase
        db.delete(TABLE_NAME, "$COLUMN_ID = ?", arrayOf(id.toString()))
        db.close()
    }

    fun updateWorker(worker: WorkerDTO): Boolean {
        val db = writableDatabase

        val values = ContentValues().apply {
            put(COLUMN_NOMBRE, worker.nombre)
            put(COLUMN_APELLIDO, worker.apellido)
            put(COLUMN_CEDULA, worker.cedula)
            put(COLUMN_CARGO, worker.cargo)
            put(COLUMN_SALARIO, worker.salario)
            put(COLUMN_FECHA_INGRESO, worker.fechaIngreso)
            put(COLUMN_EMPRESA_ID, worker.empresaId)
        }

        val result = db.update(
            TABLE_NAME,
            values,
            "$COLUMN_ID = ?",
            arrayOf(worker.id.toString())
        )

        db.close()
        return result > 0
    }
    fun getWorkerById(id: Int): WorkerDTO? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COLUMN_ID = ?",
            arrayOf(id.toString())
        )

        var worker: WorkerDTO? = null

        if (cursor.moveToFirst()) {
            worker = WorkerDTO(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)),
                apellido = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_APELLIDO)),
                cedula = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CEDULA)),
                cargo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CARGO)),
                salario = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SALARIO)),
                fechaIngreso = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA_INGRESO)),
                empresaId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_EMPRESA_ID))
            )
        }

        cursor.close()
        db.close()
        return worker
    }

}
