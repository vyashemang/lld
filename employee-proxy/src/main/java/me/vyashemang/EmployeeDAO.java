package me.vyashemang;

public interface EmployeeDAO {
    void create(String client, EmployeeDAO employeeDAO) throws Exception;
    void delete(String client, int employeeId) throws Exception;
    EmployeeDO getDetail(String client, int employeeId) throws Exception;
}
