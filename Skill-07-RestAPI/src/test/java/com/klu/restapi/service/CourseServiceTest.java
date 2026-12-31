package com.klu.restapi.service;

import com.klu.restapi.entity.Course;
import com.klu.restapi.repository.CourseRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseServiceTest {
    private final CourseRepository repository = mock(CourseRepository.class);
    private final CourseService service = new CourseService(repository);

    @Test
    void unknownCourseDoesNotCreateARecord() {
        when(repository.findById(8L)).thenReturn(Optional.empty());
        assertNull(service.updateCourse(8L, new Course()));
        verify(repository, never()).save(any());
    }

    @Test
    void updateKeepsTheOriginalId() {
        var record = new Course(8L, "Java", "4 weeks", 10.0);
        when(repository.findById(8L)).thenReturn(Optional.of(record));
        service.updateCourse(8L, new Course(9L, "Spring", "5 weeks", 20.0));
        verify(repository).save(record);
        assertEquals(8L, record.getCourseId());
        assertEquals("Spring", record.getTitle());
        assertEquals("5 weeks", record.getDuration());
        assertEquals(20.0, record.getFee());
    }
}
