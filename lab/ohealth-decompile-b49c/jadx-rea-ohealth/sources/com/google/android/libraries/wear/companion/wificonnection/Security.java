package com.google.android.libraries.wear.companion.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/Security;", "", "<init>", "(Ljava/lang/String;I)V", "WEP", "PSK", "EAP", "NONE", "OWE", "SAE", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Security {
    public static final Security EAP;
    public static final Security NONE;
    public static final Security OWE;
    public static final Security PSK;
    public static final Security SAE;
    public static final Security WEP;
    private static final /* synthetic */ Security[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        Security security = new Security("WEP", 0);
        WEP = security;
        Security security2 = new Security("PSK", 1);
        PSK = security2;
        Security security3 = new Security("EAP", 2);
        EAP = security3;
        Security security4 = new Security("NONE", 3);
        NONE = security4;
        Security security5 = new Security("OWE", 4);
        OWE = security5;
        Security security6 = new Security("SAE", 5);
        SAE = security6;
        Security[] securityArr = {security, security2, security3, security4, security5, security6};
        zza = securityArr;
        zzb = EnumEntriesKt.enumEntries(securityArr);
    }

    private Security(String str, int i) {
    }

    public static EnumEntries<Security> getEntries() {
        return zzb;
    }

    public static Security valueOf(String str) {
        return (Security) Enum.valueOf(Security.class, str);
    }

    public static Security[] values() {
        return (Security[]) zza.clone();
    }
}
