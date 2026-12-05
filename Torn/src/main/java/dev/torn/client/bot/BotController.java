package dev.torn.client.bot;

/**
 * Safe bot orchestration shell. It exposes explicit modes and lifecycle state;
 * game actions are deliberately delegated to separately reviewed mode adapters.
 */
public final class BotController {
    public enum Mode { CRYSTAL_PVP, SWORD_PVP, MACE, CART, DIASMP, SMP_FARMING }
    public enum State { STOPPED, STARTING, RUNNING, STOPPING, ERROR }
    private Mode mode = Mode.SMP_FARMING;
    private State state = State.STOPPED;
    private String detail = "Idle";

    public synchronized void selectMode(Mode mode) {
        if (state == State.RUNNING || state == State.STARTING) throw new IllegalStateException("Stop the bot before changing mode");
        this.mode = java.util.Objects.requireNonNull(mode);
    }
    public synchronized void start() {
        if (state != State.STOPPED) return;
        state = State.STARTING;
        // No autonomous action is issued until a concrete, permission-aware adapter is attached.
        detail = "Ready: " + mode.name().replace('_', ' ') + " (adapter not attached)";
        state = State.STOPPED;
    }
    public synchronized void stop() { state = State.STOPPED; detail = "Stopped"; }
    public synchronized Mode mode() { return mode; }
    public synchronized State state() { return state; }
    public synchronized String detail() { return detail; }
}
