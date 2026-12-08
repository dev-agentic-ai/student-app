package com.saatvik.studentapp.service;

import com.saatvik.studentapp.dao.StudentDao;
import com.saatvik.studentapp.dto.Student;
import com.saatvik.studentapp.entity.StudentEntity;
import com.saatvik.studentapp.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class StudentServiceImplTest {

    private final StudentDao studentDao = mock(StudentDao.class);
    private final StudentServiceImpl service = new StudentServiceImpl(studentDao);

    private static StudentEntity entity(long id, String name) {
        StudentEntity e = new StudentEntity();
        e.setId(id);
        e.setName(name);
        return e;
    }

    @Test
    void searchByNameIgnoresCase() {
        when(studentDao.findAll()).thenReturn(List.of(entity(1L, "John"), entity(2L, "David"), entity(3L, "johanna")));

        List<String> names = service.searchByName("jo").stream().map(Student::getName).toList();

        assertEquals(List.of("John", "johanna"), names);
    }
}

