package com.example.demo.Service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepository;
import com.example.demo.Service.EmployeeService;
import com.example.demo.dto.EmployeeDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.EmployeeMapper;

import lombok.AllArgsConstructor;


@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService{

	private EmployeeRepository employeeRepository;
//	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
//	        this.employeeRepository = employeeRepository;
//	    }
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		// TODO Auto-generated method stub
		Employee employee=EmployeeMapper.mapToEmployee(employeeDto);
		
		Employee savedEmployee=employeeRepository.save(employee);
		
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);
	}
	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		// TODO Auto-generated method stub
	    Employee employee=employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee is not exist with given id:"+employeeId));
	    return EmployeeMapper.mapToEmployeeDto(employee); 
	}
	@Override
	public List<EmployeeDto> getAllEmployees() {
		// TODO Auto-generated method stub
		
		List<Employee> employees=employeeRepository.findAll();
		
		return employees.stream().map((employee)->EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
	}
	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
		// TODO Auto-generated method stub
		
		Employee employee=employeeRepository.findById(employeeId).orElseThrow(() ->new ResourceNotFoundException("Employee is not exists with given id:"+employeeId));
		
		employee.setFirstName(updatedEmployee.getFirstName());
		employee.setLastName(updatedEmployee.getLastName());
		employee.setEmail(updatedEmployee.getEmail());
		Employee updatedEmployeeData=employeeRepository.save(employee);
		
		return EmployeeMapper.mapToEmployeeDto(updatedEmployeeData);
		
		
	}
	@Override
	public void deleteEmployee(Long employeeId) {
		// TODO Auto-generated method stub
		
		Employee employee=employeeRepository.findById(employeeId).orElseThrow(() ->new ResourceNotFoundException("Employee is not exists with given id:"+employeeId));
		
		employeeRepository.deleteById(employeeId);
		
	}
	

}
