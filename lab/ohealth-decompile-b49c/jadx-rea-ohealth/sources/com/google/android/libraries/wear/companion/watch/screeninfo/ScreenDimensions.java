package com.google.android.libraries.wear.companion.watch.screeninfo;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.health.base.constant.LaunchConstant;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/screeninfo/ScreenDimensions;", "", LaunchConstant.HEIGHT_PIXELS, "", LaunchConstant.WIDTH_PIXELS, "<init>", "(II)V", "getHeightPixels", "()I", "getWidthPixels", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "java.com.google.android.libraries.wear.companion.watch.screeninfo_screeninfo"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ScreenDimensions {

    /* renamed from: zza, reason: from toString */
    private final int heightPixels;

    /* renamed from: zzb, reason: from toString */
    private final int widthPixels;

    public ScreenDimensions(int i, int i2) {
        this.heightPixels = i;
        this.widthPixels = i2;
    }

    public static /* synthetic */ ScreenDimensions copy$default(ScreenDimensions screenDimensions, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = screenDimensions.heightPixels;
        }
        if ((i3 & 2) != 0) {
            i2 = screenDimensions.widthPixels;
        }
        return screenDimensions.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHeightPixels() {
        return this.heightPixels;
    }

    /* renamed from: component2, reason: from getter */
    public final int getWidthPixels() {
        return this.widthPixels;
    }

    public final ScreenDimensions copy(int heightPixels, int widthPixels) {
        return new ScreenDimensions(heightPixels, widthPixels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenDimensions)) {
            return false;
        }
        ScreenDimensions screenDimensions = (ScreenDimensions) other;
        return this.heightPixels == screenDimensions.heightPixels && this.widthPixels == screenDimensions.widthPixels;
    }

    public final int getHeightPixels() {
        return this.heightPixels;
    }

    public final int getWidthPixels() {
        return this.widthPixels;
    }

    public int hashCode() {
        return (Integer.hashCode(this.heightPixels) * 31) + Integer.hashCode(this.widthPixels);
    }

    public String toString() {
        int i = this.heightPixels;
        int length = String.valueOf(i).length();
        int i2 = this.widthPixels;
        StringBuilder sb = new StringBuilder(length + 44 + String.valueOf(i2).length() + 1);
        sb.append("ScreenDimensions(heightPixels=");
        sb.append(i);
        sb.append(", widthPixels=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }
}
