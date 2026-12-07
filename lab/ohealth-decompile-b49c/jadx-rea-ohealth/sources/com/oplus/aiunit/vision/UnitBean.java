package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/c0o;", "", "", "unitName", "", "isCheck", "", "type", "<init>", "(Ljava/lang/String;ZI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "setUnitName", "(Ljava/lang/String;)V", "Z", "c", "()Z", "d", "(Z)V", "I", "setType", "(I)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c0o, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class UnitBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String unitName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isCheck;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int type;

    public UnitBean(@NotNull String unitName, boolean z, int i) {
        Intrinsics.checkNotNullParameter(unitName, "unitName");
        this.unitName = unitName;
        this.isCheck = z;
        this.type = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUnitName() {
        return this.unitName;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsCheck() {
        return this.isCheck;
    }

    public final void d(boolean z) {
        this.isCheck = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnitBean)) {
            return false;
        }
        UnitBean unitBean = (UnitBean) other;
        return Intrinsics.areEqual(this.unitName, unitBean.unitName) && this.isCheck == unitBean.isCheck && this.type == unitBean.type;
    }

    public int hashCode() {
        return (((this.unitName.hashCode() * 31) + Boolean.hashCode(this.isCheck)) * 31) + Integer.hashCode(this.type);
    }

    @NotNull
    public String toString() {
        return "UnitBean(unitName=" + this.unitName + ", isCheck=" + this.isCheck + ", type=" + this.type + ")";
    }
}
