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

    @Test
    void searchByNameIgnoresCase() {
        when(studentDao.findAll()).thenReturn(List.of(entity(1L, "John"), entity(2L, "David"), entity(3L, "johanna")));

        List<String> names = service.searchByName("jo").stream().map(Student::getName).toList();

        assertEquals(List.of("John", "johanna"), names);
    }

    private static StudentEntity entity(long id, String name) {
        StudentEntity e = new StudentEntity();
        e.setId(id);
        e.setName(name);
        return e;
    }

    private List<String> names(int page, int size) {
        when(studentDao.findAll()).thenReturn(List.of(entity(1L, "John"), entity(2L, "David"), entity(3L, "Maria")));
        return service.getPage(page, size).stream().map(Student::getName).toList();
    }

    @Test
    void firstPageIsPageZero() {
        assertEquals(List.of("John", "David"), names(0, 2));
    }

    @Test
    void secondPageHasTheRest() {
        assertEquals(List.of( "Maria"), names(1, 2));
    }
}

