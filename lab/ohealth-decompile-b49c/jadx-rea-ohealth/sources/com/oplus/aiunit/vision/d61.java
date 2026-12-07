package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0018\u0010\u0019\u0082\u0001\u0001\u000b¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/d61;", ExifInterface.GPS_DIRECTION_TRUE, "", "data", "", "currDeviceMac", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "e", "()Z", "Lcom/oplus/aiunit/vision/n6p;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/n6p;", "d", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "b", "Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class d61<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public T data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String currDeviceMac;

    public /* synthetic */ d61(Object obj, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str);
    }

    @NotNull
    public final n6p a() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.heytap.health.device.tab.bean.WearableDevice");
        return (n6p) this;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCurrDeviceMac() {
        return this.currDeviceMac;
    }

    public final T c() {
        return this.data;
    }

    public final boolean d() {
        return false;
    }

    public final boolean e() {
        return this instanceof n6p;
    }

    public final void f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currDeviceMac = str;
    }

    @NotNull
    public String toString() {
        return "{WearableDevice mac:" + d7b.a(this.currDeviceMac) + "}";
    }

    public d61(T t, String str) {
        this.data = t;
        this.currDeviceMac = str;
    }
}
