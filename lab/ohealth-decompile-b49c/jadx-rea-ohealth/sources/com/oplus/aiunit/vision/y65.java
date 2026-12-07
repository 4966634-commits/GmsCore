package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b!\u0010\u0010¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/y65;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "f", "(I)V", "addedVersion", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "columnName", "Ljava/lang/Class;", "c", "Ljava/lang/Class;", "()Ljava/lang/Class;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Class;)V", "columnType", "", "d", "Z", "e", "()Z", "j", "(Z)V", "isUnique", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "defaultValue", "TapDatabase"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class y65 {

    /* renamed from: a, reason: from kotlin metadata */
    public int addedVersion = 1;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String columnName;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Class<?> columnType;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isUnique;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public String defaultValue;

    /* renamed from: a, reason: from getter */
    public final int getAddedVersion() {
        return this.addedVersion;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getColumnName() {
        return this.columnName;
    }

    @Nullable
    public final Class<?> c() {
        return this.columnType;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsUnique() {
        return this.isUnique;
    }

    public final void f(int i) {
        this.addedVersion = i;
    }

    public final void g(@Nullable String str) {
        this.columnName = str;
    }

    public final void h(@Nullable Class<?> cls) {
        this.columnType = cls;
    }

    public final void i(@Nullable String str) {
        this.defaultValue = str;
    }

    public final void j(boolean z) {
        this.isUnique = z;
    }
}
