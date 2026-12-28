package dev.monayclient.event;

public record KeyEvent(long window, int key, int scanCode, int action, int modifiers) {
}
