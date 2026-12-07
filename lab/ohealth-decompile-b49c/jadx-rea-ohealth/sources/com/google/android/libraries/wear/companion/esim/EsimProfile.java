package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/EsimProfile;", "", "watchInfo", "Lcom/google/android/libraries/wear/companion/esim/WatchProfileInfo;", "activation", "Lcom/google/android/libraries/wear/companion/esim/ProfileActivation;", "userInfo", "Lcom/google/android/libraries/wear/companion/esim/UserInfo;", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/WatchProfileInfo;Lcom/google/android/libraries/wear/companion/esim/ProfileActivation;Lcom/google/android/libraries/wear/companion/esim/UserInfo;)V", "getWatchInfo", "()Lcom/google/android/libraries/wear/companion/esim/WatchProfileInfo;", "getActivation", "()Lcom/google/android/libraries/wear/companion/esim/ProfileActivation;", "getUserInfo", "()Lcom/google/android/libraries/wear/companion/esim/UserInfo;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EsimProfile {

    /* renamed from: zza, reason: from toString */
    private final WatchProfileInfo watchInfo;

    /* renamed from: zzb, reason: from toString */
    private final ProfileActivation activation;

    /* renamed from: zzc, reason: from toString */
    private final UserInfo userInfo;

    public EsimProfile(WatchProfileInfo watchInfo, ProfileActivation activation, UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(watchInfo, "watchInfo");
        Intrinsics.checkNotNullParameter(activation, "activation");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.watchInfo = watchInfo;
        this.activation = activation;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ EsimProfile copy$default(EsimProfile esimProfile, WatchProfileInfo watchProfileInfo, ProfileActivation profileActivation, UserInfo userInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            watchProfileInfo = esimProfile.watchInfo;
        }
        if ((i & 2) != 0) {
            profileActivation = esimProfile.activation;
        }
        if ((i & 4) != 0) {
            userInfo = esimProfile.userInfo;
        }
        return esimProfile.copy(watchProfileInfo, profileActivation, userInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final WatchProfileInfo getWatchInfo() {
        return this.watchInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final ProfileActivation getActivation() {
        return this.activation;
    }

    /* renamed from: component3, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final EsimProfile copy(WatchProfileInfo watchInfo, ProfileActivation activation, UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(watchInfo, "watchInfo");
        Intrinsics.checkNotNullParameter(activation, "activation");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new EsimProfile(watchInfo, activation, userInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EsimProfile)) {
            return false;
        }
        EsimProfile esimProfile = (EsimProfile) other;
        return Intrinsics.areEqual(this.watchInfo, esimProfile.watchInfo) && Intrinsics.areEqual(this.activation, esimProfile.activation) && Intrinsics.areEqual(this.userInfo, esimProfile.userInfo);
    }

    public final ProfileActivation getActivation() {
        return this.activation;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final WatchProfileInfo getWatchInfo() {
        return this.watchInfo;
    }

    public int hashCode() {
        return (((this.watchInfo.hashCode() * 31) + this.activation.hashCode()) * 31) + this.userInfo.hashCode();
    }

    public String toString() {
        WatchProfileInfo watchProfileInfo = this.watchInfo;
        int length = String.valueOf(watchProfileInfo).length();
        ProfileActivation profileActivation = this.activation;
        int length2 = String.valueOf(profileActivation).length();
        UserInfo userInfo = this.userInfo;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 11 + String.valueOf(userInfo).length() + 1);
        sb.append("EsimProfile(watchInfo=");
        sb.append(watchProfileInfo);
        sb.append(", activation=");
        sb.append(profileActivation);
        sb.append(", userInfo=");
        sb.append(userInfo);
        sb.append(")");
        return sb.toString();
    }
}
