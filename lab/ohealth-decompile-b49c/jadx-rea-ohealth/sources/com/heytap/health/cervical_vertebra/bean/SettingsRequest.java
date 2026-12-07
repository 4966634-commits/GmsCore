package com.heytap.health.cervical_vertebra.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/cervical_vertebra/bean/SettingsRequest;", "", "type", "", "value", "", "<init>", "(IZ)V", "getType", "()I", "getValue", "()Z", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class SettingsRequest {
    private final int type;
    private final boolean value;

    public SettingsRequest(int i, boolean z) {
        this.type = i;
        this.value = z;
    }

    public static /* synthetic */ SettingsRequest copy$default(SettingsRequest settingsRequest, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = settingsRequest.type;
        }
        if ((i2 & 2) != 0) {
            z = settingsRequest.value;
        }
        return settingsRequest.copy(i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    @NotNull
    public final SettingsRequest copy(int type, boolean value) {
        return new SettingsRequest(type, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsRequest)) {
            return false;
        }
        SettingsRequest settingsRequest = (SettingsRequest) other;
        return this.type == settingsRequest.type && this.value == settingsRequest.value;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return (Integer.hashCode(this.type) * 31) + Boolean.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "SettingsRequest(type=" + this.type + ", value=" + this.value + ")";
    }
}
