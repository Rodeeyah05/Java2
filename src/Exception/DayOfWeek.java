package Exception;

public enum DayOfWeek {
    SUNDAY(1), MONDAY(2), TUESDAY(3), WEDNESDAY(4),THURSDAY(5), FRIDAY(6), SATURDAY(7);

    final int IndexOfWeek;

    DayOfWeek(int IndexOfWeek) {
        this.IndexOfWeek = IndexOfWeek;
    }
    public int getWeekday() {
        return IndexOfWeek;
    }
}
