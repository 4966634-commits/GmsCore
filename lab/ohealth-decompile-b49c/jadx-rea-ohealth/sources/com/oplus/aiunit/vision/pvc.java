package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/pvc;", "", "<init>", "()V", "Landroid/os/Looper;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroid/os/Looper;", "b", "Landroid/os/Looper;", "sLooper", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class pvc {

    @NotNull
    public static final pvc a = new pvc();

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile Looper sLooper;

    @NotNull
    public final Looper a() {
        Looper looper;
        Looper looper2 = sLooper;
        if (looper2 == null) {
            synchronized (pvc.class) {
                HandlerThread handlerThread = new HandlerThread("non-block");
                handlerThread.start();
                looper = handlerThread.getLooper();
                Unit unit = Unit.INSTANCE;
            }
            looper2 = looper;
        }
        Intrinsics.checkNotNull(looper2);
        return looper2;
    }
}
