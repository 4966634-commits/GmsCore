package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public abstract class h27 {
    @SuppressLint({"ThreadPoolCreation"})
    public static Executor a() {
        return new voh(Executors.newSingleThreadExecutor());
    }
}
