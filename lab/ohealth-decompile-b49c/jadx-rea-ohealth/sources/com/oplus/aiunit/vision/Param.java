package com.oplus.aiunit.vision;

import android.animation.TimeInterpolator;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/n7e;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "name", "defaultValue", "Landroid/animation/TimeInterpolator;", "interpolator", "", "duration", "startDelay", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Landroid/animation/TimeInterpolator;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "setName", "(Ljava/lang/String;)V", "Ljava/lang/Object;", "()Ljava/lang/Object;", "setDefaultValue", "(Ljava/lang/Object;)V", "c", "Landroid/animation/TimeInterpolator;", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "d", "J", "getDuration", "()J", "e", "getStartDelay", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.n7e, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class Param<T> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public T defaultValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public TimeInterpolator interpolator;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long duration;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long startDelay;

    public Param(@NotNull String name, T t, @NotNull TimeInterpolator interpolator, long j, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.name = name;
        this.defaultValue = t;
        this.interpolator = interpolator;
        this.duration = j;
        this.startDelay = j2;
    }

    public final T a() {
        return this.defaultValue;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Param)) {
            return false;
        }
        Param param = (Param) other;
        return Intrinsics.areEqual(this.name, param.name) && Intrinsics.areEqual(this.defaultValue, param.defaultValue) && Intrinsics.areEqual(this.interpolator, param.interpolator) && this.duration == param.duration && this.startDelay == param.startDelay;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        T t = this.defaultValue;
        return ((((((iHashCode + (t == null ? 0 : t.hashCode())) * 31) + this.interpolator.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + Long.hashCode(this.startDelay);
    }

    @NotNull
    public String toString() {
        return "Param(name=" + this.name + ", defaultValue=" + this.defaultValue + ", interpolator=" + this.interpolator + ", duration=" + this.duration + ", startDelay=" + this.startDelay + ")";
    }

    public /* synthetic */ Param(String str, Object obj, TimeInterpolator timeInterpolator, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, obj, timeInterpolator, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? 0L : j2);
    }
}
