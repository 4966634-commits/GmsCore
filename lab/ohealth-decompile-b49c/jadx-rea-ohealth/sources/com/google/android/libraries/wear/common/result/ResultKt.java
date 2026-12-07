package com.google.android.libraries.wear.common.result;

import android.R;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000N\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\u0005*\u0002H\n\"\b\b\u0002\u0010\u0001*\u00020\u000b*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\u00022!\u0010\f\u001a\u001d\u0012\u0013\u0012\u0011H\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u0002H\n0\rH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0081\u0001\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00010\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0005\"\b\b\u0002\u0010\u0001*\u00020\u000b*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\u00022-\u0010\u0014\u001a)\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00010\u00020\rH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0016\u0010\u0012\u001a\u0081\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00180\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0005\"\n\b\u0002\u0010\u0018\u0018\u0001*\u00020\u0019\"\b\b\u0003\u0010\u0001*\u0002H\u0018*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\u00022!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u0002H\n0\rH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u001a\u0010\u0012\u001a\u0085\u0001\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00180\u0002\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\u0005*\u0002H\n\"\b\b\u0002\u0010\u0001*\u00020\u000b\"\n\b\u0003\u0010\u0018\u0018\u0001*\u00020\u0019*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\u00022!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u0011H\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u0002H\n0\rH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u001c\u0010\u0012\u001aj\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00180\u0002\"\b\b\u0000\u0010\u0005*\u00020\u000b\"\b\b\u0001\u0010\u0018*\u00020\u000b\"\b\b\u0002\u0010\u0001*\u0002H\u0018*\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\u0004\u0012\u0002H\u00010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001eH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u001f\u0010 \u001aV\u0010\u001d\u001a\u001c\u0012\u0004\u0012\u0002H\u0005\u0012\b\u0012\u00060\bj\u0002`\u00070\u0002j\b\u0012\u0004\u0012\u0002H\u0005`!\"\b\b\u0000\u0010\u0005*\u00020\u000b* \u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\b\u0012\u00060\bj\u0002`\u00070\u0002j\n\u0012\u0006\u0012\u0004\u0018\u0001H\u0005`!H\u0086\b¢\u0006\u0004\b\"\u0010#\u001a0\u0010$\u001a\u00020%\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0001*\u00020\u000b*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086\b¢\u0006\u0004\b&\u0010'*(\u0010\u0000\u001a\u0004\b\u0000\u0010\u0001\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u00022\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002*(\u0010\u0004\u001a\u0004\b\u0000\u0010\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00030\u0002*,\u0010\u0006\u001a\u0004\b\u0000\u0010\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002`\u00070\u00022\u0012\u0012\u0004\u0012\u0002H\u0005\u0012\b\u0012\u00060\bj\u0002`\u00070\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, d2 = {"SuccessOr", ExifInterface.LONGITUDE_EAST, "Lcom/google/android/libraries/wear/common/result/Result;", "", "FailureOr", ExifInterface.GPS_DIRECTION_TRUE, "ExceptionalResult", "Lkotlin/Exception;", "Ljava/lang/Exception;", "getOrElse", "R", "", "onFailure", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", StravaActivity.ERROR, "getOrElse-wJsIjiU", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "mapResult", "transform", "value", "mapResult-wJsIjiU", "mapCatching", "RE", "", "mapCatching-wJsIjiU", "recoverCatching", "recoverCatching-wJsIjiU", "failOnNull", "Lkotlin/Function0;", "failOnNull-wJsIjiU", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/google/android/libraries/wear/common/result/ExceptionalResult;", "failOnNull-YJowjSg", "(Ljava/lang/Object;)Ljava/lang/Object;", "toSuccessOrFailure", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "toSuccessOrFailure-YJowjSg", "(Ljava/lang/Object;)Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "java.com.google.android.libraries.wear.common.result_result"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ResultKt {
    /* renamed from: failOnNull-YJowjSg, reason: not valid java name */
    public static final <T> Object m4812failOnNullYJowjSg(Object obj) {
        return obj == null ? Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required.")) : obj;
    }

    /* renamed from: failOnNull-wJsIjiU, reason: not valid java name */
    public static final <T, RE, E extends RE> Object m4813failOnNullwJsIjiU(Object obj, Function0<? extends RE> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return obj == null ? Result.INSTANCE.createFailure(transform.invoke()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getOrElse-wJsIjiU, reason: not valid java name */
    public static final <R, T extends R, E> R m4814getOrElsewJsIjiU(Object obj, Function1<? super E, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        R.attr attrVar = (Object) Result.m4798errorOrNullimpl(obj);
        return attrVar == null ? obj : onFailure.invoke(attrVar);
    }

    /* renamed from: mapCatching-wJsIjiU, reason: not valid java name */
    public static final /* synthetic */ <R, T, RE extends Throwable, E extends RE> Object m4815mapCatchingwJsIjiU(Object obj, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        try {
            return Result.m4803isSuccessimpl(obj) ? transform.invoke(obj) : obj;
        } catch (Throwable th) {
            Intrinsics.reifiedOperationMarker(3, "RE");
            return Result.INSTANCE.createFailure(th);
        }
    }

    /* renamed from: mapResult-wJsIjiU, reason: not valid java name */
    public static final <R, T, E> Object m4816mapResultwJsIjiU(Object obj, Function1<? super T, ? extends Result<? extends R, ? extends E>> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return Result.m4803isSuccessimpl(obj) ? transform.invoke(obj).getZza() : obj;
    }

    /* renamed from: recoverCatching-wJsIjiU, reason: not valid java name */
    public static final /* synthetic */ <R, T extends R, E, RE extends Throwable> Object m4817recoverCatchingwJsIjiU(Object obj, Function1<? super E, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        try {
            R.attr attrVar = (Object) Result.m4798errorOrNullimpl(obj);
            return attrVar == null ? obj : transform.invoke(attrVar);
        } catch (Throwable th) {
            Intrinsics.reifiedOperationMarker(3, "RE");
            return Result.INSTANCE.createFailure(th);
        }
    }

    /* renamed from: toSuccessOrFailure-YJowjSg, reason: not valid java name */
    public static final <T, E> SuccessOrFailure m4818toSuccessOrFailureYJowjSg(Object obj) {
        return Result.m4803isSuccessimpl(obj) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }
}
