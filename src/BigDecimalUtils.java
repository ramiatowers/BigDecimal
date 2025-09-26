import java.math.BigDecimal;
import java.math.RoundingMode;

public final class BigDecimalUtils {
    private BigDecimalUtils() {}

    // 1) Rounded to the nearest hundredth, return double
    public static double roundToHundredth(BigDecimal value) {
        if (value == null) throw new IllegalArgumentException("value == null");
        BigDecimal scaled = value.setScale(2, RoundingMode.HALF_UP);
        return scaled.doubleValue();
    }

    // 2) Reverses the sign, rounds the number to the nearest tenth and returns double
    public static double flipSignAndRoundToTenth(BigDecimal value) {
        if (value == null) throw new IllegalArgumentException("value == null");
        BigDecimal flipped = value.negate().setScale(1, RoundingMode.HALF_UP);
        return flipped.doubleValue();
    }
}
