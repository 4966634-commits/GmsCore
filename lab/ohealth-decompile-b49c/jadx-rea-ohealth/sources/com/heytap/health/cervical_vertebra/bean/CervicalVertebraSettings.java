package com.heytap.health.cervical_vertebra.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;", "", "resultCode", "", "realtime", "", "fatigueRemind", "cervicalSpineRemind", "<init>", "(IZZZ)V", "getResultCode", "()I", "getRealtime", "()Z", "getFatigueRemind", "getCervicalSpineRemind", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class CervicalVertebraSettings {
    private final boolean cervicalSpineRemind;
    private final boolean fatigueRemind;
    private final boolean realtime;
    private final int resultCode;

    public CervicalVertebraSettings(int i, boolean z, boolean z2, boolean z3) {
        this.resultCode = i;
        this.realtime = z;
        this.fatigueRemind = z2;
        this.cervicalSpineRemind = z3;
    }

    public static /* synthetic */ CervicalVertebraSettings copy$default(CervicalVertebraSettings cervicalVertebraSettings, int i, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cervicalVertebraSettings.resultCode;
        }
        if ((i2 & 2) != 0) {
            z = cervicalVertebraSettings.realtime;
        }
        if ((i2 & 4) != 0) {
            z2 = cervicalVertebraSettings.fatigueRemind;
        }
        if ((i2 & 8) != 0) {
            z3 = cervicalVertebraSettings.cervicalSpineRemind;
        }
        return cervicalVertebraSettings.copy(i, z, z2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getResultCode() {
        return this.resultCode;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getRealtime() {
        return this.realtime;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getFatigueRemind() {
        return this.fatigueRemind;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCervicalSpineRemind() {
        return this.cervicalSpineRemind;
    }

    @NotNull
    public final CervicalVertebraSettings copy(int resultCode, boolean realtime, boolean fatigueRemind, boolean cervicalSpineRemind) {
        return new CervicalVertebraSettings(resultCode, realtime, fatigueRemind, cervicalSpineRemind);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CervicalVertebraSettings)) {
            return false;
        }
        CervicalVertebraSettings cervicalVertebraSettings = (CervicalVertebraSettings) other;
        return this.resultCode == cervicalVertebraSettings.resultCode && this.realtime == cervicalVertebraSettings.realtime && this.fatigueRemind == cervicalVertebraSettings.fatigueRemind && this.cervicalSpineRemind == cervicalVertebraSettings.cervicalSpineRemind;
    }

    public final boolean getCervicalSpineRemind() {
        return this.cervicalSpineRemind;
    }

    public final boolean getFatigueRemind() {
        return this.fatigueRemind;
    }

    public final boolean getRealtime() {
        return this.realtime;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.resultCode) * 31) + Boolean.hashCode(this.realtime)) * 31) + Boolean.hashCode(this.fatigueRemind)) * 31) + Boolean.hashCode(this.cervicalSpineRemind);
    }

    @NotNull
    public String toString() {
        return "CervicalVertebraSettings(resultCode=" + this.resultCode + ", realtime=" + this.realtime + ", fatigueRemind=" + this.fatigueRemind + ", cervicalSpineRemind=" + this.cervicalSpineRemind + ")";
    }
}
