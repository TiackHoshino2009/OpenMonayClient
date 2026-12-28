package dev.monayclient.event;

import java.lang.reflect.Method;

record ListenerEntry(Object owner, Method method, int priority) {
}
