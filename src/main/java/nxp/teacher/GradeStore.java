package nxp.teacher;

import java.util.HashMap;
import java.util.Map;

/**
 * Entered scores, kept in memory only (nothing is read from or written to disk any more,
 * so the old ~/.teacher-system/grades.properties is ignored).
 * Replace load/save with database calls later.
 */
final class GradeStore {
    private final Map<String, String[]> data = new HashMap<>();

    static String key(Section section, Student student, Period period) {
        return section.subject().code() + "|" + section.code() + "|" + student.id() + "|" + period.name();
    }

    /** 10 raw strings (score,max x 5 components) or null when never saved. */
    String[] load(String key) {
        String[] v = data.get(key);
        return v == null ? null : v.clone();
    }

    void save(String key, String[] raw) {
        data.put(key, raw.clone());   // TODO: INSERT/UPDATE in the database
    }
}
