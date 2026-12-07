package com.google.android.libraries.wear.companion.esim.carrier;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
final class zzd extends Configuration {
    private final boolean zzA;
    private final boolean zzB;
    private final String zzC;
    private final String zzD;
    private final String zzE;
    private final int zzF;
    private final ImmutableList zzG;
    private final String zzH;
    private final String zza;
    private final int zzb;
    private final ImmutableList zzc;
    private final ImmutableList zzd;
    private final String zze;
    private final ImmutableList zzf;
    private final ImmutableList zzg;
    private final String zzh;
    private final ImmutableList zzi;
    private final String zzj;
    private final String zzk;
    private final String zzl;
    private final String zzm;
    private final String zzn;
    private final String zzo;
    private final boolean zzp;
    private final boolean zzq;
    private final String zzr;
    private final String zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final ImmutableList zzv;
    private final boolean zzw;
    private final String zzx;
    private final boolean zzy;
    private final boolean zzz;

    public /* synthetic */ zzd(String str, int i, ImmutableList immutableList, ImmutableList immutableList2, String str2, ImmutableList immutableList3, ImmutableList immutableList4, String str3, ImmutableList immutableList5, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, String str10, String str11, boolean z3, boolean z4, ImmutableList immutableList6, boolean z5, String str12, boolean z6, boolean z7, boolean z8, boolean z9, String str13, String str14, String str15, int i2, ImmutableList immutableList7, String str16, byte[] bArr) {
        this.zza = str;
        this.zzb = i;
        this.zzc = immutableList;
        this.zzd = immutableList2;
        this.zze = str2;
        this.zzf = immutableList3;
        this.zzg = immutableList4;
        this.zzh = str3;
        this.zzi = immutableList5;
        this.zzj = str4;
        this.zzk = str5;
        this.zzl = str6;
        this.zzm = str7;
        this.zzn = str8;
        this.zzo = str9;
        this.zzp = z;
        this.zzq = z2;
        this.zzr = str10;
        this.zzs = str11;
        this.zzt = z3;
        this.zzu = z4;
        this.zzv = immutableList6;
        this.zzw = z5;
        this.zzx = str12;
        this.zzy = z6;
        this.zzz = z7;
        this.zzA = z8;
        this.zzB = z9;
        this.zzC = str13;
        this.zzD = str14;
        this.zzE = str15;
        this.zzF = i2;
        this.zzG = immutableList7;
        this.zzH = str16;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Configuration) {
            Configuration configuration = (Configuration) obj;
            if (this.zza.equals(configuration.getSpecification()) && this.zzb == configuration.getCarrierId() && this.zzc.equals(configuration.getServiceProviderNames()) && this.zzd.equals(configuration.getMccmncTuples()) && this.zze.equals(configuration.getDisplayName()) && this.zzf.equals(configuration.getSetupMechanisms()) && this.zzg.equals(configuration.getAuthMechanisms()) && this.zzh.equals(configuration.getEssEndpointUrl()) && this.zzi.equals(configuration.getWhitelistedUrls()) && this.zzj.equals(configuration.getFcmSenderId()) && this.zzk.equals(configuration.getSupportNumber()) && this.zzl.equals(configuration.getSupportUrl()) && this.zzm.equals(configuration.getAppParameterValueOverride()) && this.zzn.equals(configuration.getAppUrl()) && this.zzo.equals(configuration.getDefaultSmdpAddress()) && this.zzp == configuration.getVoiceTwinningEnabled() && this.zzq == configuration.getMessageTwinningEnabled() && this.zzr.equals(configuration.getCarrierAdditionalAppName()) && this.zzs.equals(configuration.getCarrierAdditionalAppPackage()) && this.zzt == configuration.getRebootNeeded() && this.zzu == configuration.getCompanionIdInAuth() && this.zzv.equals(configuration.getIssuerIdentifiers()) && this.zzw == configuration.getCheckEligibilityWithoutAuth() && this.zzx.equals(configuration.getCarrierAdditionalServicePackage()) && this.zzy == configuration.getManageSubscriptionSupported() && this.zzz == configuration.getCellularOnlyAccess() && this.zzA == configuration.getCarrierAdditionalAppPreinstalled() && this.zzB == configuration.getHttpFixedLength() && this.zzC.equals(configuration.getOperatorId()) && this.zzD.equals(configuration.getOperatorName()) && this.zzE.equals(configuration.getServiceProviderName()) && this.zzF == configuration.getPollingOverride() && this.zzG.equals(configuration.getCompanionServices()) && this.zzH.equals(configuration.getTs43Version())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getAppParameterValueOverride() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getAppUrl() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<Configuration.AuthenticationMechanism> getAuthMechanisms() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getCarrierAdditionalAppName() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getCarrierAdditionalAppPackage() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getCarrierAdditionalAppPreinstalled() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getCarrierAdditionalServicePackage() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final int getCarrierId() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getCellularOnlyAccess() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getCheckEligibilityWithoutAuth() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getCompanionIdInAuth() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<Configuration.CompanionService> getCompanionServices() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getDefaultSmdpAddress() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getDisplayName() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getEssEndpointUrl() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getFcmSenderId() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getHttpFixedLength() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<String> getIssuerIdentifiers() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getManageSubscriptionSupported() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<String> getMccmncTuples() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getMessageTwinningEnabled() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getOperatorId() {
        return this.zzC;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getOperatorName() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final int getPollingOverride() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getRebootNeeded() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getServiceProviderName() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<String> getServiceProviderNames() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<Configuration.SetupMechanism> getSetupMechanisms() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getSpecification() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getSupportNumber() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getSupportUrl() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final String getTs43Version() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final boolean getVoiceTwinningEnabled() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final ImmutableList<String> getWhitelistedUrls() {
        return this.zzi;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode()) * 1000003) ^ this.zzg.hashCode()) * 1000003) ^ this.zzh.hashCode()) * 1000003) ^ this.zzi.hashCode()) * 1000003) ^ this.zzj.hashCode()) * 1000003) ^ this.zzk.hashCode()) * 1000003) ^ this.zzl.hashCode()) * 1000003) ^ this.zzm.hashCode()) * 1000003) ^ this.zzn.hashCode()) * 1000003) ^ this.zzo.hashCode();
        boolean z = this.zzp;
        int i = zzfjm.zzp;
        int iHashCode2 = ((((((((((((((((((((((((iHashCode * 1000003) ^ (true != z ? 1237 : 1231)) * 1000003) ^ (true != this.zzq ? 1237 : 1231)) * 1000003) ^ this.zzr.hashCode()) * 1000003) ^ this.zzs.hashCode()) * 1000003) ^ (true != this.zzt ? 1237 : 1231)) * 1000003) ^ (true != this.zzu ? 1237 : 1231)) * 1000003) ^ this.zzv.hashCode()) * 1000003) ^ (true != this.zzw ? 1237 : 1231)) * 1000003) ^ this.zzx.hashCode()) * 1000003) ^ (true != this.zzy ? 1237 : 1231)) * 1000003) ^ (true != this.zzz ? 1237 : 1231)) * 1000003) ^ (true != this.zzA ? 1237 : 1231)) * 1000003;
        if (true != this.zzB) {
            i = 1237;
        }
        return this.zzH.hashCode() ^ ((((((((((((iHashCode2 ^ i) * 1000003) ^ this.zzC.hashCode()) * 1000003) ^ this.zzD.hashCode()) * 1000003) ^ this.zzE.hashCode()) * 1000003) ^ this.zzF) * 1000003) ^ this.zzG.hashCode()) * 1000003);
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration
    public final Configuration.Builder toBuilder() {
        return new zzc(this);
    }

    public final String toString() {
        ImmutableList immutableList = this.zzG;
        ImmutableList immutableList2 = this.zzv;
        ImmutableList immutableList3 = this.zzi;
        ImmutableList immutableList4 = this.zzg;
        ImmutableList immutableList5 = this.zzf;
        ImmutableList immutableList6 = this.zzd;
        String string = this.zzc.toString();
        String string2 = immutableList6.toString();
        String string3 = immutableList5.toString();
        String string4 = immutableList4.toString();
        String string5 = immutableList3.toString();
        String string6 = immutableList2.toString();
        String string7 = immutableList.toString();
        int i = this.zzb;
        int length = String.valueOf(i).length();
        int length2 = string.length();
        int length3 = string2.length();
        int length4 = string3.length();
        int length5 = string4.length();
        int length6 = string5.length();
        boolean z = this.zzp;
        String strValueOf = String.valueOf(z);
        String str = this.zza;
        int length7 = str.length() + 40 + length + 23 + length2;
        String str2 = this.zze;
        int length8 = length7 + 15 + length3 + 14 + str2.length() + 18 + length4;
        String str3 = this.zzh;
        String str4 = this.zzj;
        int length9 = length8 + 17 + length5 + 17 + str3.length() + 18 + length6;
        String str5 = this.zzk;
        String str6 = this.zzl;
        String str7 = this.zzm;
        String str8 = this.zzn;
        String str9 = this.zzo;
        boolean z2 = this.zzA;
        boolean z3 = this.zzz;
        boolean z4 = this.zzy;
        String str10 = this.zzx;
        boolean z5 = this.zzw;
        boolean z6 = this.zzu;
        boolean z7 = this.zzt;
        String str11 = this.zzs;
        String str12 = this.zzr;
        boolean z8 = this.zzq;
        String str13 = this.zzC;
        boolean z9 = this.zzB;
        int length10 = length9 + 14 + str4.length() + 16 + str5.length() + 13 + str6.length() + 28 + str7.length() + 9 + str8.length() + 21 + str9.length() + 23 + strValueOf.length() + 25 + String.valueOf(z8).length() + 27 + str12.length() + 30 + str11.length() + 15 + String.valueOf(z7).length() + 20 + String.valueOf(z6).length() + 20 + string6.length() + 30 + String.valueOf(z5).length();
        String strValueOf2 = String.valueOf(z4);
        int length11 = length10 + 34 + str10.length() + 30 + strValueOf2.length() + 21 + String.valueOf(z3).length();
        int length12 = length11 + 35 + String.valueOf(z2).length() + 18;
        int length13 = String.valueOf(z9).length();
        String str14 = this.zzH;
        int i2 = this.zzF;
        String str15 = this.zzE;
        String str16 = this.zzD;
        StringBuilder sb = new StringBuilder(length12 + length13 + 13 + str13.length() + 15 + str16.length() + 22 + str15.length() + 18 + String.valueOf(i2).length() + 20 + string7.length() + 14 + str14.length() + 1);
        sb.append("Configuration{specification=");
        sb.append(str);
        sb.append(", carrierId=");
        sb.append(i);
        sb.append(", serviceProviderNames=");
        sb.append(string);
        sb.append(", mccmncTuples=");
        sb.append(string2);
        sb.append(", displayName=");
        sb.append(str2);
        sb.append(", setupMechanisms=");
        sb.append(string3);
        sb.append(", authMechanisms=");
        sb.append(string4);
        sb.append(", essEndpointUrl=");
        sb.append(str3);
        sb.append(", whitelistedUrls=");
        sb.append(string5);
        sb.append(", fcmSenderId=");
        sb.append(str4);
        sb.append(", supportNumber=");
        sb.append(str5);
        sb.append(", supportUrl=");
        sb.append(str6);
        sb.append(", appParameterValueOverride=");
        sb.append(str7);
        sb.append(", appUrl=");
        sb.append(str8);
        sb.append(", defaultSmdpAddress=");
        sb.append(str9);
        sb.append(", voiceTwinningEnabled=");
        sb.append(z);
        sb.append(", messageTwinningEnabled=");
        sb.append(z8);
        sb.append(", carrierAdditionalAppName=");
        sb.append(str12);
        sb.append(", carrierAdditionalAppPackage=");
        sb.append(str11);
        sb.append(", rebootNeeded=");
        sb.append(z7);
        sb.append(", companionIdInAuth=");
        sb.append(z6);
        sb.append(", issuerIdentifiers=");
        sb.append(string6);
        sb.append(", checkEligibilityWithoutAuth=");
        sb.append(z5);
        sb.append(", carrierAdditionalServicePackage=");
        sb.append(str10);
        sb.append(", manageSubscriptionSupported=");
        sb.append(z4);
        sb.append(", cellularOnlyAccess=");
        sb.append(z3);
        sb.append(", carrierAdditionalAppPreinstalled=");
        sb.append(z2);
        sb.append(", httpFixedLength=");
        sb.append(z9);
        sb.append(", operatorId=");
        sb.append(str13);
        sb.append(", operatorName=");
        sb.append(str16);
        sb.append(", serviceProviderName=");
        sb.append(str15);
        sb.append(", pollingOverride=");
        sb.append(i2);
        sb.append(", companionServices=");
        sb.append(string7);
        sb.append(", ts43Version=");
        sb.append(str14);
        sb.append("}");
        return sb.toString();
    }
}
