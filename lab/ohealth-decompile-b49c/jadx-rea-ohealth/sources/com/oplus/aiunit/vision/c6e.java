package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/c6e;", "", "<init>", "()V", "", "progress", "taskFlag", "e", "(II)I", "spec", "d", "(I)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "I", "c", "()I", "TASK_FLAG_NEXT", "TASK_FLAG_FAILE", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class c6e {

    @NotNull
    public static final c6e a = new c6e();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int TASK_FLAG_NEXT = 1073741824;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int TASK_FLAG_FAILE = Integer.MIN_VALUE;

    public final int a(int spec) {
        return 1073741823 & spec;
    }

    public final int b() {
        return TASK_FLAG_FAILE;
    }

    public final int c() {
        return TASK_FLAG_NEXT;
    }

    public final int d(int spec) {
        return (-1073741824) & spec;
    }

    public final int e(int progress, int taskFlag) {
        return (1073741823 & progress) | ((-1073741824) & taskFlag);
    }
}
