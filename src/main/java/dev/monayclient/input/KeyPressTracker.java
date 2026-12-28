package dev.monayclient.input;

public interface KeyPressTracker {
   boolean isPhysicallyPressed();

   void syncPressedState();
}
