package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TasksTest {

    // ===== SimpleTask =====

    @Test
    public void testSimpleTaskMatchesTrue() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");
        assertTrue(task.matches("Позвонить"));
    }

    @Test
    public void testSimpleTaskMatchesFalse() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");
        assertFalse(task.matches("Написать"));
    }

    // ===== Epic =====

    @Test
    public void testEpicMatchesTrue() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(2, subtasks);
        assertTrue(epic.matches("Яйца"));
    }

    @Test
    public void testEpicMatchesFalse() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(2, subtasks);
        assertFalse(epic.matches("Масло"));
    }

    // ===== Meeting =====

    @Test
    public void testMeetingMatchesTopicTrue() {
        Meeting meeting = new Meeting(3, "Выкатка", "Приложение", "Во вторник");
        assertTrue(meeting.matches("Выкатка"));
    }

    @Test
    public void testMeetingMatchesProjectTrue() {
        Meeting meeting = new Meeting(3, "Выкатка", "Приложение", "Во вторник");
        assertTrue(meeting.matches("Приложение"));
    }

    @Test
    public void testMeetingMatchesFalse() {
        Meeting meeting = new Meeting(3, "Выкатка", "Приложение", "Во вторник");
        assertFalse(meeting.matches("Среда"));
    }
}