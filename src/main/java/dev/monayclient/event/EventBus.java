package dev.monayclient.event;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public final class EventBus<T> {
   public static final int field_1 = 0;
   public static final int field_2 = 1;
   public static final int field_3 = 2;
   public static final int field_4 = 3;
   public static final int field_5 = 4;
   private final CopyOnWriteArrayList<Consumer<T>> field_6 = new CopyOnWriteArrayList<>();
   private final CopyOnWriteArrayList<ListenerEntry> field_7 = new CopyOnWriteArrayList<>();

   public void register(Consumer<T> var1) {
      this.field_6.addIfAbsent(var1);
   }

   public void unregister(Consumer<T> var1) {
      this.field_6.remove(var1);
   }

   public synchronized void register(Object var1) {
      if (!this.field_7.stream().anyMatch(var1x -> var1x.owner() == var1)) {
         ArrayList var2 = new ArrayList();

         for (Class var3 = var1.getClass(); var3 != null; var3 = var3.getSuperclass()) {
            for (Method var7 : var3.getDeclaredMethods()) {
               EventHandler var8 = var7.getAnnotation(EventHandler.class);
               if (var8 != null) {
                  if (var7.getParameterCount() != 1 || var7.getReturnType() != void.class || Modifier.isStatic(var7.getModifiers())) {
                     throw new IllegalArgumentException("Invalid subscriber: " + var7);
                  }

                  if (!var7.trySetAccessible()) {
                     throw new IllegalArgumentException("Inaccessible subscriber: " + var7);
                  }

                  var2.add(new ListenerEntry(var1, var7, var8.priority()));
               }
            }
         }

         this.field_7.addAll(var2);
         this.field_7.sort(Comparator.comparingInt(ListenerEntry::priority));
      }
   }

   public synchronized void unregister(Object var1) {
      this.field_7.removeIf(var1x -> var1x.owner() == var1);
   }

   public void clear() {
      this.field_6.clear();
      this.field_7.clear();
   }

   public void dispatch(T var1) {
      Objects.requireNonNull(var1);

      for (ListenerEntry var3 : this.field_7) {
         if (var3.method().getParameterTypes()[0].isInstance(var1)) {
            try {
               var3.method().invoke(var3.owner(), var1);
            } catch (ReflectiveOperationException var5) {
               System.err.println("Subscriber failed: " + var3.method());
               var5.printStackTrace();
            }
         }
      }

      for (Consumer var7 : this.field_6) {
         var7.accept(var1);
      }
   }
}
