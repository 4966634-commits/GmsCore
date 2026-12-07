package com.google.android.libraries.wear.protogen.manager;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 .*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001.B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJR\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0001\u0010\u00132!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u0002H\u00130\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00130\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0019H\u0007¢\u0006\u0002\u0010\u001bJD\u0010\u001c\u001a\u0002H\u0013\"\u0004\b\u0001\u0010\u00132!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u0002H\u00130\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0019H\u0007¢\u0006\u0002\u0010\u001fJF\u0010 \u001a\u0002H\u0013\"\u0004\b\u0001\u0010\u00132#\u0010!\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u0002H\u00130\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0019H\u0007¢\u0006\u0002\u0010\u001fJ;\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0000\"\b\b\u0001\u0010\u0013*\u00020\u00022#\u0010$\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00130\u0015J?\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0000\"\b\b\u0001\u0010\u0013*\u00020\u00022'\u0010$\u001a#\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00130\u00000\u0015J1\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002!\u0010&\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020'0\u0015H\u0007J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0019H\u0007J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0019H\u0007J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0019H\u0007J\u0013\u0010(\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020-H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u0006/"}, d2 = {"Lcom/google/android/libraries/wear/protogen/manager/SettingResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "writer", "Lcom/google/android/libraries/wear/protogen/manager/SettingWriter;", "isError", "", "value", "<init>", "(Lcom/google/android/libraries/wear/protogen/manager/SettingWriter;ZLjava/lang/Object;)V", "(Ljava/lang/Object;Lcom/google/android/libraries/wear/protogen/manager/SettingWriter;)V", "getWriter", "()Lcom/google/android/libraries/wear/protogen/manager/SettingWriter;", "()Z", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isAbsent", "fold", "R", "onSet", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onUnset", "Lkotlin/Function0;", "onError", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "foldPresence", "onPresent", "onAbsent", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "foldSuccess", "onSuccess", "onFailure", "map", "mapper", "mapResult", Constants.EXTRA_INTENT_ACTION, "", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "Companion", "java.com.google.android.libraries.wear.protogen.manager_settingmanager"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SettingResult<T> {
    private static final SettingResult ABSENT_RESULT;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SettingResult ERROR_RESULT;
    private final boolean isError;
    private final T value;
    private final zze writer;

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005\"\u0004\b\u0001\u0010\tH\u0007J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005\"\u0004\b\u0001\u0010\tH\u0007J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005\"\b\b\u0001\u0010\t*\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u0002H\tH\u0007¢\u0006\u0002\u0010\u000fJ/\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005\"\b\b\u0001\u0010\t*\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u0001H\tH\u0007¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/protogen/manager/SettingResult$Companion;", "", "<init>", "()V", "ABSENT_RESULT", "Lcom/google/android/libraries/wear/protogen/manager/SettingResult;", "", "ERROR_RESULT", "absent", ExifInterface.GPS_DIRECTION_TRUE, StravaActivity.ERROR, "present", "writer", "Lcom/google/android/libraries/wear/protogen/manager/SettingWriter;", "value", "(Lcom/google/android/libraries/wear/protogen/manager/SettingWriter;Ljava/lang/Object;)Lcom/google/android/libraries/wear/protogen/manager/SettingResult;", "of", "java.com.google.android.libraries.wear.protogen.manager_settingmanager"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final <T> SettingResult<T> absent() {
            return SettingResult.ABSENT_RESULT;
        }

        @JvmStatic
        public final <T> SettingResult<T> error() {
            return SettingResult.ERROR_RESULT;
        }

        @JvmStatic
        public final <T> SettingResult<T> of(zze writer, T t) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            return t == null ? absent() : present(writer, t);
        }

        @JvmStatic
        public final <T> SettingResult<T> present(zze writer, T value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            return new SettingResult<>(writer, false, value, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        zze zzeVar = zze.zza;
        ABSENT_RESULT = new SettingResult(zzeVar, false, null);
        ERROR_RESULT = new SettingResult(zzeVar, true, null);
    }

    private SettingResult(zze zzeVar, boolean z, T t) {
        this.writer = zzeVar;
        this.isError = z;
        this.value = t;
    }

    @JvmStatic
    public static final <T> SettingResult<T> absent() {
        return INSTANCE.absent();
    }

    @JvmStatic
    public static final <T> SettingResult<T> error() {
        return INSTANCE.error();
    }

    @JvmStatic
    public static final <T> SettingResult<T> of(zze zzeVar, T t) {
        return INSTANCE.of(zzeVar, t);
    }

    @JvmStatic
    public static final <T> SettingResult<T> present(zze zzeVar, T t) {
        return INSTANCE.present(zzeVar, t);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingResult)) {
            return false;
        }
        SettingResult settingResult = (SettingResult) other;
        if (this.isError == settingResult.isError && this.writer == settingResult.writer) {
            return Intrinsics.areEqual(this.value, settingResult.value);
        }
        return false;
    }

    @Keep
    public final <R> R fold(Function1<? super T, ? extends R> onSet, Function0<? extends R> onUnset, Function0<? extends R> onError) {
        Intrinsics.checkNotNullParameter(onSet, "onSet");
        Intrinsics.checkNotNullParameter(onUnset, "onUnset");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (this.isError) {
            return onError.invoke();
        }
        T t = this.value;
        return t == null ? onUnset.invoke() : onSet.invoke(t);
    }

    @Keep
    public final <R> R foldPresence(Function1<? super T, ? extends R> onPresent, Function0<? extends R> onAbsent) {
        Intrinsics.checkNotNullParameter(onPresent, "onPresent");
        Intrinsics.checkNotNullParameter(onAbsent, "onAbsent");
        T t = this.value;
        return t == null ? onAbsent.invoke() : onPresent.invoke(t);
    }

    @Keep
    public final <R> R foldSuccess(Function1<? super T, ? extends R> onSuccess, Function0<? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        return this.isError ? onFailure.invoke() : onSuccess.invoke(this.value);
    }

    public final T getValue() {
        return this.value;
    }

    public final zze getWriter() {
        return this.writer;
    }

    public int hashCode() {
        T t = this.value;
        return ((((t != null ? t.hashCode() : 0) * 31) + Boolean.hashCode(this.isError)) * 31) + this.writer.hashCode();
    }

    public final boolean isAbsent() {
        return this.value == null;
    }

    /* renamed from: isError, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    public final <R> SettingResult<R> map(Function1<? super T, ? extends R> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        if (this.isError) {
            return INSTANCE.error();
        }
        T t = this.value;
        if (t == null) {
            return INSTANCE.absent();
        }
        return INSTANCE.of(this.writer, mapper.invoke(t));
    }

    public final <R> SettingResult<R> mapResult(Function1<? super T, ? extends SettingResult<? extends R>> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        if (this.isError) {
            return INSTANCE.error();
        }
        T t = this.value;
        return t == null ? INSTANCE.absent() : mapper.invoke(t);
    }

    @Keep
    public final SettingResult<T> onAbsent(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (isAbsent()) {
            action.invoke();
        }
        return this;
    }

    @Keep
    public final SettingResult<T> onError(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.isError) {
            action.invoke();
        }
        return this;
    }

    @Keep
    public final SettingResult<T> onPresent(Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        T t = this.value;
        if (t != null) {
            action.invoke(t);
        }
        return this;
    }

    @Keep
    public final SettingResult<T> onUnset(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!this.isError && this.value == null) {
            action.invoke();
        }
        return this;
    }

    public String toString() {
        if (this.isError) {
            return "SettingResult::ERROR";
        }
        if (isAbsent()) {
            return "SettingResult::ABSENT";
        }
        zze zzeVar = this.writer;
        T t = this.value;
        StringBuilder sb = new StringBuilder(String.valueOf(zzeVar).length() + 16 + String.valueOf(t).length() + 1);
        sb.append("SettingResult(");
        sb.append(zzeVar);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(t);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ SettingResult(zze zzeVar, boolean z, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(zzeVar, z, obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use SettingResult.present(writer, value), SettingResult.absent(), SettingResult.error(), or SettingResult.of(writer, value).")
    @VisibleForTesting(otherwise = 2)
    public SettingResult(T t, zze writer) {
        this(t == null ? zze.zza : writer, false, t);
        Intrinsics.checkNotNullParameter(writer, "writer");
    }
}
