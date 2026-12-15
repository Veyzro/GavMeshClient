package com.gavmish;

public class CPSEngineTest {

    public static void main(String[] args) {

        CPSEngine engine = new CPSEngine();

        engine.registerLeftClick();
        engine.registerLeftClick();
        engine.registerLeftClick();

        engine.registerRightClick();
        engine.registerRightClick();

        boolean countPassed =
                engine.getLeftCPS() == 3 &&
                engine.getRightCPS() == 2;

        engine.reset();

        boolean resetPassed =
                engine.getLeftCPS() == 0 &&
                engine.getRightCPS() == 0;

        System.out.println("Count Test: " + countPassed);
        System.out.println("Reset Test: " + resetPassed);

        System.out.println(
            countPassed && resetPassed
                ? "CPS ENGINE TEST PASSED!"
                : "CPS ENGINE TEST FAILED!"
        );
    }
}
