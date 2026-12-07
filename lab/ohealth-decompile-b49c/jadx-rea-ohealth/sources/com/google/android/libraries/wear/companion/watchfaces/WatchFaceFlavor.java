package com.google.android.libraries.wear.companion.watchfaces;

import android.graphics.drawable.Drawable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceFlavor;", "", "id", "", "preview", "Landroid/graphics/drawable/Drawable;", "recyclablePreview", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "<init>", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;)V", "getId", "()Ljava/lang/String;", "getPreview$annotations", "()V", "getPreview", "()Landroid/graphics/drawable/Drawable;", "getRecyclablePreview", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.watchfaces_watchface_flavor"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WatchFaceFlavor {

    /* renamed from: zza, reason: from toString */
    private final String id;

    /* renamed from: zzb, reason: from toString */
    private final Drawable preview;

    /* renamed from: zzc, reason: from toString */
    private final RecyclableDrawable recyclablePreview;

    public WatchFaceFlavor(String id, Drawable drawable, RecyclableDrawable recyclablePreview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        this.id = id;
        this.preview = drawable;
        this.recyclablePreview = recyclablePreview;
    }

    public static /* synthetic */ WatchFaceFlavor copy$default(WatchFaceFlavor watchFaceFlavor, String str, Drawable drawable, RecyclableDrawable recyclableDrawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = watchFaceFlavor.id;
        }
        if ((i & 2) != 0) {
            drawable = watchFaceFlavor.preview;
        }
        if ((i & 4) != 0) {
            recyclableDrawable = watchFaceFlavor.recyclablePreview;
        }
        return watchFaceFlavor.copy(str, drawable, recyclableDrawable);
    }

    @Deprecated(message = "Use recyclablePreview instead")
    public static /* synthetic */ void getPreview$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Drawable getPreview() {
        return this.preview;
    }

    /* renamed from: component3, reason: from getter */
    public final RecyclableDrawable getRecyclablePreview() {
        return this.recyclablePreview;
    }

    public final WatchFaceFlavor copy(String id, Drawable preview, RecyclableDrawable recyclablePreview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        return new WatchFaceFlavor(id, preview, recyclablePreview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceFlavor)) {
            return false;
        }
        WatchFaceFlavor watchFaceFlavor = (WatchFaceFlavor) other;
        return Intrinsics.areEqual(this.id, watchFaceFlavor.id) && Intrinsics.areEqual(this.preview, watchFaceFlavor.preview) && Intrinsics.areEqual(this.recyclablePreview, watchFaceFlavor.recyclablePreview);
    }

    public final String getId() {
        return this.id;
    }

    public final Drawable getPreview() {
        return this.preview;
    }

    public final RecyclableDrawable getRecyclablePreview() {
        return this.recyclablePreview;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Drawable drawable = this.preview;
        return ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.recyclablePreview.hashCode();
    }

    public String toString() {
        String str = this.id;
        int length = String.valueOf(str).length();
        Drawable drawable = this.preview;
        int length2 = String.valueOf(drawable).length();
        RecyclableDrawable recyclableDrawable = this.recyclablePreview;
        StringBuilder sb = new StringBuilder(length + 29 + length2 + 20 + String.valueOf(recyclableDrawable).length() + 1);
        sb.append("WatchFaceFlavor(id=");
        sb.append(str);
        sb.append(", preview=");
        sb.append(drawable);
        sb.append(", recyclablePreview=");
        sb.append(recyclableDrawable);
        sb.append(")");
        return sb.toString();
    }
}
