package com.example.ClassRosterWebService.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.ClassRosterWebService.Entity.Student;

@Repository
public class StudentDaoDB implements StudentDao {

    @Autowired
    JdbcTemplate jdbc;

    @Override
    public Student getStudentById(int id) {
        try {
            final String GET_STUDENT_BY_ID = "SELECT * FROM student WHERE id = ?";
            return jdbc.queryForObject(GET_STUDENT_BY_ID, new StudentMapper(), id);
        } catch (DataAccessException ex) {
            return null;
        }
    }

    @Override
    public List<Student> getAllStudents() {
        final String GET_ALL_STUDENTS = "SELECT * FROM student";
        return jdbc.query(GET_ALL_STUDENTS, new StudentMapper());
    }

    @Override
    @Transactional
    public Student addStudent(Student student) {
        final String INSERT_STUDENT =
                "INSERT INTO student(firstName, lastName, email, teacherId) VALUES(?,?,?,?)";

        jdbc.update(INSERT_STUDENT,
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getTeacherId());

        int newId = jdbc.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
        student.setId(newId);
        return student;
    }

    @Override
    public void updateStudent(Student student) {
        final String UPDATE_STUDENT =
                "UPDATE student SET firstName=?, lastName=?, email=?, teacherId=? WHERE id=?";

        jdbc.update(UPDATE_STUDENT,
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getTeacherId(),
                student.getId());
    }

    @Override
    public void deleteStudentById(int id) {
        final String DELETE_STUDENT = "DELETE FROM student WHERE id = ?";
        jdbc.update(DELETE_STUDENT, id);
    }

    public static final class StudentMapper implements RowMapper<Student> {
        @Override
        public Student mapRow(ResultSet rs, int index) throws SQLException {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setFirstName(rs.getString("firstName"));
            s.setLastName(rs.getString("lastName"));
            s.setEmail(rs.getString("email"));
            s.setTeacherId(rs.getInt("teacherId"));
            return s;
        }
    }
}
