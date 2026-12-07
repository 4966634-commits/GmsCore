package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.mlkit.common.MlKitException;
import com.oplus.aiunit.vision.x6b;

/* loaded from: classes4.dex */
public abstract class w6b<T, S extends x6b> extends adc {
    @NonNull
    @WorkerThread
    public abstract T i(@NonNull S s) throws MlKitException;
}
