package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/c38;", "", "", "pkg", "appName", "Landroid/graphics/drawable/Drawable;", "icon", "", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "d", "Z", "()Z", "setState", "(Z)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c38, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FluidAppItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pkg;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Drawable icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public boolean state;

    public FluidAppItem(@NotNull String pkg, @NotNull String appName, @Nullable Drawable drawable, boolean z) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.pkg = pkg;
        this.appName = appName;
        this.icon = drawable;
        this.state = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getState() {
        return this.state;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FluidAppItem)) {
            return false;
        }
        FluidAppItem fluidAppItem = (FluidAppItem) other;
        return Intrinsics.areEqual(this.pkg, fluidAppItem.pkg) && Intrinsics.areEqual(this.appName, fluidAppItem.appName) && Intrinsics.areEqual(this.icon, fluidAppItem.icon) && this.state == fluidAppItem.state;
    }

    public int hashCode() {
        int iHashCode = ((this.pkg.hashCode() * 31) + this.appName.hashCode()) * 31;
        Drawable drawable = this.icon;
        return ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + Boolean.hashCode(this.state);
    }

    @NotNull
    public String toString() {
        return "FluidAppItem(pkg=" + this.pkg + ", appName=" + this.appName + ", icon=" + this.icon + ", state=" + this.state + ")";
    }
}
