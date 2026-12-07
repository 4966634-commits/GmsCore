package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/EmulatorData;", "", "identifier", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getName", "id", "getId", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "Companion", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EmulatorData {

    /* renamed from: zza, reason: from toString */
    private final String identifier;

    /* renamed from: zzb, reason: from toString */
    private final String name;
    private final String zzc;

    public EmulatorData(String identifier, String str) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.name = str;
        this.zzc = (true == StringsKt.startsWith$default(identifier, "EmulatorAddr-", false, 2, (Object) null) ? "" : "EmulatorAddr-").concat(String.valueOf(identifier));
    }

    public static /* synthetic */ EmulatorData copy$default(EmulatorData emulatorData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emulatorData.identifier;
        }
        if ((i & 2) != 0) {
            str2 = emulatorData.name;
        }
        return emulatorData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final EmulatorData copy(String identifier, String name) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new EmulatorData(identifier, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmulatorData)) {
            return false;
        }
        EmulatorData emulatorData = (EmulatorData) other;
        return Intrinsics.areEqual(this.identifier, emulatorData.identifier) && Intrinsics.areEqual(this.name, emulatorData.name);
    }

    /* renamed from: getId, reason: from getter */
    public final String getZzc() {
        return this.zzc;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.identifier.hashCode() * 31;
        String str = this.name;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.identifier;
        int length = String.valueOf(str).length();
        String str2 = this.name;
        StringBuilder sb = new StringBuilder(length + 31 + String.valueOf(str2).length() + 1);
        sb.append("EmulatorData(identifier=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ EmulatorData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
