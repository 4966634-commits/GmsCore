package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/ActivationError;", "", "reason", "Lcom/google/android/libraries/wear/companion/esim/ActivationError$Reason;", "euiccError", "Lcom/google/android/libraries/wear/companion/esim/EuiccError;", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/ActivationError$Reason;Lcom/google/android/libraries/wear/companion/esim/EuiccError;)V", "getReason", "()Lcom/google/android/libraries/wear/companion/esim/ActivationError$Reason;", "getEuiccError", "()Lcom/google/android/libraries/wear/companion/esim/EuiccError;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "Reason", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActivationError {

    /* renamed from: zza, reason: from toString */
    private final Reason reason;

    /* renamed from: zzb, reason: from toString */
    private final EuiccError euiccError;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/ActivationError$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Reason {
        public static final Reason zza;
        public static final Reason zzb;
        public static final Reason zzc;
        public static final Reason zzd;
        public static final Reason zze;
        public static final Reason zzf;
        public static final Reason zzg;
        public static final Reason zzh;
        private static final /* synthetic */ Reason[] zzi;
        private static final /* synthetic */ EnumEntries zzj;

        static {
            Reason reason = new Reason("DEVICE_NOT_FOUND", 0);
            zza = reason;
            Reason reason2 = new Reason("DEVICE_CONNECTION_ERROR", 1);
            zzb = reason2;
            Reason reason3 = new Reason("PROFILE_NOT_FOUND", 2);
            zzc = reason3;
            Reason reason4 = new Reason("EUICC_ERROR", 3);
            zzd = reason4;
            Reason reason5 = new Reason("SERVER_ERROR", 4);
            zze = reason5;
            Reason reason6 = new Reason("AUTHENTICATION_REQUIRED", 5);
            zzf = reason6;
            Reason reason7 = new Reason("CELLULAR_DATA_REQUIRED", 6);
            zzg = reason7;
            Reason reason8 = new Reason("INTERNAL_FAILURE", 7);
            zzh = reason8;
            Reason[] reasonArr = {reason, reason2, reason3, reason4, reason5, reason6, reason7, reason8};
            zzi = reasonArr;
            zzj = EnumEntriesKt.enumEntries(reasonArr);
        }

        private Reason(String str, int i) {
        }

        public static Reason[] values() {
            return (Reason[]) zzi.clone();
        }
    }

    public ActivationError(Reason reason, EuiccError euiccError) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
        this.euiccError = euiccError;
    }

    public static /* synthetic */ ActivationError copy$default(ActivationError activationError, Reason reason, EuiccError euiccError, int i, Object obj) {
        if ((i & 1) != 0) {
            reason = activationError.reason;
        }
        if ((i & 2) != 0) {
            euiccError = activationError.euiccError;
        }
        return activationError.copy(reason, euiccError);
    }

    /* renamed from: component1, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    /* renamed from: component2, reason: from getter */
    public final EuiccError getEuiccError() {
        return this.euiccError;
    }

    public final ActivationError copy(Reason reason, EuiccError euiccError) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new ActivationError(reason, euiccError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivationError)) {
            return false;
        }
        ActivationError activationError = (ActivationError) other;
        return this.reason == activationError.reason && Intrinsics.areEqual(this.euiccError, activationError.euiccError);
    }

    public final EuiccError getEuiccError() {
        return this.euiccError;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public int hashCode() {
        int iHashCode = this.reason.hashCode() * 31;
        EuiccError euiccError = this.euiccError;
        return iHashCode + (euiccError == null ? 0 : euiccError.hashCode());
    }

    public String toString() {
        Reason reason = this.reason;
        int length = String.valueOf(reason).length();
        EuiccError euiccError = this.euiccError;
        StringBuilder sb = new StringBuilder(length + 36 + String.valueOf(euiccError).length() + 1);
        sb.append("ActivationError(reason=");
        sb.append(reason);
        sb.append(", euiccError=");
        sb.append(euiccError);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ActivationError(Reason reason, EuiccError euiccError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reason, (i & 2) != 0 ? null : euiccError);
    }
}
