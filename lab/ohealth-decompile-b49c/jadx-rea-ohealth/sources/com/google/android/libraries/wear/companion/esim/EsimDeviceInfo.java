package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/EsimDeviceInfo;", "", "eid", "", DBTableConstants.UserBoundDeviceTable.IMEI, "model", DBTableConstants.BloodPressure.MANUFACTURER, "internalModelCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEid", "()Ljava/lang/String;", "getImei", "getModel", "getManufacturer", "getInternalModelCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "Companion", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EsimDeviceInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: zza, reason: from toString */
    private final String eid;

    /* renamed from: zzb, reason: from toString */
    private final String imei;

    /* renamed from: zzc, reason: from toString */
    private final String model;

    /* renamed from: zzd, reason: from toString */
    private final String manufacturer;

    /* renamed from: zze, reason: from toString */
    private final String internalModelCode;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/EsimDeviceInfo$Companion;", "", "<init>", "()V", "isValid", "", "esimDeviceInfo", "Lcom/google/android/libraries/wear/companion/esim/EsimDeviceInfo;", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public final boolean zza(EsimDeviceInfo esimDeviceInfo) {
            return (esimDeviceInfo == null || StringsKt.isBlank(esimDeviceInfo.getImei()) || StringsKt.isBlank(esimDeviceInfo.getEid())) ? false : true;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public EsimDeviceInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ EsimDeviceInfo copy$default(EsimDeviceInfo esimDeviceInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = esimDeviceInfo.eid;
        }
        if ((i & 2) != 0) {
            str2 = esimDeviceInfo.imei;
        }
        if ((i & 4) != 0) {
            str3 = esimDeviceInfo.model;
        }
        if ((i & 8) != 0) {
            str4 = esimDeviceInfo.manufacturer;
        }
        if ((i & 16) != 0) {
            str5 = esimDeviceInfo.internalModelCode;
        }
        String str6 = str5;
        String str7 = str3;
        return esimDeviceInfo.copy(str, str2, str7, str4, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEid() {
        return this.eid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getImei() {
        return this.imei;
    }

    /* renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* renamed from: component4, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInternalModelCode() {
        return this.internalModelCode;
    }

    public final EsimDeviceInfo copy(String eid, String imei, String model, String manufacturer, String internalModelCode) {
        Intrinsics.checkNotNullParameter(eid, "eid");
        Intrinsics.checkNotNullParameter(imei, "imei");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(internalModelCode, "internalModelCode");
        return new EsimDeviceInfo(eid, imei, model, manufacturer, internalModelCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EsimDeviceInfo)) {
            return false;
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) other;
        return Intrinsics.areEqual(this.eid, esimDeviceInfo.eid) && Intrinsics.areEqual(this.imei, esimDeviceInfo.imei) && Intrinsics.areEqual(this.model, esimDeviceInfo.model) && Intrinsics.areEqual(this.manufacturer, esimDeviceInfo.manufacturer) && Intrinsics.areEqual(this.internalModelCode, esimDeviceInfo.internalModelCode);
    }

    public final String getEid() {
        return this.eid;
    }

    public final String getImei() {
        return this.imei;
    }

    public final String getInternalModelCode() {
        return this.internalModelCode;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        return (((((((this.eid.hashCode() * 31) + this.imei.hashCode()) * 31) + this.model.hashCode()) * 31) + this.manufacturer.hashCode()) * 31) + this.internalModelCode.hashCode();
    }

    public String toString() {
        String str = this.eid;
        int length = String.valueOf(str).length();
        String str2 = this.imei;
        int length2 = String.valueOf(str2).length();
        String str3 = this.model;
        int length3 = String.valueOf(str3).length();
        String str4 = this.manufacturer;
        int length4 = String.valueOf(str4).length();
        String str5 = this.internalModelCode;
        StringBuilder sb = new StringBuilder(length + 26 + length2 + 8 + length3 + 15 + length4 + 20 + String.valueOf(str5).length() + 1);
        sb.append("EsimDeviceInfo(eid=");
        sb.append(str);
        sb.append(", imei=");
        sb.append(str2);
        sb.append(", model=");
        sb.append(str3);
        sb.append(", manufacturer=");
        sb.append(str4);
        sb.append(", internalModelCode=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    public EsimDeviceInfo(String eid, String imei, String model, String manufacturer, String internalModelCode) {
        Intrinsics.checkNotNullParameter(eid, "eid");
        Intrinsics.checkNotNullParameter(imei, "imei");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(internalModelCode, "internalModelCode");
        this.eid = eid;
        this.imei = imei;
        this.model = model;
        this.manufacturer = manufacturer;
        this.internalModelCode = internalModelCode;
    }

    public /* synthetic */ EsimDeviceInfo(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == (i & 1) ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }
}
