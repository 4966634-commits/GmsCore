package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanStyleOption;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzies extends BooleanStyleOption {
    private final byte[] zza;
    private final boolean zzb;

    public zzies(byte[] id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.zza = id;
        this.zzb = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzies)) {
            return false;
        }
        zzies zziesVar = (zzies) obj;
        return Intrinsics.areEqual(this.zza, zziesVar.zza) && this.zzb == zziesVar.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption
    public final byte[] getId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanStyleOption
    public final boolean getValue() {
        return this.zzb;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.zza) * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        String string = Arrays.toString(this.zza);
        int length = String.valueOf(string).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 34 + String.valueOf(z).length() + 1);
        sb.append("BooleanStyleOptionImpl(id=");
        sb.append(string);
        sb.append(", value=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
