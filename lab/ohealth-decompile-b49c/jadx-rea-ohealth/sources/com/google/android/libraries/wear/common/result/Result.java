package com.google.android.libraries.wear.common.result;

import android.R;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0001\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 9*\u0006\b\u0000\u0010\u0001 \u0001*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00032\u00020\u0003:\u00029:B\u0013\b\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JO\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u001c0\u0019H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u001d\u0010\u001eJO\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001c0\u0019H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b!\u0010\u001eJv\u0010\"\u001a\u0002H#\"\u0004\b\u0002\u0010#2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H#0\u00192!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0004\u0012\u0002H#0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\u0014\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b$\u0010%JU\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u00028\u00010\u0000\"\u0004\b\u0002\u0010#2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H#0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b(\u0010\u001eJY\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H*0\u0000\"\b\b\u0002\u0010**\u00020\u00032!\u0010'\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H*0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b+\u0010\u001eJ_\u0010,\u001a\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u00020-0\u0000\"\u0004\b\u0002\u0010#\"\b\b\u0003\u0010\u0001*\u0002H#2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0004\u0012\u0002H#0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b.\u0010\u001eJu\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H*0\u0000\"\u0004\b\u0002\u0010#\"\b\b\u0003\u0010\u0001*\u0002H#\"\b\b\u0004\u0010**\u00020\u00032-\u0010'\u001a)\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H*0\u00000\u0019H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b0\u0010\u001eJ\u001a\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u000206HÖ\u0001¢\u0006\u0004\b7\u00108R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0003\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006;"}, d2 = {"Lcom/google/android/libraries/wear/common/result/Result;", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_EAST, "", "value", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getValue$annotations", "()V", "isSuccess", "", "isSuccess-impl", "(Ljava/lang/Object;)Z", "isFailure", "isFailure-impl", "getOrNull", "getOrNull-impl", "errorOrNull", "errorOrNull-impl", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "onSuccess", Constants.EXTRA_INTENT_ACTION, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "onSuccess-oBQ_aTA", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "onFailure", StravaActivity.ERROR, "onFailure-oBQ_aTA", "fold", "R", "fold-impl", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "map", "transform", "map-oBQ_aTA", "mapFailure", "RE", "mapFailure-oBQ_aTA", "recover", "", "recover-oBQ_aTA", "recoverResult", "recoverResult-oBQ_aTA", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "Companion", "Failure", "java.com.google.android.libraries.wear.common.result_result"}, k = 1, mv = {2, 1, 0}, xi = 48)
@PublicApi
@JvmInline
/* loaded from: classes4.dex */
public final class Result<T, E> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Object zza;

    @PublicApi
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0002\u0010\u0006\"\b\b\u0003\u0010\u0007*\u00020\u00012\u0006\u0010\b\u001a\u0002H\u0006H\u0087\b¢\u0006\u0002\u0010\tJ.\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00070\u0005j\b\u0012\u0004\u0012\u0002H\u0007`\u000b\"\b\b\u0002\u0010\u0007*\u00020\u0001H\u0087\b¢\u0006\u0002\u0010\fJ2\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0002\u0010\u0006\"\b\b\u0003\u0010\u0007*\u00020\u00012\u0006\u0010\u000e\u001a\u0002H\u0007H\u0087\b¢\u0006\u0002\u0010\tJ*\u0010\r\u001a\u0018\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\n0\u0005j\b\u0012\u0004\u0012\u0002H\u0006`\u000f\"\u0004\b\u0002\u0010\u0006H\u0087\b¢\u0006\u0002\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u0001\"\u0004\b\u0002\u0010\u00072\u0006\u0010\u000e\u001a\u0002H\u0007H\u0001¢\u0006\u0002\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/common/result/Result$Companion;", "", "<init>", "()V", "success", "Lcom/google/android/libraries/wear/common/result/Result;", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_EAST, "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "()Ljava/lang/Object;", "failure", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/common/result/FailureOr;", "createFailure", "java.com.google.android.libraries.wear.common.result_result"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        @PublishedApi
        public final <E> Object createFailure(E error) {
            return new zza(error);
        }

        @JvmStatic
        @JvmName(name = "failure")
        public final <T, E> Object failure(E error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return createFailure(error);
        }

        @JvmStatic
        @JvmName(name = "success")
        public final <T, E> Object success(T value) {
            return value;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JvmStatic
        @JvmName(name = "failure")
        public final <T> Object failure() {
            return createFailure(Unit.INSTANCE);
        }

        @JvmStatic
        @JvmName(name = "success")
        public final <E> Object success() {
            return Unit.INSTANCE;
        }
    }

    @PublishedApi
    private /* synthetic */ Result(Object obj) {
        this.zza = obj;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Result m4794boximpl(Object obj) {
        return new Result(obj);
    }

    @PublishedApi
    /* renamed from: constructor-impl, reason: not valid java name */
    public static <T, E> Object m4795constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m4796equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof Result) && Intrinsics.areEqual(obj, ((Result) obj2).getZza());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4797equalsimpl0(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* renamed from: errorOrNull-impl, reason: not valid java name */
    public static final E m4798errorOrNullimpl(Object obj) {
        if (!(obj instanceof zza)) {
            return null;
        }
        E e = (E) ((zza) obj).zza();
        Intrinsics.checkNotNull(e, "null cannot be cast to non-null type E of com.google.android.libraries.wear.common.result.Result");
        return e;
    }

    @JvmStatic
    @JvmName(name = "failure")
    public static final <T> Object failure() {
        return INSTANCE.failure();
    }

    /* renamed from: fold-impl, reason: not valid java name */
    public static final <R> R m4799foldimpl(Object obj, Function1<? super T, ? extends R> onSuccess, Function1<? super E, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        R.attr attrVar = (Object) m4798errorOrNullimpl(obj);
        return attrVar == null ? onSuccess.invoke(obj) : onFailure.invoke(attrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getOrNull-impl, reason: not valid java name */
    public static final T m4800getOrNullimpl(Object obj) {
        if (obj instanceof zza) {
            return null;
        }
        return obj;
    }

    @PublishedApi
    public static /* synthetic */ void getValue$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m4801hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m4802isFailureimpl(Object obj) {
        return obj instanceof zza;
    }

    /* renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m4803isSuccessimpl(Object obj) {
        return !(obj instanceof zza);
    }

    /* renamed from: map-oBQ_aTA, reason: not valid java name */
    public static final <R> Object m4804mapoBQ_aTA(Object obj, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return m4803isSuccessimpl(obj) ? transform.invoke(obj) : obj;
    }

    /* renamed from: mapFailure-oBQ_aTA, reason: not valid java name */
    public static final <RE> Object m4805mapFailureoBQ_aTA(Object obj, Function1<? super E, ? extends RE> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        R.attr attrVar = (Object) m4798errorOrNullimpl(obj);
        return attrVar == null ? obj : INSTANCE.createFailure(transform.invoke(attrVar));
    }

    /* renamed from: onFailure-oBQ_aTA, reason: not valid java name */
    public static final Object m4806onFailureoBQ_aTA(Object obj, Function1<? super E, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        R.attr attrVar = (Object) m4798errorOrNullimpl(obj);
        if (attrVar != null) {
            action.invoke(attrVar);
        }
        return obj;
    }

    /* renamed from: onSuccess-oBQ_aTA, reason: not valid java name */
    public static final Object m4807onSuccessoBQ_aTA(Object obj, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (m4803isSuccessimpl(obj)) {
            action.invoke(obj);
        }
        return obj;
    }

    /* renamed from: recover-oBQ_aTA, reason: not valid java name */
    public static final <R, T extends R> Object m4808recoveroBQ_aTA(Object obj, Function1<? super E, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        R.attr attrVar = (Object) m4798errorOrNullimpl(obj);
        return attrVar == null ? obj : transform.invoke(attrVar);
    }

    /* renamed from: recoverResult-oBQ_aTA, reason: not valid java name */
    public static final <R, T extends R, RE> Object m4809recoverResultoBQ_aTA(Object obj, Function1<? super E, ? extends Result<? extends R, ? extends RE>> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        R.attr attrVar = (Object) m4798errorOrNullimpl(obj);
        return attrVar == null ? obj : transform.invoke(attrVar).getZza();
    }

    @JvmStatic
    @JvmName(name = "success")
    public static final <E> Object success() {
        return INSTANCE.success();
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4810toStringimpl(Object obj) {
        if (obj instanceof zza) {
            return ((zza) obj).toString();
        }
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 9);
        sb.append("Success(");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return m4796equalsimpl(this.zza, obj);
    }

    public int hashCode() {
        return m4801hashCodeimpl(this.zza);
    }

    public String toString() {
        return m4810toStringimpl(this.zza);
    }

    /* renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ Object getZza() {
        return this.zza;
    }

    @JvmStatic
    @JvmName(name = "failure")
    public static final <T, E> Object failure(E e) {
        return INSTANCE.failure(e);
    }

    @JvmStatic
    @JvmName(name = "success")
    public static final <T, E> Object success(T t) {
        INSTANCE.success(t);
        return t;
    }
}
