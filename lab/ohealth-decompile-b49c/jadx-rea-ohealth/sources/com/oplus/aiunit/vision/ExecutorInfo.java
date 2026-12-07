package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/n27;", "", "Lcom/oplus/aiunit/vision/ks9;", "executor", "", "uiThread", "<init>", "(Lcom/oplus/aiunit/vision/ks9;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ks9;", "()Lcom/oplus/aiunit/vision/ks9;", "b", "Z", "()Z", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.n27, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ExecutorInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ks9 executor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean uiThread;

    public ExecutorInfo(@NotNull ks9 executor, boolean z) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.executor = executor;
        this.uiThread = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ks9 getExecutor() {
        return this.executor;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getUiThread() {
        return this.uiThread;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExecutorInfo)) {
            return false;
        }
        ExecutorInfo executorInfo = (ExecutorInfo) other;
        return Intrinsics.areEqual(this.executor, executorInfo.executor) && this.uiThread == executorInfo.uiThread;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.executor.hashCode() * 31;
        boolean z = this.uiThread;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    @NotNull
    public String toString() {
        return "ExecutorInfo(executor=" + this.executor + ", uiThread=" + this.uiThread + ')';
    }
}
