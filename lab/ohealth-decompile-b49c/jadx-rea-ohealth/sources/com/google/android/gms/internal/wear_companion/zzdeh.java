package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdeh implements com.google.android.libraries.wear.companion.esim.carrier.zzf {
    public static final zzdeg zzb = new zzdeg(null);
    private static final String[] zzj = zzbni.zza(zzdgx.zza(), "[CarrierConfigProvider]");
    private final TelephonyManager zzc;
    private final zzdjm zzd;
    private Configuration zze;
    private boolean zzf;
    private PhoneSubscription zzg;
    private final Set zzh;
    private Configuration.CompanionService zzi;

    public zzdeh(TelephonyManager telephonyManager, zzdjm esimSetupHelper) {
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(esimSetupHelper, "esimSetupHelper");
        this.zzc = telephonyManager;
        this.zzd = esimSetupHelper;
        this.zzh = new LinkedHashSet();
    }

    private final void zzM(CarrierConfigurations carrierConfigurations) {
        Configuration next;
        Configuration configuration = this.zze;
        if (configuration == null || !zzN(configuration)) {
            TelephonyManager telephonyManager = this.zzc;
            if (telephonyManager.getSimCarrierId() != -1) {
                String[] strArr = zzj;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    int simCarrierId = telephonyManager.getSimCarrierId();
                    StringBuilder sb = new StringBuilder(String.valueOf(simCarrierId).length() + 44);
                    sb.append("Search matching config with sim carrier id: ");
                    sb.append(simCarrierId);
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.i(strArr[0], sb2.toString());
                    }
                }
            } else {
                String[] strArr2 = zzj;
                if (Log.isLoggable(strArr2[0], 4)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                    TelephonyManager telephonyManager2 = this.zzc;
                    String simOperator = telephonyManager2.getSimOperator();
                    String simOperatorName = telephonyManager2.getSimOperatorName();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(simOperator).length() + 81 + String.valueOf(simOperatorName).length() + 1);
                    sb3.append("Search matching carrier config with sim operator mccmnc: ");
                    sb3.append(simOperator);
                    sb3.append(" and sim operator name: ");
                    sb3.append(simOperatorName);
                    sb3.append(" ");
                    for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                        String str4 = strArr2[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb4.append(str4);
                        sb4.append(" ");
                        sb4.append(str3);
                        Log.i(strArr2[0], sb4.toString());
                    }
                }
            }
            ImmutableList<Configuration> configs = carrierConfigurations.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            Iterator<Configuration> it = configs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Configuration configuration2 = next;
                Intrinsics.checkNotNull(configuration2);
                if (zzN(configuration2)) {
                    break;
                }
            }
            Configuration defaultInstance = next;
            if (defaultInstance == null) {
                defaultInstance = Configuration.getDefaultInstance();
            }
            this.zze = defaultInstance;
            String[] strArr3 = zzj;
            String str5 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                Configuration configuration3 = this.zze;
                new StringBuilder(String.valueOf(configuration3).length() + 21);
                Objects.toString(configuration3);
                for (String str6 : StringsKt.chunked("Using carrier config:".concat(String.valueOf(configuration3)), length3)) {
                    String str7 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb5.append(str7);
                    sb5.append(" ");
                    sb5.append(str6);
                    Log.d(strArr3[0], sb5.toString());
                }
            }
            Iterator it2 = this.zzh.iterator();
            while (it2.hasNext()) {
                ((Function0) it2.next()).invoke();
            }
        }
    }

    @TargetApi(28)
    private final boolean zzN(Configuration configuration) {
        TelephonyManager telephonyManager = this.zzc;
        if (telephonyManager.getSimCarrierId() != -1) {
            return telephonyManager.getSimCarrierId() == configuration.getCarrierId();
        }
        ImmutableList<String> serviceProviderNames = configuration.getServiceProviderNames();
        TelephonyManager telephonyManager2 = this.zzc;
        if (serviceProviderNames.contains(telephonyManager2.getSimOperatorName())) {
            return configuration.getMccmncTuples().contains(telephonyManager2.getSimOperator()) || configuration.getCarrierId() == 1989;
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzA() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getCarrierAdditionalServicePackage();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzB() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getCarrierAdditionalAppPreinstalled();
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final List zzC() {
        ImmutableList<String> issuerIdentifiers;
        Configuration configuration = this.zze;
        return (configuration == null || (issuerIdentifiers = configuration.getIssuerIdentifiers()) == null) ? CollectionsKt.emptyList() : issuerIdentifiers;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    @SuppressLint({"MissingPermission"})
    public final int zzD() {
        PhoneSubscription phoneSubscription;
        if (this.zzf || (phoneSubscription = this.zzg) == null) {
            return 0;
        }
        return phoneSubscription.getSimSlotIndex();
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final Object zzE() {
        PhoneSubscription phoneSubscription = this.zzg;
        String string = phoneSubscription != null ? Integer.valueOf(phoneSubscription.getSubscriptionId()).toString() : null;
        return (string == null || StringsKt.isBlank(string) || Intrinsics.areEqual(string, "-1")) ? Result.INSTANCE.createFailure(Unit.INSTANCE) : string;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final void zzF(CarrierConfigurations configs, PhoneSubscription phoneSubscription) {
        Configuration next;
        Intrinsics.checkNotNullParameter(configs, "configs");
        String[] strArr = zzj;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            boolean z = this.zzf;
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 40);
            sb.append("Updating configuration: usingTestConfig=");
            sb.append(z);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        if (this.zzf) {
            return;
        }
        if (phoneSubscription == null) {
            zzM(configs);
            return;
        }
        if (Intrinsics.areEqual(this.zzg, phoneSubscription)) {
            return;
        }
        ImmutableList<Configuration> configs2 = configs.getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs2, "getConfigs(...)");
        Iterator<Configuration> it = configs2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Configuration configuration = next;
            zzdjm zzdjmVar = this.zzd;
            Intrinsics.checkNotNull(configuration);
            if (zzdjmVar.zzp(configuration, phoneSubscription)) {
                break;
            }
        }
        Configuration configuration2 = next;
        if (configuration2 != null) {
            this.zze = configuration2;
            this.zzg = phoneSubscription;
            String str4 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                Configuration configuration3 = this.zze;
                for (String str5 : StringsKt.chunked("Using carrier config for ".concat(String.valueOf(configuration3 != null ? configuration3.getDisplayName() : null)), length2)) {
                    String str6 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.d(strArr[0], sb3.toString());
                }
            }
            if (Log.isLoggable(strArr[0], 3)) {
                int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                Configuration configuration4 = this.zze;
                new StringBuilder(String.valueOf(configuration4).length() + 21);
                Objects.toString(configuration4);
                for (String str7 : StringsKt.chunked("Using carrier config:".concat(String.valueOf(configuration4)), length3)) {
                    String str8 = strArr[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb4.append(str8);
                    sb4.append(" ");
                    sb4.append(str7);
                    Log.d(strArr[0], sb4.toString());
                }
            }
        } else {
            this.zze = Configuration.getDefaultInstance();
            this.zzg = null;
            if (Log.isLoggable(strArr[0], 5)) {
                int length4 = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(phoneSubscription.toString().length() + 38);
                phoneSubscription.toString();
                for (String str9 : StringsKt.chunked("No matching carrier configuration for ".concat(phoneSubscription.toString()), length4)) {
                    String str10 = strArr[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                    sb5.append(str10);
                    sb5.append(" ");
                    sb5.append(str9);
                    Log.w(strArr[0], sb5.toString());
                }
            }
        }
        Iterator it2 = this.zzh.iterator();
        while (it2.hasNext()) {
            ((Function0) it2.next()).invoke();
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final void zzG(Configuration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String[] strArr = zzj;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(config.toString().length() + 27);
            config.toString();
            for (String str : StringsKt.chunked("Test config is set! Config=".concat(config.toString()), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zze = config;
        this.zzf = true;
        Iterator it = this.zzh.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzH() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final void zzI() {
        this.zze = null;
        this.zzg = null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzJ() {
        Configuration configuration = this.zze;
        String ts43Version = configuration != null ? configuration.getTs43Version() : null;
        return (ts43Version == null || ts43Version.length() == 0) ? "6.1" : ts43Version;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final Object zzK(Configuration.CompanionService companionService) {
        ImmutableList<Configuration.CompanionService> companionServices;
        Intrinsics.checkNotNullParameter(companionService, "companionService");
        Configuration configuration = this.zze;
        if (configuration == null || (companionServices = configuration.getCompanionServices()) == null || !companionServices.contains(companionService)) {
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
        this.zzi = companionService;
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final Configuration.CompanionService zzL() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("Carrier Configuration:");
        writer.zzb(writer.zza() + 1);
        try {
            writer.print("Carrier Id: ");
            writer.println(zzc());
            writer.print("Carrier Name: ");
            writer.println(zzf());
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final Configuration zzb() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final int zzc() {
        int carrierId;
        Configuration configuration = this.zze;
        if (configuration == null || (carrierId = configuration.getCarrierId()) <= 0) {
            return -1;
        }
        return carrierId;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final List zzd() {
        ImmutableList<String> mccmncTuples;
        Configuration configuration = this.zze;
        return (configuration == null || (mccmncTuples = configuration.getMccmncTuples()) == null) ? CollectionsKt.emptyList() : mccmncTuples;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final List zze() {
        ImmutableList<String> serviceProviderNames;
        Configuration configuration = this.zze;
        return (configuration == null || (serviceProviderNames = configuration.getServiceProviderNames()) == null) ? CollectionsKt.emptyList() : serviceProviderNames;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzf() {
        String displayName;
        Configuration configuration = this.zze;
        return (configuration == null || (displayName = configuration.getDisplayName()) == null) ? "" : displayName;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final Uri zzg() {
        Configuration configuration = this.zze;
        String supportNumber = configuration != null ? configuration.getSupportNumber() : null;
        if (supportNumber == null || supportNumber.length() == 0) {
            return null;
        }
        return Uri.parse("tel:".concat(String.valueOf(supportNumber)));
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzh() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getSupportUrl();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzi() {
        ImmutableList<Configuration.SetupMechanism> setupMechanisms;
        Configuration configuration = this.zze;
        if (configuration == null || (setupMechanisms = configuration.getSetupMechanisms()) == null) {
            return false;
        }
        return setupMechanisms.contains(Configuration.SetupMechanism.QR_CODE);
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzj() {
        ImmutableList<Configuration.SetupMechanism> setupMechanisms;
        Configuration configuration = this.zze;
        if (configuration == null || (setupMechanisms = configuration.getSetupMechanisms()) == null) {
            return false;
        }
        return setupMechanisms.contains(Configuration.SetupMechanism.ODSA);
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzk() {
        Configuration configuration;
        ImmutableList<Configuration.SetupMechanism> setupMechanisms;
        String strZzm = zzm();
        return (strZzm == null || StringsKt.isBlank(strZzm) || (configuration = this.zze) == null || (setupMechanisms = configuration.getSetupMechanisms()) == null || !setupMechanisms.contains(Configuration.SetupMechanism.DEFAULT_SMDP)) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzl() {
        ImmutableList<Configuration.SetupMechanism> setupMechanisms;
        Configuration configuration = this.zze;
        if (configuration == null || (setupMechanisms = configuration.getSetupMechanisms()) == null) {
            return false;
        }
        return setupMechanisms.contains(Configuration.SetupMechanism.DEFAULT_SMDS);
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzm() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getDefaultSmdpAddress();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzn() {
        String essEndpointUrl;
        Configuration configuration = this.zze;
        return (configuration == null || (essEndpointUrl = configuration.getEssEndpointUrl()) == null) ? "" : essEndpointUrl;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final List zzo() {
        ImmutableList<String> whitelistedUrls;
        Configuration configuration = this.zze;
        return (configuration == null || (whitelistedUrls = configuration.getWhitelistedUrls()) == null) ? CollectionsKt.emptyList() : whitelistedUrls;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzp() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getCheckEligibilityWithoutAuth();
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzq() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getCellularOnlyAccess();
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final List zzr() {
        ImmutableList<Configuration.AuthenticationMechanism> authMechanisms;
        Configuration configuration = this.zze;
        return (configuration == null || (authMechanisms = configuration.getAuthMechanisms()) == null) ? CollectionsKt.emptyList() : authMechanisms;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzs() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getVoiceTwinningEnabled();
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzt() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getMessageTwinningEnabled();
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final com.google.android.libraries.wear.companion.esim.carrier.zzg zzu() {
        Configuration configuration = this.zze;
        String specification = configuration != null ? configuration.getSpecification() : null;
        if (specification != null) {
            switch (specification.hashCode()) {
                case -2008533200:
                    if (specification.equals("MVS_V1")) {
                        return com.google.android.libraries.wear.companion.esim.carrier.zzg.zzc;
                    }
                    break;
                case -765372454:
                    if (specification.equals("Samsung")) {
                        return com.google.android.libraries.wear.companion.esim.carrier.zzg.zze;
                    }
                    break;
                case -333246148:
                    if (specification.equals("TS43_V1")) {
                        return com.google.android.libraries.wear.companion.esim.carrier.zzg.zzb;
                    }
                    break;
                case 1192062822:
                    if (specification.equals("Ericsson")) {
                        return com.google.android.libraries.wear.companion.esim.carrier.zzg.zzd;
                    }
                    break;
            }
        }
        return com.google.android.libraries.wear.companion.esim.carrier.zzg.zza;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzv() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getFcmSenderId();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final boolean zzw() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getRebootNeeded();
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzx() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getAppParameterValueOverride();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzy() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getCarrierAdditionalAppName();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.zzf
    public final String zzz() {
        Configuration configuration = this.zze;
        if (configuration != null) {
            return configuration.getCarrierAdditionalAppPackage();
        }
        return null;
    }
}
