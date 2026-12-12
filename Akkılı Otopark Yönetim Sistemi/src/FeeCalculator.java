public class FeeCalculator {
    private static final int FREE_MINUTES = 15;

    public static int calculateFee(int type, long durationMinutes) {
        if (durationMinutes <= FREE_MINUTES) {
            return 0; 
        }
        int firstHour = (type == 1) ? 60 : 30;
        int extraHour = (type == 1) ? 25 : 15;

        if (durationMinutes <= 60) {
            return firstHour;
        }
        long extraHours = (long) Math.ceil((durationMinutes - 60) / 60.0);
        return (int) (firstHour + extraHours * extraHour);
    }
}