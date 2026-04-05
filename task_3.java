package ru.yandex.praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class task_3 {
    
    private final int age;
    private final boolean result;

    public task_3(int age, boolean result) {
        this.age = age;
        this.result = result;
    }

    @Parameters
    public static Collection<Object[]> getTextData() {
        return Arrays.asList(new Object[][] {
            {18, true},
            {21, true},
            {17, false},
            {22, true}
        });
    }

    @Test
    public void checkIsAdultWhenAgeThenResult() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(age);
        assertEquals("Проверка возраста " + age + " лет: пользователь должен быть " + 
                    (result ? "совершеннолетним" : "несовершеннолетним"), 
                    result, isAdult);
    }
}
