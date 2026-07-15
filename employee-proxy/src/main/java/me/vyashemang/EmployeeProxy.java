package me.vyashemang;

public class EmployeeProxy implements EmployeeDAO{

    private EmployeeImpl employee;

    public EmployeeProxy() {
        this.employee = new EmployeeImpl();
    }

    @Override
    public void create(String client, EmployeeDAO employeeDAO) throws Exception {
        if ("ADMIN".equals(client)) {
            employee.create(client, employeeDAO);
            return;
        }
        throw new Exception("NOT ENOUGH PERMISSION");
    }

    @Override
    public void delete(String client, int employeeId) throws Exception {
        if ("ADMIN".equals(client)) {
            employee.delete(client, employeeId);
            return;
        }
        throw new Exception("NOT ENOUGH PERMISSION");
    }

    @Override
    public EmployeeDO getDetail(String client, int employeeId) throws Exception {
        if ("ADMIN".equals(client) || "USER".equals(client)) {
            return employee.getDetail(client, employeeId);
        }
        throw new Exception("NOT ENOUGH PERMISSION");
    }
}
