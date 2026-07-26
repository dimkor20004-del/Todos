package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSearchWhenQueryMatchesSimpleTask() {
        Todos todos = new Todos();
        SimpleTask task = new SimpleTask(1, "Купить хлеб");
        todos.add(task);

        Task[] expected = {task};
        Task[] actual = todos.search("хлеб");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSearchWhenQueryMatchesEpic() {
        Todos todos = new Todos();
        String[] subtasks = {"Молоко", "Яйца"};
        Epic epic = new Epic(2, subtasks);
        todos.add(epic);

        Task[] expected = {epic};
        Task[] actual = todos.search("Яйца");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSearchWhenQueryMatchesMeeting() {
        Todos todos = new Todos();
        Meeting meeting = new Meeting(3, "Выкатка", "Проект", "Завтра");
        todos.add(meeting);

        Task[] expected = {meeting};
        Task[] actual = todos.search("Проект");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSearchWhenNoMatches() {
        Todos todos = new Todos();
        SimpleTask task = new SimpleTask(1, "Купить хлеб");
        todos.add(task);

        Task[] expected = {};
        Task[] actual = todos.search("Молоко");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSearchMultipleMatches() {
        Todos todos = new Todos();
        SimpleTask task1 = new SimpleTask(1, "Купить хлеб");
        Meeting meeting = new Meeting(2, "Купить молоко", "Проект", "Завтра");
        todos.add(task1);
        todos.add(meeting);

        Task[] expected = {task1, meeting};
        Task[] actual = todos.search("Купить");
        Assertions.assertArrayEquals(expected, actual);
    }
}