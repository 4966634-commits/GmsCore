package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/EuiccError;", "", "reason", "Lcom/google/android/libraries/wear/companion/esim/EuiccError$Reason;", "detailedCode", "", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/EuiccError$Reason;Ljava/lang/String;)V", "getReason", "()Lcom/google/android/libraries/wear/companion/esim/EuiccError$Reason;", "getDetailedCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "Reason", "Companion", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EuiccError {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: zza, reason: from toString */
    private final Reason reason;

    /* renamed from: zzb, reason: from toString */
    private final String detailedCode;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/EuiccError$Companion;", "", "<init>", "()V", "of", "Lcom/google/android/libraries/wear/companion/esim/EuiccError;", "detailedCode", "", "decodeSubjectAndReasonCode", "", "code", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        private final String zzc(int i) {
            zza zzaVar = zza.zza;
            String strJoinToString$default = CollectionsKt.joinToString$default((Iterable) zzaVar.invoke(Integer.valueOf(i >> 12)), ".", null, null, 0, null, null, 62, null);
            String strJoinToString$default2 = CollectionsKt.joinToString$default((Iterable) zzaVar.invoke(Integer.valueOf(i & 4095)), ".", null, null, 0, null, null, 62, null);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 2 + String.valueOf(strJoinToString$default2).length());
            sb.append(strJoinToString$default);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(strJoinToString$default2);
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List zzd(int i) {
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{8, 4, 0});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((i >> ((Number) it.next()).intValue()) & 15));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).intValue() != 0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final EuiccError zza(int i) {
            int i2 = 16777215 & i;
            int i3 = i >> 24;
            int i4 = 2;
            String str = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            Object[] objArr13 = 0;
            if (i3 != 2) {
                if (i3 != 5) {
                    if (i3 != 6) {
                        if (i3 != 7) {
                            if (i3 != 9) {
                                if (i3 == 10) {
                                    return new EuiccError(Reason.SMDP_ERROR, zzc(i2));
                                }
                            } else {
                                if (i2 == 10013) {
                                    return new EuiccError(Reason.PROFILE_UNAVAILABLE, objArr10 == true ? 1 : 0, i4, objArr9 == true ? 1 : 0);
                                }
                                if (i2 == 10014) {
                                    return new EuiccError(Reason.NO_DATA_CONNECTIVITY, objArr12 == true ? 1 : 0, i4, objArr11 == true ? 1 : 0);
                                }
                            }
                        } else if (i2 == 10004) {
                            return new EuiccError(Reason.INSUFFICIENT_MEMORY, objArr8 == true ? 1 : 0, i4, objArr7 == true ? 1 : 0);
                        }
                    } else if (i2 == 10003) {
                        return new EuiccError(Reason.INCOMPATIBLE_CARRIER, objArr6 == true ? 1 : 0, i4, objArr5 == true ? 1 : 0);
                    }
                } else if (i2 == 10003) {
                    return new EuiccError(Reason.INCOMPATIBLE_CARRIER, objArr4 == true ? 1 : 0, i4, objArr3 == true ? 1 : 0);
                }
            } else if (i2 == 10005) {
                return new EuiccError(Reason.TIME_OUT, objArr2 == true ? 1 : 0, i4, objArr == true ? 1 : 0);
            }
            return new EuiccError(Reason.INTERNAL_FAILURE, str, i4, objArr13 == true ? 1 : 0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/EuiccError$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "NO_DATA_CONNECTIVITY", "INCOMPATIBLE_CARRIER", "TIME_OUT", "SMDP_ERROR", "PROFILE_UNAVAILABLE", "INSUFFICIENT_MEMORY", "INTERNAL_FAILURE", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Reason {
        public static final Reason INCOMPATIBLE_CARRIER;
        public static final Reason INSUFFICIENT_MEMORY;
        public static final Reason INTERNAL_FAILURE;
        public static final Reason NO_DATA_CONNECTIVITY;
        public static final Reason PROFILE_UNAVAILABLE;
        public static final Reason SMDP_ERROR;
        public static final Reason TIME_OUT;
        private static final /* synthetic */ Reason[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Reason reason = new Reason("NO_DATA_CONNECTIVITY", 0);
            NO_DATA_CONNECTIVITY = reason;
            Reason reason2 = new Reason("INCOMPATIBLE_CARRIER", 1);
            INCOMPATIBLE_CARRIER = reason2;
            Reason reason3 = new Reason("TIME_OUT", 2);
            TIME_OUT = reason3;
            Reason reason4 = new Reason("SMDP_ERROR", 3);
            SMDP_ERROR = reason4;
            Reason reason5 = new Reason("PROFILE_UNAVAILABLE", 4);
            PROFILE_UNAVAILABLE = reason5;
            Reason reason6 = new Reason("INSUFFICIENT_MEMORY", 5);
            INSUFFICIENT_MEMORY = reason6;
            Reason reason7 = new Reason("INTERNAL_FAILURE", 6);
            INTERNAL_FAILURE = reason7;
            Reason[] reasonArr = {reason, reason2, reason3, reason4, reason5, reason6, reason7};
            zza = reasonArr;
            zzb = EnumEntriesKt.enumEntries(reasonArr);
        }

        private Reason(String str, int i) {
        }

        public static EnumEntries<Reason> getEntries() {
            return zzb;
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) zza.clone();
        }
    }

    public EuiccError(Reason reason, String detailedCode) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(detailedCode, "detailedCode");
        this.reason = reason;
        this.detailedCode = detailedCode;
    }

    public static /* synthetic */ EuiccError copy$default(EuiccError euiccError, Reason reason, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            reason = euiccError.reason;
        }
        if ((i & 2) != 0) {
            str = euiccError.detailedCode;
        }
        return euiccError.copy(reason, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDetailedCode() {
        return this.detailedCode;
    }

    public final EuiccError copy(Reason reason, String detailedCode) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(detailedCode, "detailedCode");
        return new EuiccError(reason, detailedCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EuiccError)) {
            return false;
        }
        EuiccError euiccError = (EuiccError) other;
        return this.reason == euiccError.reason && Intrinsics.areEqual(this.detailedCode, euiccError.detailedCode);
    }

    public final String getDetailedCode() {
        return this.detailedCode;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public int hashCode() {
        return (this.reason.hashCode() * 31) + this.detailedCode.hashCode();
    }

    public String toString() {
        Reason reason = this.reason;
        int length = String.valueOf(reason).length();
        String str = this.detailedCode;
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(str).length() + 1);
        sb.append("EuiccError(reason=");
        sb.append(reason);
        sb.append(", detailedCode=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ EuiccError(Reason reason, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reason, (i & 2) != 0 ? "" : str);
    }
}
