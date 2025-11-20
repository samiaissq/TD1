package EX10;

public class Main {
    public static void main(String[] args) {

        System.out.println(MathUtil.clamp(5, 1, 10));    // 5 (dans l’intervalle)
        System.out.println(MathUtil.clamp(-3, 0, 8));    // 0 (inférieur au min)
        System.out.println(MathUtil.clamp(15, 0, 12));   // 12 (supérieur au max)
        System.out.println(MathUtil.clamp(0, 0, 10));    // 0 (à la limite min)
        System.out.println(MathUtil.clamp(10, 0, 10));   // 10 (à la limite max)
    }
}

