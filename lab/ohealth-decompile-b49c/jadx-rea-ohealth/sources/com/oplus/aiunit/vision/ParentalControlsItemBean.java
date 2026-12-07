package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/k8e;", "", "", "appName", "packageName", "", XmlReader.VALUE_ENABLE, "available", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/oplus/aiunit/vision/k8e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "f", "Z", "e", "()Z", "g", "(Z)V", "d", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.k8e, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ParentalControlsItemBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public boolean enable;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean available;

    public ParentalControlsItemBean() {
        this(null, null, false, false, 15, null);
    }

    public static /* synthetic */ ParentalControlsItemBean b(ParentalControlsItemBean parentalControlsItemBean, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parentalControlsItemBean.appName;
        }
        if ((i & 2) != 0) {
            str2 = parentalControlsItemBean.packageName;
        }
        if ((i & 4) != 0) {
            z = parentalControlsItemBean.enable;
        }
        if ((i & 8) != 0) {
            z2 = parentalControlsItemBean.available;
        }
        return parentalControlsItemBean.a(str, str2, z, z2);
    }

    @NotNull
    public final ParentalControlsItemBean a(@NotNull String appName, @NotNull String packageName, boolean enable, boolean available) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new ParentalControlsItemBean(appName, packageName, enable, available);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentalControlsItemBean)) {
            return false;
        }
        ParentalControlsItemBean parentalControlsItemBean = (ParentalControlsItemBean) other;
        return Intrinsics.areEqual(this.appName, parentalControlsItemBean.appName) && Intrinsics.areEqual(this.packageName, parentalControlsItemBean.packageName) && this.enable == parentalControlsItemBean.enable && this.available == parentalControlsItemBean.available;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public final void g(boolean z) {
        this.enable = z;
    }

    public int hashCode() {
        return (((((this.appName.hashCode() * 31) + this.packageName.hashCode()) * 31) + Boolean.hashCode(this.enable)) * 31) + Boolean.hashCode(this.available);
    }

    @NotNull
    public String toString() {
        return "ParentalControlsItemBean(appName=" + this.appName + ", packageName=" + this.packageName + ", enable=" + this.enable + ", available=" + this.available + ")";
    }

    public ParentalControlsItemBean(@NotNull String appName, @NotNull String packageName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appName = appName;
        this.packageName = packageName;
        this.enable = z;
        this.available = z2;
    }

    public /* synthetic */ ParentalControlsItemBean(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }
}
