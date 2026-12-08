
package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of Person instances.
 *
 * Task 1: Collection and counting methods.
 * Task 2: Sorting methods.
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    // Task 1: Add person if non-null
    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    // Task 1: Remove person and return result
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    // Return an unmodifiable list
    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    // Task 1: Count total people
    public int countPeople() {
        return people.size();
    }

    // Task 1: Count males
    public int countMales() {
        int count = 0;

        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }

        return count;
    }

    // Task 1: Count females
    public int countFemales() {
        return countPeople() - countMales();
    }

    // Task 2: Sorting by age
    public void sortOnAge() {
        // TODO: Complete in Issue #2
    }

    // Task 2: Sorting by height
    public void sortOnHeight() {
        // TODO: Complete in Issue #2
    }

    // Task 2: Sorting by gender
    public void sortOnGender() {
        // TODO: Complete in Issue #2
    }

    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        buffer.append("People in census\n----------------\n");

        for (Person person : people) {
            buffer.append(person).append("\n");
        }

        buffer.append("----------------\n");
        return buffer.toString();
    }
}
