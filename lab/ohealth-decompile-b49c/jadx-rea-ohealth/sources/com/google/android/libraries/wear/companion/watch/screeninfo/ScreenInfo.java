package com.google.android.libraries.wear.companion.watch.screeninfo;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/screeninfo/ScreenInfo;", "", "isCircular", "", "screenDimensions", "Lcom/google/android/libraries/wear/companion/watch/screeninfo/ScreenDimensions;", "<init>", "(ZLcom/google/android/libraries/wear/companion/watch/screeninfo/ScreenDimensions;)V", "()Z", "getScreenDimensions", "()Lcom/google/android/libraries/wear/companion/watch/screeninfo/ScreenDimensions;", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watch.screeninfo_screeninfo"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ScreenInfo {

    /* renamed from: zza, reason: from toString */
    private final boolean isCircular;

    /* renamed from: zzb, reason: from toString */
    private final ScreenDimensions screenDimensions;

    public ScreenInfo(boolean z, ScreenDimensions screenDimensions) {
        Intrinsics.checkNotNullParameter(screenDimensions, "screenDimensions");
        this.isCircular = z;
        this.screenDimensions = screenDimensions;
    }

    public static /* synthetic */ ScreenInfo copy$default(ScreenInfo screenInfo, boolean z, ScreenDimensions screenDimensions, int i, Object obj) {
        if ((i & 1) != 0) {
            z = screenInfo.isCircular;
        }
        if ((i & 2) != 0) {
            screenDimensions = screenInfo.screenDimensions;
        }
        return screenInfo.copy(z, screenDimensions);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsCircular() {
        return this.isCircular;
    }

    /* renamed from: component2, reason: from getter */
    public final ScreenDimensions getScreenDimensions() {
        return this.screenDimensions;
    }

    public final ScreenInfo copy(boolean isCircular, ScreenDimensions screenDimensions) {
        Intrinsics.checkNotNullParameter(screenDimensions, "screenDimensions");
        return new ScreenInfo(isCircular, screenDimensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenInfo)) {
            return false;
        }
        ScreenInfo screenInfo = (ScreenInfo) other;
        return this.isCircular == screenInfo.isCircular && Intrinsics.areEqual(this.screenDimensions, screenInfo.screenDimensions);
    }

    public final ScreenDimensions getScreenDimensions() {
        return this.screenDimensions;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isCircular) * 31) + this.screenDimensions.hashCode();
    }

    public final boolean isCircular() {
        return this.isCircular;
    }

    public String toString() {
        boolean z = this.isCircular;
        int length = String.valueOf(z).length();
        ScreenDimensions screenDimensions = this.screenDimensions;
        StringBuilder sb = new StringBuilder(length + 41 + String.valueOf(screenDimensions).length() + 1);
        sb.append("ScreenInfo(isCircular=");
        sb.append(z);
        sb.append(", screenDimensions=");
        sb.append(screenDimensions);
        sb.append(")");
        return sb.toString();
    }
}
