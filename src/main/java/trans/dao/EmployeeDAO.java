package trans.dao;


import trans.model.Employee;

import java.sql.Connection;
import java.sql.SQLException;

public interface EmployeeDAO {

    void insert(Employee emp, Connection con) throws SQLException;
}