package com.google.android.libraries.wear.companion.esim.carrier;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
final class zzc extends Configuration.Builder {
    private boolean zzA;
    private boolean zzB;
    private String zzC;
    private String zzD;
    private String zzE;
    private int zzF;
    private ImmutableList zzG;
    private String zzH;
    private short zzI;
    private String zza;
    private int zzb;
    private ImmutableList zzc;
    private ImmutableList zzd;
    private String zze;
    private ImmutableList zzf;
    private ImmutableList zzg;
    private String zzh;
    private ImmutableList zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private String zzn;
    private String zzo;
    private boolean zzp;
    private boolean zzq;
    private String zzr;
    private String zzs;
    private boolean zzt;
    private boolean zzu;
    private ImmutableList zzv;
    private boolean zzw;
    private String zzx;
    private boolean zzy;
    private boolean zzz;

    public zzc() {
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration build() {
        String str;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        String str2;
        ImmutableList immutableList3;
        ImmutableList immutableList4;
        String str3;
        ImmutableList immutableList5;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        ImmutableList immutableList6;
        String str12;
        String str13;
        String str14;
        String str15;
        ImmutableList immutableList7;
        String str16;
        if (this.zzI == 2047 && (str = this.zza) != null && (immutableList = this.zzc) != null && (immutableList2 = this.zzd) != null && (str2 = this.zze) != null && (immutableList3 = this.zzf) != null && (immutableList4 = this.zzg) != null && (str3 = this.zzh) != null && (immutableList5 = this.zzi) != null && (str4 = this.zzj) != null && (str5 = this.zzk) != null && (str6 = this.zzl) != null && (str7 = this.zzm) != null && (str8 = this.zzn) != null && (str9 = this.zzo) != null && (str10 = this.zzr) != null && (str11 = this.zzs) != null && (immutableList6 = this.zzv) != null && (str12 = this.zzx) != null && (str13 = this.zzC) != null && (str14 = this.zzD) != null && (str15 = this.zzE) != null && (immutableList7 = this.zzG) != null && (str16 = this.zzH) != null) {
            return new zzd(str, this.zzb, immutableList, immutableList2, str2, immutableList3, immutableList4, str3, immutableList5, str4, str5, str6, str7, str8, str9, this.zzp, this.zzq, str10, str11, this.zzt, this.zzu, immutableList6, this.zzw, str12, this.zzy, this.zzz, this.zzA, this.zzB, str13, str14, str15, this.zzF, immutableList7, str16, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" specification");
        }
        if ((this.zzI & 1) == 0) {
            sb.append(" carrierId");
        }
        if (this.zzc == null) {
            sb.append(" serviceProviderNames");
        }
        if (this.zzd == null) {
            sb.append(" mccmncTuples");
        }
        if (this.zze == null) {
            sb.append(" displayName");
        }
        if (this.zzf == null) {
            sb.append(" setupMechanisms");
        }
        if (this.zzg == null) {
            sb.append(" authMechanisms");
        }
        if (this.zzh == null) {
            sb.append(" essEndpointUrl");
        }
        if (this.zzi == null) {
            sb.append(" whitelistedUrls");
        }
        if (this.zzj == null) {
            sb.append(" fcmSenderId");
        }
        if (this.zzk == null) {
            sb.append(" supportNumber");
        }
        if (this.zzl == null) {
            sb.append(" supportUrl");
        }
        if (this.zzm == null) {
            sb.append(" appParameterValueOverride");
        }
        if (this.zzn == null) {
            sb.append(" appUrl");
        }
        if (this.zzo == null) {
            sb.append(" defaultSmdpAddress");
        }
        if ((this.zzI & 2) == 0) {
            sb.append(" voiceTwinningEnabled");
        }
        if ((this.zzI & 4) == 0) {
            sb.append(" messageTwinningEnabled");
        }
        if (this.zzr == null) {
            sb.append(" carrierAdditionalAppName");
        }
        if (this.zzs == null) {
            sb.append(" carrierAdditionalAppPackage");
        }
        if ((this.zzI & 8) == 0) {
            sb.append(" rebootNeeded");
        }
        if ((this.zzI & 16) == 0) {
            sb.append(" companionIdInAuth");
        }
        if (this.zzv == null) {
            sb.append(" issuerIdentifiers");
        }
        if ((this.zzI & 32) == 0) {
            sb.append(" checkEligibilityWithoutAuth");
        }
        if (this.zzx == null) {
            sb.append(" carrierAdditionalServicePackage");
        }
        if ((this.zzI & 64) == 0) {
            sb.append(" manageSubscriptionSupported");
        }
        if ((this.zzI & 128) == 0) {
            sb.append(" cellularOnlyAccess");
        }
        if ((this.zzI & 256) == 0) {
            sb.append(" carrierAdditionalAppPreinstalled");
        }
        if ((this.zzI & 512) == 0) {
            sb.append(" httpFixedLength");
        }
        if (this.zzC == null) {
            sb.append(" operatorId");
        }
        if (this.zzD == null) {
            sb.append(" operatorName");
        }
        if (this.zzE == null) {
            sb.append(" serviceProviderName");
        }
        if ((this.zzI & SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL) == 0) {
            sb.append(" pollingOverride");
        }
        if (this.zzG == null) {
            sb.append(" companionServices");
        }
        if (this.zzH == null) {
            sb.append(" ts43Version");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setAppParameterValueOverride(String str) {
        if (str == null) {
            throw new NullPointerException("Null appParameterValueOverride");
        }
        this.zzm = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setAppUrl(String str) {
        if (str == null) {
            throw new NullPointerException("Null appUrl");
        }
        this.zzn = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCarrierAdditionalAppName(String str) {
        if (str == null) {
            throw new NullPointerException("Null carrierAdditionalAppName");
        }
        this.zzr = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCarrierAdditionalAppPackage(String str) {
        if (str == null) {
            throw new NullPointerException("Null carrierAdditionalAppPackage");
        }
        this.zzs = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCarrierAdditionalAppPreinstalled(boolean z) {
        this.zzA = z;
        this.zzI = (short) (this.zzI | 256);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCarrierAdditionalServicePackage(String str) {
        if (str == null) {
            throw new NullPointerException("Null carrierAdditionalServicePackage");
        }
        this.zzx = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCarrierId(int i) {
        this.zzb = i;
        this.zzI = (short) (this.zzI | 1);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCellularOnlyAccess(boolean z) {
        this.zzz = z;
        this.zzI = (short) (this.zzI | 128);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCheckEligibilityWithoutAuth(boolean z) {
        this.zzw = z;
        this.zzI = (short) (this.zzI | 32);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCompanionIdInAuth(boolean z) {
        this.zzu = z;
        this.zzI = (short) (this.zzI | 16);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setCompanionServices(ImmutableList<Configuration.CompanionService> immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null companionServices");
        }
        this.zzG = immutableList;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setDefaultSmdpAddress(String str) {
        if (str == null) {
            throw new NullPointerException("Null defaultSmdpAddress");
        }
        this.zzo = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setDisplayName(String str) {
        if (str == null) {
            throw new NullPointerException("Null displayName");
        }
        this.zze = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setEssEndpointUrl(String str) {
        if (str == null) {
            throw new NullPointerException("Null essEndpointUrl");
        }
        this.zzh = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setFcmSenderId(String str) {
        if (str == null) {
            throw new NullPointerException("Null fcmSenderId");
        }
        this.zzj = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setHttpFixedLength(boolean z) {
        this.zzB = z;
        this.zzI = (short) (this.zzI | 512);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setManageSubscriptionSupported(boolean z) {
        this.zzy = z;
        this.zzI = (short) (this.zzI | 64);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setMessageTwinningEnabled(boolean z) {
        this.zzq = z;
        this.zzI = (short) (this.zzI | 4);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setOperatorId(String str) {
        if (str == null) {
            throw new NullPointerException("Null operatorId");
        }
        this.zzC = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setOperatorName(String str) {
        if (str == null) {
            throw new NullPointerException("Null operatorName");
        }
        this.zzD = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setPollingOverride(int i) {
        this.zzF = i;
        this.zzI = (short) (this.zzI | SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setRebootNeeded(boolean z) {
        this.zzt = z;
        this.zzI = (short) (this.zzI | 8);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setServiceProviderName(String str) {
        if (str == null) {
            throw new NullPointerException("Null serviceProviderName");
        }
        this.zzE = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setSpecification(String str) {
        if (str == null) {
            throw new NullPointerException("Null specification");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setSupportNumber(String str) {
        if (str == null) {
            throw new NullPointerException("Null supportNumber");
        }
        this.zzk = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setSupportUrl(String str) {
        if (str == null) {
            throw new NullPointerException("Null supportUrl");
        }
        this.zzl = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setTs43Version(String str) {
        if (str == null) {
            throw new NullPointerException("Null ts43Version");
        }
        this.zzH = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder setVoiceTwinningEnabled(boolean z) {
        this.zzp = z;
        this.zzI = (short) (this.zzI | 2);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder zza(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null serviceProviderNames");
        }
        this.zzc = immutableList;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder zzb(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null mccmncTuples");
        }
        this.zzd = immutableList;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder zzc(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null setupMechanisms");
        }
        this.zzf = immutableList;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder zzd(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null authMechanisms");
        }
        this.zzg = immutableList;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder zze(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null whitelistedUrls");
        }
        this.zzi = immutableList;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.Configuration.Builder
    public final Configuration.Builder zzf(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null issuerIdentifiers");
        }
        this.zzv = immutableList;
        return this;
    }

    public zzc(Configuration configuration) {
        this.zza = configuration.getSpecification();
        this.zzb = configuration.getCarrierId();
        this.zzc = configuration.getServiceProviderNames();
        this.zzd = configuration.getMccmncTuples();
        this.zze = configuration.getDisplayName();
        this.zzf = configuration.getSetupMechanisms();
        this.zzg = configuration.getAuthMechanisms();
        this.zzh = configuration.getEssEndpointUrl();
        this.zzi = configuration.getWhitelistedUrls();
        this.zzj = configuration.getFcmSenderId();
        this.zzk = configuration.getSupportNumber();
        this.zzl = configuration.getSupportUrl();
        this.zzm = configuration.getAppParameterValueOverride();
        this.zzn = configuration.getAppUrl();
        this.zzo = configuration.getDefaultSmdpAddress();
        this.zzp = configuration.getVoiceTwinningEnabled();
        this.zzq = configuration.getMessageTwinningEnabled();
        this.zzr = configuration.getCarrierAdditionalAppName();
        this.zzs = configuration.getCarrierAdditionalAppPackage();
        this.zzt = configuration.getRebootNeeded();
        this.zzu = configuration.getCompanionIdInAuth();
        this.zzv = configuration.getIssuerIdentifiers();
        this.zzw = configuration.getCheckEligibilityWithoutAuth();
        this.zzx = configuration.getCarrierAdditionalServicePackage();
        this.zzy = configuration.getManageSubscriptionSupported();
        this.zzz = configuration.getCellularOnlyAccess();
        this.zzA = configuration.getCarrierAdditionalAppPreinstalled();
        this.zzB = configuration.getHttpFixedLength();
        this.zzC = configuration.getOperatorId();
        this.zzD = configuration.getOperatorName();
        this.zzE = configuration.getServiceProviderName();
        this.zzF = configuration.getPollingOverride();
        this.zzG = configuration.getCompanionServices();
        this.zzH = configuration.getTs43Version();
        this.zzI = (short) 2047;
    }
}
