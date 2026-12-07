package com.google.android.libraries.wear.companion.esim.provisioning;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/ProvisioningMethod;", "", "<init>", "(Ljava/lang/String;I)V", "QR_CODE", "FI", "ODSA", "DEFAULT_SMDP_SMDS", "java.com.google.android.libraries.wear.companion.esim.provisioning_provisioning"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ProvisioningMethod {
    public static final ProvisioningMethod DEFAULT_SMDP_SMDS;
    public static final ProvisioningMethod FI;
    public static final ProvisioningMethod ODSA;
    public static final ProvisioningMethod QR_CODE;
    private static final /* synthetic */ ProvisioningMethod[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ProvisioningMethod provisioningMethod = new ProvisioningMethod("QR_CODE", 0);
        QR_CODE = provisioningMethod;
        ProvisioningMethod provisioningMethod2 = new ProvisioningMethod("FI", 1);
        FI = provisioningMethod2;
        ProvisioningMethod provisioningMethod3 = new ProvisioningMethod("ODSA", 2);
        ODSA = provisioningMethod3;
        ProvisioningMethod provisioningMethod4 = new ProvisioningMethod("DEFAULT_SMDP_SMDS", 3);
        DEFAULT_SMDP_SMDS = provisioningMethod4;
        ProvisioningMethod[] provisioningMethodArr = {provisioningMethod, provisioningMethod2, provisioningMethod3, provisioningMethod4};
        zza = provisioningMethodArr;
        zzb = EnumEntriesKt.enumEntries(provisioningMethodArr);
    }

    private ProvisioningMethod(String str, int i) {
    }

    public static EnumEntries<ProvisioningMethod> getEntries() {
        return zzb;
    }

    public static ProvisioningMethod valueOf(String str) {
        return (ProvisioningMethod) Enum.valueOf(ProvisioningMethod.class, str);
    }

    public static ProvisioningMethod[] values() {
        return (ProvisioningMethod[]) zza.clone();
    }
}
