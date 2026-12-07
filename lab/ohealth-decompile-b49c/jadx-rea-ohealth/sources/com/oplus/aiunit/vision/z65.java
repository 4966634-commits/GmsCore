package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0004\b\r\u0010\u000fB3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R!\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/z65;", "", "", "dbName", "", "dbVersion", "", "Ljava/lang/Class;", "dbTableClasses", "", "mainIOCheck", "Lcom/oplus/aiunit/vision/vi6;", "mDowngradeCallback", "<init>", "(Ljava/lang/String;I[Ljava/lang/Class;ZLcom/oplus/aiunit/vision/vi6;)V", "(Ljava/lang/String;I[Ljava/lang/Class;)V", "(Ljava/lang/String;I[Ljava/lang/Class;Lcom/oplus/aiunit/vision/vi6;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "I", "c", "()I", "[Ljava/lang/Class;", "()[Ljava/lang/Class;", "d", "Z", "e", "()Z", "Lcom/oplus/aiunit/vision/vi6;", "()Lcom/oplus/aiunit/vision/vi6;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class z65 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String dbName;

    /* renamed from: b, reason: from kotlin metadata */
    public final int dbVersion;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Class<?>[] dbTableClasses;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean mainIOCheck;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final vi6 mDowngradeCallback;

    public z65(@NotNull String dbName, int i, @NotNull Class<?>[] dbTableClasses, boolean z, @NotNull vi6 mDowngradeCallback) {
        Intrinsics.checkParameterIsNotNull(dbName, "dbName");
        Intrinsics.checkParameterIsNotNull(dbTableClasses, "dbTableClasses");
        Intrinsics.checkParameterIsNotNull(mDowngradeCallback, "mDowngradeCallback");
        this.mainIOCheck = z;
        this.dbTableClasses = dbTableClasses;
        this.dbName = dbName;
        this.dbVersion = i;
        this.mDowngradeCallback = mDowngradeCallback;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDbName() {
        return this.dbName;
    }

    @NotNull
    public final Class<?>[] b() {
        return this.dbTableClasses;
    }

    /* renamed from: c, reason: from getter */
    public final int getDbVersion() {
        return this.dbVersion;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final vi6 getMDowngradeCallback() {
        return this.mDowngradeCallback;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getMainIOCheck() {
        return this.mainIOCheck;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z65(@NotNull String dbName, int i, @NotNull Class<?>[] dbTableClasses) {
        this(dbName, i, dbTableClasses, false, new vi6());
        Intrinsics.checkParameterIsNotNull(dbName, "dbName");
        Intrinsics.checkParameterIsNotNull(dbTableClasses, "dbTableClasses");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z65(@NotNull String dbName, int i, @NotNull Class<?>[] dbTableClasses, @NotNull vi6 mDowngradeCallback) {
        this(dbName, i, dbTableClasses, false, mDowngradeCallback);
        Intrinsics.checkParameterIsNotNull(dbName, "dbName");
        Intrinsics.checkParameterIsNotNull(dbTableClasses, "dbTableClasses");
        Intrinsics.checkParameterIsNotNull(mDowngradeCallback, "mDowngradeCallback");
    }
}
