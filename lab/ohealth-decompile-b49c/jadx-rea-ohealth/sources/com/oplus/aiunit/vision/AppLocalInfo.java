package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.DrawableRes;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ji0;", "", "", "name", "", "iconResId", "pkg", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroid/graphics/Bitmap;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "b", "I", "getIconResId", "c", "d", "Landroid/graphics/Bitmap;", "iconCache", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFluidBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FluidBean.kt\ncom/heytap/health/watch/notification/impl/fluid/AppLocalInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.ji0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class AppLocalInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int iconResId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pkg;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public volatile Bitmap iconCache;

    public AppLocalInfo(@NotNull String name, @DrawableRes int i, @NotNull String pkg) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        this.name = name;
        this.iconResId = i;
        this.pkg = pkg;
    }

    @Nullable
    public final Bitmap a() {
        Bitmap bitmap = this.iconCache;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapDecodeResource = this.iconResId != 0 ? BitmapFactory.decodeResource(jf8.a().getResources(), this.iconResId) : a1d.a.e(this.pkg);
        if (bitmapDecodeResource == null) {
            return null;
        }
        this.iconCache = bitmapDecodeResource;
        return bitmapDecodeResource;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppLocalInfo)) {
            return false;
        }
        AppLocalInfo appLocalInfo = (AppLocalInfo) other;
        return Intrinsics.areEqual(this.name, appLocalInfo.name) && this.iconResId == appLocalInfo.iconResId && Intrinsics.areEqual(this.pkg, appLocalInfo.pkg);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.iconResId)) * 31) + this.pkg.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppLocalInfo(name=" + this.name + ", iconResId=" + this.iconResId + ", pkg=" + this.pkg + ")";
    }
}
