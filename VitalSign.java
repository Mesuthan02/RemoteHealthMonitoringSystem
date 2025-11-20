/**
 * Represents a single vital sign measurement such as heart rate, blood pressure,
 * or temperature. Each VitalSign object stores the measurement type, its value,
 * and the corresponding unit. The class also provides simple threshold-based
 * logic to determine whether the given value is abnormal.
 */
public class VitalSign {

    private String type;   
    private double value;
    private String unit;   

    public VitalSign(String type, double value, String unit) {
        this.type = type;
        this.value = value;
        this.unit = unit;
    }

    public boolean isAbnormal() {
        if (type.equalsIgnoreCase("heart_rate")) {
            return value < 50 || value > 110;
        } else if (type.equalsIgnoreCase("blood_pressure_systolic")) {
            return value > 140;
        } else if (type.equalsIgnoreCase("temperature")) {
            return value > 37.8;
        }
        return false;
    }

    public String getType() {
        return type;
    }

    public double getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }
}
