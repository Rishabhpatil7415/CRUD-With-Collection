import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeDao {

	List<Employee> empList = new ArrayList<Employee>();

	@Override
	public void addEmp(Employee employee) {
		// TODO Auto-generated method stub
		empList.add(employee);
	}

	@Override
	public List<Employee> view() {
		// TODO Auto-generated method stub
		return empList;
	}

}
