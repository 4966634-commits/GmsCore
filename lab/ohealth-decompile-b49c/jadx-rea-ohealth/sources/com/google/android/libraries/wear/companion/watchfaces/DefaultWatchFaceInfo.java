package com.google.android.libraries.wear.companion.watchfaces;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/DefaultWatchFaceInfo;", "", "packageName", "", "className", "displayName", "recyclablePreview", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;)V", "getPackageName", "()Ljava/lang/String;", "getClassName", "getDisplayName", "getRecyclablePreview", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.watchfaces_watchfaces"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DefaultWatchFaceInfo {

    /* renamed from: zza, reason: from toString */
    private final String packageName;

    /* renamed from: zzb, reason: from toString */
    private final String className;

    /* renamed from: zzc, reason: from toString */
    private final String displayName;

    /* renamed from: zzd, reason: from toString */
    private final RecyclableDrawable recyclablePreview;

    public DefaultWatchFaceInfo(String packageName, String className, String displayName, RecyclableDrawable recyclablePreview) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        this.packageName = packageName;
        this.className = className;
        this.displayName = displayName;
        this.recyclablePreview = recyclablePreview;
    }

    public static /* synthetic */ DefaultWatchFaceInfo copy$default(DefaultWatchFaceInfo defaultWatchFaceInfo, String str, String str2, String str3, RecyclableDrawable recyclableDrawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = defaultWatchFaceInfo.packageName;
        }
        if ((i & 2) != 0) {
            str2 = defaultWatchFaceInfo.className;
        }
        if ((i & 4) != 0) {
            str3 = defaultWatchFaceInfo.displayName;
        }
        if ((i & 8) != 0) {
            recyclableDrawable = defaultWatchFaceInfo.recyclablePreview;
        }
        return defaultWatchFaceInfo.copy(str, str2, str3, recyclableDrawable);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component4, reason: from getter */
    public final RecyclableDrawable getRecyclablePreview() {
        return this.recyclablePreview;
    }

    public final DefaultWatchFaceInfo copy(String packageName, String className, String displayName, RecyclableDrawable recyclablePreview) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        return new DefaultWatchFaceInfo(packageName, className, displayName, recyclablePreview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultWatchFaceInfo)) {
            return false;
        }
        DefaultWatchFaceInfo defaultWatchFaceInfo = (DefaultWatchFaceInfo) other;
        return Intrinsics.areEqual(this.packageName, defaultWatchFaceInfo.packageName) && Intrinsics.areEqual(this.className, defaultWatchFaceInfo.className) && Intrinsics.areEqual(this.displayName, defaultWatchFaceInfo.displayName) && Intrinsics.areEqual(this.recyclablePreview, defaultWatchFaceInfo.recyclablePreview);
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final RecyclableDrawable getRecyclablePreview() {
        return this.recyclablePreview;
    }

    public int hashCode() {
        return (((((this.packageName.hashCode() * 31) + this.className.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.recyclablePreview.hashCode();
    }

    public String toString() {
        String str = this.packageName;
        int length = String.valueOf(str).length();
        String str2 = this.className;
        int length2 = String.valueOf(str2).length();
        String str3 = this.displayName;
        int length3 = String.valueOf(str3).length();
        RecyclableDrawable recyclableDrawable = this.recyclablePreview;
        StringBuilder sb = new StringBuilder(length + 45 + length2 + 14 + length3 + 20 + String.valueOf(recyclableDrawable).length() + 1);
        sb.append("DefaultWatchFaceInfo(packageName=");
        sb.append(str);
        sb.append(", className=");
        sb.append(str2);
        sb.append(", displayName=");
        sb.append(str3);
        sb.append(", recyclablePreview=");
        sb.append(recyclableDrawable);
        sb.append(")");
        return sb.toString();
    }
}
