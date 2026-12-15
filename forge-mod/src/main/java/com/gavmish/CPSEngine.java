package com.gavmish;

import java.util.ArrayDeque;
import java.util.Deque;

public class CPSEngine {

    private final Deque<Long> leftClicks = new ArrayDeque<>();
    private final Deque<Long> rightClicks = new ArrayDeque<>();

    private static final long ONE_SECOND = 1000L;

    public synchronized void registerLeftClick() {
        leftClicks.addLast(System.currentTimeMillis());
        cleanup();
    }

    public synchronized void registerRightClick() {
        rightClicks.addLast(System.currentTimeMillis());
        cleanup();
    }

    private void cleanup() {
        long now = System.currentTimeMillis();

        while (!leftClicks.isEmpty() &&
                now - leftClicks.peekFirst() >= ONE_SECOND) {
            leftClicks.removeFirst();
        }

        while (!rightClicks.isEmpty() &&
                now - rightClicks.peekFirst() >= ONE_SECOND) {
            rightClicks.removeFirst();
        }
    }

    public synchronized int getLeftCPS() {
        cleanup();
        return leftClicks.size();
    }

    public synchronized int getRightCPS() {
        cleanup();
        return rightClicks.size();
    }

    public synchronized void reset() {
        leftClicks.clear();
        rightClicks.clear();
    }
}
