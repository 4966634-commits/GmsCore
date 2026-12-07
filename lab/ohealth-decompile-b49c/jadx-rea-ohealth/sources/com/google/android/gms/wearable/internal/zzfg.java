package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.ConnectionStateEvent;
import com.oplus.aiunit.vision.xoh;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzfg extends AbstractSafeParcelable implements ConnectionStateEvent {
    public static final Parcelable.Creator<zzfg> CREATOR = new zzfh();
    private final int zza;
    private final String zzb;

    public zzfg(int i, String str) {
        this.zza = i;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfg)) {
            return false;
        }
        zzfg zzfgVar = (zzfg) obj;
        return this.zza == zzfgVar.zza && Objects.equals(this.zzb, zzfgVar.zzb);
    }

    @Override // com.google.android.gms.wearable.ConnectionStateEvent
    public final String getAddress() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.ConnectionStateEvent
    public final int getState() {
        return this.zza;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        String string;
        int i = this.zza;
        switch (i) {
            case -9:
                string = "Migration was cancelled";
                break;
            case -8:
                string = "Another migration is already in progress";
                break;
            case -7:
                string = "Connect message malformed";
                break;
            case -6:
                string = "Migration status mismatch between watch and phone";
                break;
            case -5:
                string = "Phone switching feature disabled";
                break;
            case -4:
                string = "Did not receive connect msg";
                break;
            case -3:
                string = "No bluetooth connection";
                break;
            case -2:
                string = "Accounts mismatch";
                break;
            case -1:
                string = "Unknown failure";
                break;
            case 0:
                string = "Connected";
                break;
            case 1:
                string = "Connection handshake in progress";
                break;
            case 2:
                string = "Connection handshake complete";
                break;
            case 3:
                string = "Sync with old node suspended";
                break;
            case 4:
                string = "Control plane transport connected";
                break;
            case 5:
                string = "Accounts Matched";
                break;
            case 6:
                string = "Association to watch terminated";
                break;
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
                sb.append("Unrecognized state value: ");
                sb.append(i);
                string = sb.toString();
                break;
        }
        return String.format("ConnectionStateEvent: address: %s, state: %s", this.zzb, string);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.b(parcel, iA);
    }
}
