package com.google.android.libraries.wear.common.result;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0004J\u001a\u0010\t\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0086\fø\u0001\u0000J\u0011\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0004J\u001a\u0010\r\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0086\fø\u0001\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bj\u0002\b\u0004j\u0002\b\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAILURE", "isSuccess", "", "()Z", "and", Vo2MaxRecord.MeasurementMethod.OTHER, "lazyOther", "Lkotlin/Function0;", "or", "java.com.google.android.libraries.wear.common.result_result"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SuccessOrFailure {
    public static final SuccessOrFailure FAILURE;
    public static final SuccessOrFailure SUCCESS;
    private static final /* synthetic */ SuccessOrFailure[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        SuccessOrFailure successOrFailure = new SuccessOrFailure("SUCCESS", 0);
        SUCCESS = successOrFailure;
        SuccessOrFailure successOrFailure2 = new SuccessOrFailure("FAILURE", 1);
        FAILURE = successOrFailure2;
        SuccessOrFailure[] successOrFailureArr = {successOrFailure, successOrFailure2};
        zza = successOrFailureArr;
        zzb = EnumEntriesKt.enumEntries(successOrFailureArr);
    }

    private SuccessOrFailure(String str, int i) {
    }

    public static EnumEntries<SuccessOrFailure> getEntries() {
        return zzb;
    }

    public static SuccessOrFailure valueOf(String str) {
        return (SuccessOrFailure) Enum.valueOf(SuccessOrFailure.class, str);
    }

    public static SuccessOrFailure[] values() {
        return (SuccessOrFailure[]) zza.clone();
    }

    public final SuccessOrFailure and(SuccessOrFailure other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this == SUCCESS ? other : FAILURE;
    }

    public final boolean isSuccess() {
        return this == SUCCESS;
    }

    public final SuccessOrFailure or(SuccessOrFailure other) {
        Intrinsics.checkNotNullParameter(other, "other");
        SuccessOrFailure successOrFailure = SUCCESS;
        return this == successOrFailure ? successOrFailure : other;
    }

    public final SuccessOrFailure and(Function0<? extends SuccessOrFailure> lazyOther) {
        Intrinsics.checkNotNullParameter(lazyOther, "lazyOther");
        return this == SUCCESS ? lazyOther.invoke() : FAILURE;
    }

    public final SuccessOrFailure or(Function0<? extends SuccessOrFailure> lazyOther) {
        Intrinsics.checkNotNullParameter(lazyOther, "lazyOther");
        SuccessOrFailure successOrFailure = SUCCESS;
        return this == successOrFailure ? successOrFailure : lazyOther.invoke();
    }
}
