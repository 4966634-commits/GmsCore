package com.oplus.aiunit.vision;

import android.util.SparseIntArray;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\n\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/xx5;", "", "<init>", "()V", "", "c", "", "type", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "b", "I", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "Landroid/util/SparseIntArray;", "Landroid/util/SparseIntArray;", "()Landroid/util/SparseIntArray;", "setMSort", "(Landroid/util/SparseIntArray;)V", "mSort", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class xx5 {

    /* renamed from: b, reason: from kotlin metadata */
    public static int off;

    @NotNull
    public static final xx5 a = new xx5();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static SparseIntArray mSort = new SparseIntArray();
    public static final int d = 8;

    public final void a(int type) {
        SparseIntArray sparseIntArray = mSort;
        int i = off;
        off = i + 1;
        sparseIntArray.put(type, i);
    }

    @NotNull
    public final SparseIntArray b() {
        return mSort;
    }

    public final void c() {
        off = 0;
        mSort.clear();
    }
}
