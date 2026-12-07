package com.google.android.libraries.wear.companion.remoteevent;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteevent/ChargingErrorType;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "java.com.google.android.libraries.wear.companion.remoteevent_remoteevent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ChargingErrorType {
    public static final zzd zza;
    public static final ChargingErrorType zzb;
    public static final ChargingErrorType zzc;
    public static final ChargingErrorType zzd;
    public static final ChargingErrorType zze;
    public static final ChargingErrorType zzf;
    private static final /* synthetic */ ChargingErrorType[] zzh;
    private static final /* synthetic */ EnumEntries zzi;
    private final int zzg;

    static {
        ChargingErrorType chargingErrorType = new ChargingErrorType("CHARGING_ERROR_TYPE_UNKNOWN", 0, 0);
        zzb = chargingErrorType;
        ChargingErrorType chargingErrorType2 = new ChargingErrorType("CHARGING_ERROR_TYPE_NO_ERROR", 1, 1);
        zzc = chargingErrorType2;
        ChargingErrorType chargingErrorType3 = new ChargingErrorType("CHARGING_ERROR_TYPE_MOISTURE", 2, 2);
        zzd = chargingErrorType3;
        ChargingErrorType chargingErrorType4 = new ChargingErrorType("CHARGING_ERROR_TYPE_MISALIGNED_CHARGER", 3, 3);
        zze = chargingErrorType4;
        ChargingErrorType chargingErrorType5 = new ChargingErrorType("CHARGING_ERROR_TYPE_UNSUPPORTED_CHARGER", 4, 4);
        zzf = chargingErrorType5;
        ChargingErrorType[] chargingErrorTypeArr = {chargingErrorType, chargingErrorType2, chargingErrorType3, chargingErrorType4, chargingErrorType5};
        zzh = chargingErrorTypeArr;
        zzi = EnumEntriesKt.enumEntries(chargingErrorTypeArr);
        zza = new zzd(null);
    }

    private ChargingErrorType(String str, int i, int i2) {
        this.zzg = i2;
    }

    public static ChargingErrorType[] values() {
        return (ChargingErrorType[]) zzh.clone();
    }

    public static EnumEntries zzb() {
        return zzi;
    }

    /* renamed from: zza, reason: from getter */
    public final int getZzg() {
        return this.zzg;
    }
}
