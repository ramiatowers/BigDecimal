import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // BigDecimal ops
        System.out.println(BigDecimalUtils.roundToHundredth(new BigDecimal("4.2545"))); // 4.25
        System.out.println(BigDecimalUtils.flipSignAndRoundToTenth(new BigDecimal("1.2345"))); // -1.2
        System.out.println(BigDecimalUtils.flipSignAndRoundToTenth(new BigDecimal("-45.67"))); // 45.7

        // IntArrayList
        IntList a = new IntArrayList();
        for (int i = 0; i < 16; i++) a.add(i * 10); // forzar resize 10 -> 15
        System.out.println("IntArrayList size=" + a.size() + ", get(10)=" + a.get(10));

        // IntVector
        IntList v = new IntVector();
        for (int i = 0; i < 25; i++) v.add(i * 5); // forzar resize 20 -> 40
        System.out.println("IntVector size=" + v.size() + ", get(22)=" + v.get(22));
    }
}
