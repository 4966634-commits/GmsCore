package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/CustomValueStyleOption;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "customValue", "", "<init>", "([B)V", "getCustomValue", "()[B", "id", "getId", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CustomValueStyleOption extends StyleOption {

    /* renamed from: zza, reason: from toString */
    private final byte[] customValue;
    private final byte[] zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomValueStyleOption(byte[] customValue) {
        super(null);
        Intrinsics.checkNotNullParameter(customValue, "customValue");
        this.customValue = customValue;
        this.zzb = customValue;
    }

    public static /* synthetic */ CustomValueStyleOption copy$default(CustomValueStyleOption customValueStyleOption, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = customValueStyleOption.customValue;
        }
        return customValueStyleOption.copy(bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getCustomValue() {
        return this.customValue;
    }

    public final CustomValueStyleOption copy(byte[] customValue) {
        Intrinsics.checkNotNullParameter(customValue, "customValue");
        return new CustomValueStyleOption(customValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomValueStyleOption) && Intrinsics.areEqual(this.customValue, ((CustomValueStyleOption) other).customValue);
    }

    public final byte[] getCustomValue() {
        return this.customValue;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption
    /* renamed from: getId, reason: from getter */
    public byte[] getZzb() {
        return this.zzb;
    }

    public int hashCode() {
        return Arrays.hashCode(this.customValue);
    }

    public String toString() {
        String string = Arrays.toString(this.customValue);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 36);
        sb.append("CustomValueStyleOption(customValue=");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }
}
