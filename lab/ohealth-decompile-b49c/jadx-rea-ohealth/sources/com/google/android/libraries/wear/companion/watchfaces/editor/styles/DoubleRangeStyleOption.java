package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.nio.ByteBuffer;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/DoubleRangeStyleOption;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "value", "", "<init>", "(D)V", "getValue", "()D", "id", "", "getId", "()[B", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DoubleRangeStyleOption extends StyleOption {

    /* renamed from: zza, reason: from toString */
    private final double value;
    private final byte[] zzb;

    public DoubleRangeStyleOption(double d) {
        super(null);
        this.value = d;
        byte[] bArr = new byte[8];
        ByteBuffer.wrap(bArr).putDouble(d);
        this.zzb = bArr;
    }

    public static /* synthetic */ DoubleRangeStyleOption copy$default(DoubleRangeStyleOption doubleRangeStyleOption, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = doubleRangeStyleOption.value;
        }
        return doubleRangeStyleOption.copy(d);
    }

    /* renamed from: component1, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    public final DoubleRangeStyleOption copy(double value) {
        return new DoubleRangeStyleOption(value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DoubleRangeStyleOption) && Double.compare(this.value, ((DoubleRangeStyleOption) other).value) == 0;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption
    /* renamed from: getId, reason: from getter */
    public byte[] getZzb() {
        return this.zzb;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        return Double.hashCode(this.value);
    }

    public String toString() {
        double d = this.value;
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 30);
        sb.append("DoubleRangeStyleOption(value=");
        sb.append(d);
        sb.append(")");
        return sb.toString();
    }
}
