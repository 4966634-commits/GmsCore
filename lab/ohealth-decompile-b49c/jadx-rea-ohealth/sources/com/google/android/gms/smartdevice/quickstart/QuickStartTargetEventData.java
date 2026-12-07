package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import com.google.android.gms.smartdevice.d2d.VerificationInfo;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class QuickStartTargetEventData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<QuickStartTargetEventData> CREATOR = new zzf();
    private final int zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final VerificationInfo zzc;

    @SourceRestoreAnytimeEligibility
    private final int zzd;
    private final boolean zze;

    @Nullable
    private final ArrayList zzf;
    private final int zzg;

    @Nullable
    private final String zzh;
    private final boolean zzi;

    public QuickStartTargetEventData(int i, @Nullable String str, @Nullable VerificationInfo verificationInfo, @SourceRestoreAnytimeEligibility int i2, boolean z, @Nullable ArrayList arrayList, int i3, @Nullable String str2, boolean z2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = verificationInfo;
        this.zzd = i2;
        this.zze = z;
        this.zzf = arrayList;
        this.zzg = i3;
        this.zzh = str2;
        this.zzi = z2;
    }

    @NonNull
    public static QuickStartTargetEventData forAccountSelectionRequired() {
        zze zzeVar = new zze();
        zzeVar.zzc(6);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forAccountTransferStarted(@NonNull List<BootstrapAccount> list) {
        zze zzeVar = new zze();
        zzeVar.zzc(8);
        zzeVar.zza(new ArrayList(list));
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forAccountsChallenged(boolean z) {
        zze zzeVar = new zze();
        zzeVar.zzc(5);
        zzeVar.zzd(z);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forAdvertisementEvent(@NonNull String str) {
        zze zzeVar = new zze();
        zzeVar.zzc(1);
        zzeVar.zzb(str);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forConnectionInitiated() {
        zze zzeVar = new zze();
        zzeVar.zzc(3);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forConnectionVerification(@NonNull VerificationInfo verificationInfo) {
        zze zzeVar = new zze();
        zzeVar.zzc(2);
        zzeVar.zzh(verificationInfo);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forHandshakeOptionFlagsReceived(boolean z) {
        zze zzeVar = new zze();
        zzeVar.zzc(13);
        zzeVar.zzi(z);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forPendingUserVerification() {
        zze zzeVar = new zze();
        zzeVar.zzc(9);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forRestoreAccountReceived(@NonNull String str) {
        zze zzeVar = new zze();
        zzeVar.zzc(12);
        zzeVar.zze(str);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forRestoreAnytimeNotSupported(@SourceRestoreAnytimeEligibility int i) {
        zze zzeVar = new zze();
        zzeVar.zzc(4);
        zzeVar.zzf(i);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forRetryWifiOnSource() {
        zze zzeVar = new zze();
        zzeVar.zzc(10);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forSourceInfoReceived(int i) {
        zze zzeVar = new zze();
        zzeVar.zzc(11);
        zzeVar.zzg(i);
        return zzeVar.zzj();
    }

    @NonNull
    public static QuickStartTargetEventData forWiFiSelectionRequired() {
        zze zzeVar = new zze();
        zzeVar.zzc(7);
        return zzeVar.zzj();
    }

    @Nullable
    public List<BootstrapAccount> getAccounts() {
        return this.zzf;
    }

    @Nullable
    public String getDeeplinkUrl() {
        return this.zzb;
    }

    public int getEventType() {
        return this.zza;
    }

    @Nullable
    public String getRestoreAccount() {
        return this.zzh;
    }

    @SourceRestoreAnytimeEligibility
    public int getRestoreAnytimeCheckResult() {
        return this.zzd;
    }

    public int getSourceDeviceType() {
        return this.zzg;
    }

    @Nullable
    public VerificationInfo getVerificationInfo() {
        return this.zzc;
    }

    public boolean isSourceSideChallenge() {
        return this.zze;
    }

    public boolean verifyTargetLskfBeforeWifiTransfer() {
        return this.zzi;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getEventType());
        xoh.H(parcel, 2, getDeeplinkUrl(), false);
        xoh.F(parcel, 3, getVerificationInfo(), i, false);
        xoh.u(parcel, 4, getRestoreAnytimeCheckResult());
        xoh.g(parcel, 5, isSourceSideChallenge());
        xoh.L(parcel, 6, getAccounts(), false);
        xoh.u(parcel, 7, getSourceDeviceType());
        xoh.H(parcel, 8, getRestoreAccount(), false);
        xoh.g(parcel, 9, verifyTargetLskfBeforeWifiTransfer());
        xoh.b(parcel, iA);
    }
}
