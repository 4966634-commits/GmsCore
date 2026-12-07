package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\f\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/j75;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "d", "(I)V", "addedVersion", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "tableName", "", "Lcom/oplus/aiunit/vision/z5a;", "[Lcom/oplus/aiunit/vision/z5a;", "()[Lcom/oplus/aiunit/vision/z5a;", "e", "([Lcom/oplus/aiunit/vision/z5a;)V", "indices", "TapDatabase"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class j75 {

    /* renamed from: a, reason: from kotlin metadata */
    public int addedVersion;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String tableName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public z5a[] indices = new z5a[0];

    /* renamed from: a, reason: from getter */
    public final int getAddedVersion() {
        return this.addedVersion;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final z5a[] getIndices() {
        return this.indices;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getTableName() {
        return this.tableName;
    }

    public final void d(int i) {
        this.addedVersion = i;
    }

    public final void e(@NotNull z5a[] z5aVarArr) {
        Intrinsics.checkParameterIsNotNull(z5aVarArr, "<set-?>");
        this.indices = z5aVarArr;
    }

    public final void f(@Nullable String str) {
        this.tableName = str;
    }
}
