package com.google.android.material.appbar;

/**
 * Migrated to Java 23 by Java Migration Accelerator
 * Original location: Context.java
 * Package: com.google.android.material.appbar
 */


import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;

public class Context {
    public IBinder getActivityToken() {
        throw new UnsupportedOperationException("STUB");
    }
    public Intent registerReceiverAsUser(BroadcastReceiver receiver, UserHandle user,
                                         IntentFilter filter, String broadcastPermission, Handler scheduler) {
        throw new UnsupportedOperationException("STUB");
    }
}
