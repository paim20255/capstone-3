package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Category;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private TestEntityManager entityManager;


    @Test
    public void findByName() {
        Category firstCategory = new Category(1,"Console Games", "Latest games for PlayStation, Xbox, and Nintendo platforms.");
        categoryRepository.save(firstCategory);

        entityManager.flush();
        entityManager.clear();

        Category categoryName = this.categoryRepository.findByName("Console Games").get(0);
        String actual = categoryName.getDescription();
        String expected = "Latest games for PlayStation, Xbox, and Nintendo platforms.";
        assertEquals(expected, actual);

    }

}