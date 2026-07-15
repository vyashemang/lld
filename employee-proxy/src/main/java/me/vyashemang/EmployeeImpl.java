package me.vyashemang;

public class EmployeeImpl implements EmployeeDAO {



    @Override
    public void create(String client, EmployeeDAO employeeDAO) {
        System.out.println("created new employee");
    }

    @Override
    public void delete(String client, int employeeId) {
        System.out.println("deleted employee with id: " + employeeId);
    }

    @Override
    public EmployeeDO getDetail(String client, int employeeId) {
        System.out.println("fetching data from the DB");
        return new EmployeeDO();
    }
}
