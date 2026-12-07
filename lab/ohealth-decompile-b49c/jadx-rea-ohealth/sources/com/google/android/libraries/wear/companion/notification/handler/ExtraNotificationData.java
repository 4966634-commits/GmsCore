package com.google.android.libraries.wear.companion.notification.handler;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\r\u001a\u00020\u000eJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/handler/ExtraNotificationData;", "", "byteArrays", "", "", "", "bitmaps", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getByteArrays", "()Ljava/util/Map;", "getBitmaps", "isEmpty", "", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.notification.handler_handler"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ExtraNotificationData {

    /* renamed from: zza, reason: from toString */
    private final Map byteArrays;

    /* renamed from: zzb, reason: from toString */
    private final Map bitmaps;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ExtraNotificationData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtraNotificationData copy$default(ExtraNotificationData extraNotificationData, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = extraNotificationData.byteArrays;
        }
        if ((i & 2) != 0) {
            map2 = extraNotificationData.bitmaps;
        }
        return extraNotificationData.copy(map, map2);
    }

    public final Map<String, byte[]> component1() {
        return this.byteArrays;
    }

    public final Map<String, Bitmap> component2() {
        return this.bitmaps;
    }

    public final ExtraNotificationData copy(Map<String, byte[]> byteArrays, Map<String, Bitmap> bitmaps) {
        Intrinsics.checkNotNullParameter(byteArrays, "byteArrays");
        Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
        return new ExtraNotificationData(byteArrays, bitmaps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraNotificationData)) {
            return false;
        }
        ExtraNotificationData extraNotificationData = (ExtraNotificationData) other;
        return Intrinsics.areEqual(this.byteArrays, extraNotificationData.byteArrays) && Intrinsics.areEqual(this.bitmaps, extraNotificationData.bitmaps);
    }

    public final Map<String, Bitmap> getBitmaps() {
        return this.bitmaps;
    }

    public final Map<String, byte[]> getByteArrays() {
        return this.byteArrays;
    }

    public int hashCode() {
        return (this.byteArrays.hashCode() * 31) + this.bitmaps.hashCode();
    }

    public final boolean isEmpty() {
        return this.byteArrays.isEmpty() && this.bitmaps.isEmpty();
    }

    public String toString() {
        Map map = this.byteArrays;
        int length = String.valueOf(map).length();
        Map map2 = this.bitmaps;
        StringBuilder sb = new StringBuilder(length + 43 + String.valueOf(map2).length() + 1);
        sb.append("ExtraNotificationData(byteArrays=");
        sb.append(map);
        sb.append(", bitmaps=");
        sb.append(map2);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ExtraNotificationData(Map<String, byte[]> byteArrays) {
        this(byteArrays, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(byteArrays, "byteArrays");
    }

    @JvmOverloads
    public ExtraNotificationData(Map<String, byte[]> byteArrays, Map<String, Bitmap> bitmaps) {
        Intrinsics.checkNotNullParameter(byteArrays, "byteArrays");
        Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
        this.byteArrays = byteArrays;
        this.bitmaps = bitmaps;
    }

    public /* synthetic */ ExtraNotificationData(Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2);
    }
}
