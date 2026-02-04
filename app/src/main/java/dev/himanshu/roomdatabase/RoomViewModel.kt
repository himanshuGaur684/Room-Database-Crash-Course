package dev.himanshu.roomdatabase

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.himanshu.roomdatabase.local.AppDatabase
import dev.himanshu.roomdatabase.local.EmployeeDao
import dev.himanshu.roomdatabase.local.EmployeeEntity
import kotlinx.coroutines.launch

class RoomViewModel() : ViewModel() {


    private var _dao: EmployeeDao? = null

    fun initializeRoomDatabase(context: Context) {
        _dao = AppDatabase.getInstance(context).getEmployeeDao()
    }

    fun getAllEmployees() = _dao?.getAllEmployees()


    fun save(name: String, age: Int) = viewModelScope.launch {
        val employeeEntity = EmployeeEntity(name = name, age = age)
        _dao?.save(employeeEntity)
    }

    fun update(name: String, age: Int, id: Int) = viewModelScope.launch {
        val employeeEntity = EmployeeEntity(id = id, name = name, age = age)
        _dao?.update(employeeEntity)
    }

    fun delete(id: Int) = viewModelScope.launch {
        _dao?.delete(id)
    }


}