package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\u00020\t*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/os/Bundle;", "", "param", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "", "default", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Bundle;Ljava/lang/String;I)I", "", "d", "(Landroid/os/Bundle;Ljava/lang/String;J)J", "", "c", "(Landroid/os/Bundle;Ljava/lang/String;)[J", "Ljava/util/ArrayList;", "f", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/ArrayList;", "core-statistics_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class y32 {
    public static final int a(@NotNull Bundle getIntSafely, @Nullable String str, int i) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(getIntSafely, "$this$getIntSafely");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(getIntSafely.getInt(str, i)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        Integer numValueOf = Integer.valueOf(i);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = numValueOf;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }

    public static /* synthetic */ int b(Bundle bundle, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return a(bundle, str, i);
    }

    @Nullable
    public static final long[] c(@NotNull Bundle getLongArraySafely, @Nullable String str) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(getLongArraySafely, "$this$getLongArraySafely");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(getLongArraySafely.getLongArray(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (long[]) objM4889constructorimpl;
    }

    public static final long d(@NotNull Bundle getLongSafely, @Nullable String str, long j) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(getLongSafely, "$this$getLongSafely");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf(getLongSafely.getLong(str, j)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        Long lValueOf = Long.valueOf(j);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = lValueOf;
        }
        return ((Number) objM4889constructorimpl).longValue();
    }

    public static /* synthetic */ long e(Bundle bundle, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return d(bundle, str, j);
    }

    @Nullable
    public static final ArrayList<String> f(@NotNull Bundle getStringArrayListSafely, @Nullable String str) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(getStringArrayListSafely, "$this$getStringArrayListSafely");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(getStringArrayListSafely.getStringArrayList(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (ArrayList) objM4889constructorimpl;
    }

    @Nullable
    public static final String g(@NotNull Bundle getStringSafely, @Nullable String str) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(getStringSafely, "$this$getStringSafely");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(getStringSafely.getString(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (String) objM4889constructorimpl;
    }
}
