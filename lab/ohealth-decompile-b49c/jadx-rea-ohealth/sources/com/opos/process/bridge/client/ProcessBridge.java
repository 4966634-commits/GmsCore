package com.opos.process.bridge.client;

import com.oplus.aiunit.vision.fb6;

/* loaded from: classes12.dex */
public class ProcessBridge {
    private static final ProcessBridge ourInstance = new ProcessBridge();

    private ProcessBridge() {
    }

    public static ProcessBridge getInstance() {
        return ourInstance;
    }

    public void init() {
        fb6.b().c();
    }
}
