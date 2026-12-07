package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.MessageEvent;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.xoh;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzll extends AbstractSafeParcelable implements MessageEvent {
    public static final Parcelable.Creator<zzll> CREATOR = new zzlm();
    private final int zza;
    private final String zzb;
    private final byte[] zzc;
    private final String zzd;

    public zzll(int i, String str, byte[] bArr, String str2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = bArr;
        this.zzd = str2;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public final byte[] getData() {
        return this.zzc;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public final String getPath() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public final int getRequestId() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.MessageEvent
    public final String getSourceNodeId() {
        return this.zzd;
    }

    public final String toString() {
        byte[] bArr = this.zzc;
        Object objValueOf = bArr == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(bArr.length);
        String str = this.zzb;
        int i = this.zza;
        String string = objValueOf.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 24 + String.valueOf(str).length() + 7 + string.length() + 1);
        sb.append("MessageEventParcelable[");
        sb.append(i);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(str);
        sb.append(", size=");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, this.zza);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.l(parcel, 4, this.zzc, false);
        xoh.H(parcel, 5, this.zzd, false);
        xoh.b(parcel, iA);
    }
}
