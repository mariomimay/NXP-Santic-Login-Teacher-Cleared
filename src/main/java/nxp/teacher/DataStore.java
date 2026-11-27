package nxp.teacher;

import java.util.List;

/**
 * Teacher data source - intentionally EMPTY.
 * The sample subjects / sections / students were removed so the teacher portal starts with no data.
 * Replace the three method bodies with database queries later; nothing else in the teacher code has to change.
 */
final class DataStore {
    private DataStore() {}

    /** Subjects assigned to the signed-in teacher for the given semester. */
    static List<Subject> subjects(Semester semester) {
        return List.of();   // TODO: SELECT from the database
    }

    /** Sections (blocks) enrolled in the given subject. */
    static List<Section> sections(Subject subject) {
        return List.of();   // TODO: SELECT from the database
    }

    /** Students enrolled in the given section. */
    static List<Student> students(Section section) {
        return List.of();   // TODO: SELECT from the database
    }
}
