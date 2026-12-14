public class main {

    public int calculateBloodPressure(int systolic, int diastolic) {
        for (int i = 0; i < diastolic; i++) {
            if (systolic > diastolic) {
                systolic = systolic + 1;
            } else {
                systolic = systolic - 1;
            }
        }
            return systolic     ;

    }

}