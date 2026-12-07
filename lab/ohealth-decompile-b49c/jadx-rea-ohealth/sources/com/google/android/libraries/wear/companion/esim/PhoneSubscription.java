package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001:\u00011BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jb\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b'\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b,\u0010\u001dR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010 \"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/PhoneSubscription;", "", "", "subscriptionId", "", "mccMnc", "serviceProviderName", "simSlotIndex", "carrierId", "", "messageTwinningEnabled", "voiceTwinningEnabled", "Lcom/google/android/libraries/wear/companion/esim/EsimProfile;", "installedWatchProfile", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIZZLcom/google/android/libraries/wear/companion/esim/EsimProfile;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "component3", "component4", "component5", "component6", "()Z", "component7", "component8", "()Lcom/google/android/libraries/wear/companion/esim/EsimProfile;", "copy", "(ILjava/lang/String;Ljava/lang/String;IIZZLcom/google/android/libraries/wear/companion/esim/EsimProfile;)Lcom/google/android/libraries/wear/companion/esim/PhoneSubscription;", "I", "getSubscriptionId", "Ljava/lang/String;", "getMccMnc", "getServiceProviderName", "getSimSlotIndex", "getCarrierId", "Z", "getMessageTwinningEnabled", "getVoiceTwinningEnabled", "Lcom/google/android/libraries/wear/companion/esim/EsimProfile;", "getInstalledWatchProfile", "setInstalledWatchProfile", "(Lcom/google/android/libraries/wear/companion/esim/EsimProfile;)V", "Companion", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PhoneSubscription {
    public static final zzb zza = new zzb(null);

    /* renamed from: zzb, reason: from toString */
    private final int subscriptionId;

    /* renamed from: zzc, reason: from toString */
    private final String mccMnc;

    /* renamed from: zzd, reason: from toString */
    private final String serviceProviderName;

    /* renamed from: zze, reason: from toString */
    private final int simSlotIndex;

    /* renamed from: zzf, reason: from toString */
    private final int carrierId;

    /* renamed from: zzg, reason: from toString */
    private final boolean messageTwinningEnabled;

    /* renamed from: zzh, reason: from toString */
    private final boolean voiceTwinningEnabled;

    /* renamed from: zzi, reason: from toString */
    private EsimProfile installedWatchProfile;

    public PhoneSubscription(int i, String mccMnc, String serviceProviderName, int i2, int i3, boolean z, boolean z2, EsimProfile esimProfile) {
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        Intrinsics.checkNotNullParameter(serviceProviderName, "serviceProviderName");
        this.subscriptionId = i;
        this.mccMnc = mccMnc;
        this.serviceProviderName = serviceProviderName;
        this.simSlotIndex = i2;
        this.carrierId = i3;
        this.messageTwinningEnabled = z;
        this.voiceTwinningEnabled = z2;
        this.installedWatchProfile = null;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneSubscription)) {
            return false;
        }
        PhoneSubscription phoneSubscription = (PhoneSubscription) other;
        return this.subscriptionId == phoneSubscription.subscriptionId && Intrinsics.areEqual(this.mccMnc, phoneSubscription.mccMnc) && Intrinsics.areEqual(this.serviceProviderName, phoneSubscription.serviceProviderName) && this.simSlotIndex == phoneSubscription.simSlotIndex && this.carrierId == phoneSubscription.carrierId && this.messageTwinningEnabled == phoneSubscription.messageTwinningEnabled && this.voiceTwinningEnabled == phoneSubscription.voiceTwinningEnabled && Intrinsics.areEqual(this.installedWatchProfile, phoneSubscription.installedWatchProfile);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((Integer.hashCode(this.subscriptionId) * 31) + this.mccMnc.hashCode()) * 31) + this.serviceProviderName.hashCode()) * 31) + Integer.hashCode(this.simSlotIndex)) * 31) + Integer.hashCode(this.carrierId)) * 31) + Boolean.hashCode(this.messageTwinningEnabled)) * 31) + Boolean.hashCode(this.voiceTwinningEnabled);
        EsimProfile esimProfile = this.installedWatchProfile;
        return (iHashCode * 31) + (esimProfile == null ? 0 : esimProfile.hashCode());
    }

    public final String toString() {
        EsimProfile esimProfile = this.installedWatchProfile;
        int i = this.subscriptionId;
        int length = String.valueOf(i).length();
        String str = this.serviceProviderName;
        int length2 = String.valueOf(str).length();
        int i2 = this.simSlotIndex;
        int length3 = String.valueOf(i2).length();
        int i3 = this.carrierId;
        int length4 = String.valueOf(i3).length();
        boolean z = this.messageTwinningEnabled;
        int length5 = String.valueOf(z).length();
        boolean z2 = this.voiceTwinningEnabled;
        int length6 = String.valueOf(z2).length();
        int length7 = String.valueOf(esimProfile).length();
        String str2 = this.mccMnc;
        StringBuilder sb = new StringBuilder(length + 42 + str2.length() + 22 + length2 + 15 + length3 + 12 + length4 + 25 + length5 + 23 + length6 + 24 + length7 + 1);
        sb.append("PhoneSubscription(subscriptionId=");
        sb.append(i);
        sb.append(", mccMnc=");
        sb.append(str2);
        sb.append(", serviceProviderName=");
        sb.append(str);
        sb.append(", simSlotIndex=");
        sb.append(i2);
        sb.append(", carrierId=");
        sb.append(i3);
        sb.append(", messageTwinningEnabled=");
        sb.append(z);
        sb.append(", voiceTwinningEnabled=");
        sb.append(z2);
        sb.append(", installedWatchProfile=");
        sb.append(esimProfile);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: zza, reason: from getter */
    public final int getSubscriptionId() {
        return this.subscriptionId;
    }

    /* renamed from: zzb, reason: from getter */
    public final String getMccMnc() {
        return this.mccMnc;
    }

    /* renamed from: zzc, reason: from getter */
    public final String getServiceProviderName() {
        return this.serviceProviderName;
    }

    /* renamed from: zzd, reason: from getter */
    public final int getSimSlotIndex() {
        return this.simSlotIndex;
    }

    /* renamed from: zze, reason: from getter */
    public final int getCarrierId() {
        return this.carrierId;
    }

    /* renamed from: zzf, reason: from getter */
    public final boolean getMessageTwinningEnabled() {
        return this.messageTwinningEnabled;
    }

    /* renamed from: zzg, reason: from getter */
    public final boolean getVoiceTwinningEnabled() {
        return this.voiceTwinningEnabled;
    }

    public final void zzh(EsimProfile esimProfile) {
        this.installedWatchProfile = esimProfile;
    }
}
