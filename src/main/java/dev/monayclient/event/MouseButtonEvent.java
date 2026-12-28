package dev.monayclient.event;

public record MouseButtonEvent(long window, int button, int action, int modifiers) {
}
