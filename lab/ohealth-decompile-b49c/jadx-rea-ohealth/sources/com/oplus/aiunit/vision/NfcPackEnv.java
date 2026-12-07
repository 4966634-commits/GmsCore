package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/ssc;", "", "", "screenWidth", "screenHeight", "Lcom/oplus/aiunit/vision/ufl;", "storeHelper", "", "baseCachePath", "watchKey", "<init>", "(IILcom/oplus/aiunit/vision/ufl;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Lcom/oplus/aiunit/vision/ufl;", "d", "()Lcom/oplus/aiunit/vision/ufl;", "Ljava/lang/String;", "e", "getWatchKey", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ssc, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NfcPackEnv {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int screenWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int screenHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ufl storeHelper;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String baseCachePath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String watchKey;

    public NfcPackEnv(int i, int i2, @NotNull ufl storeHelper, @NotNull String baseCachePath, @NotNull String watchKey) {
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        Intrinsics.checkNotNullParameter(baseCachePath, "baseCachePath");
        Intrinsics.checkNotNullParameter(watchKey, "watchKey");
        this.screenWidth = i;
        this.screenHeight = i2;
        this.storeHelper = storeHelper;
        this.baseCachePath = baseCachePath;
        this.watchKey = watchKey;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBaseCachePath() {
        return this.baseCachePath;
    }

    /* renamed from: b, reason: from getter */
    public final int getScreenHeight() {
        return this.screenHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getScreenWidth() {
        return this.screenWidth;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ufl getStoreHelper() {
        return this.storeHelper;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NfcPackEnv)) {
            return false;
        }
        NfcPackEnv nfcPackEnv = (NfcPackEnv) other;
        return this.screenWidth == nfcPackEnv.screenWidth && this.screenHeight == nfcPackEnv.screenHeight && Intrinsics.areEqual(this.storeHelper, nfcPackEnv.storeHelper) && Intrinsics.areEqual(this.baseCachePath, nfcPackEnv.baseCachePath) && Intrinsics.areEqual(this.watchKey, nfcPackEnv.watchKey);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.screenWidth) * 31) + Integer.hashCode(this.screenHeight)) * 31) + this.storeHelper.hashCode()) * 31) + this.baseCachePath.hashCode()) * 31) + this.watchKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "NfcPackEnv(screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", storeHelper=" + this.storeHelper + ", baseCachePath=" + this.baseCachePath + ", watchKey=" + this.watchKey + ")";
    }
}
