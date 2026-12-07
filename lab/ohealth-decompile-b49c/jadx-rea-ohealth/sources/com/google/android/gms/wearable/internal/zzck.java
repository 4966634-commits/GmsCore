package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelApi;
import com.google.android.gms.wearable.ChannelClient;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import com.oplus.weatherservicesdk.model.SecureSettingsData;

/* loaded from: classes3.dex */
public final class zzck extends AbstractSafeParcelable implements Channel, ChannelClient.Channel {
    public static final Parcelable.Creator<zzck> CREATOR = new zzcl();
    private final String zza;
    private final String zzb;
    private final String zzc;

    public zzck(String str, String str2, String str3) {
        this.zza = (String) ise.l(str);
        this.zzb = (String) ise.l(str2);
        this.zzc = (String) ise.l(str3);
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> addListener(c cVar, ChannelApi.ChannelListener channelListener) {
        return zzg.zza(cVar, new zzch(this.zza, new IntentFilter[]{zznx.zza("com.google.android.gms.wearable.CHANNEL_EVENT")}), channelListener);
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> close(c cVar) {
        return cVar.a(new zzcb(this, cVar));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzck)) {
            return false;
        }
        zzck zzckVar = (zzck) obj;
        return this.zza.equals(zzckVar.zza) && icd.a(zzckVar.zzb, this.zzb) && icd.a(zzckVar.zzc, this.zzc);
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Channel.GetInputStreamResult> getInputStream(c cVar) {
        return cVar.a(new zzcd(this, cVar));
    }

    @Override // com.google.android.gms.wearable.Channel, com.google.android.gms.wearable.ChannelClient.Channel
    public final String getNodeId() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Channel.GetOutputStreamResult> getOutputStream(c cVar) {
        return cVar.a(new zzce(this, cVar));
    }

    @Override // com.google.android.gms.wearable.Channel, com.google.android.gms.wearable.ChannelClient.Channel
    public final String getPath() {
        return this.zzc;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> receiveFile(c cVar, Uri uri, boolean z) {
        ise.m(cVar, "client is null");
        ise.m(uri, "uri is null");
        return cVar.a(new zzcf(this, cVar, uri, z));
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> removeListener(c cVar, ChannelApi.ChannelListener channelListener) {
        ise.m(cVar, "client is null");
        ise.m(channelListener, "listener is null");
        return cVar.a(new zzbn(cVar, channelListener, this.zza));
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> sendFile(c cVar, Uri uri) {
        return sendFile(cVar, uri, 0L, -1L);
    }

    public final String toString() {
        String str = this.zza;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        if (length > 25) {
            String strSubstring = strTrim.substring(0, 10);
            String strSubstring2 = strTrim.substring(length - 10, length);
            StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 3 + String.valueOf(strSubstring2).length() + 2 + String.valueOf(i).length());
            sb.append(strSubstring);
            sb.append("...");
            sb.append(strSubstring2);
            sb.append(SecureSettingsData.SEPARATOR);
            sb.append(i);
            strTrim = sb.toString();
        }
        String str2 = this.zzb;
        String str3 = this.zzc;
        StringBuilder sb2 = new StringBuilder(String.valueOf(strTrim).length() + 23 + String.valueOf(str2).length() + 7 + String.valueOf(str3).length() + 1);
        sb2.append("Channel{token=");
        sb2.append(strTrim);
        sb2.append(", nodeId=");
        sb2.append(str2);
        sb2.append(", path=");
        sb2.append(str3);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, str, false);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.b(parcel, iA);
    }

    public final String zza() {
        return this.zza;
    }

    public final /* synthetic */ String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> close(c cVar, int i) {
        return cVar.a(new zzcc(this, cVar, i));
    }

    @Override // com.google.android.gms.wearable.Channel
    public final hbe<Status> sendFile(c cVar, Uri uri, long j, long j2) {
        ise.m(cVar, "client is null");
        ise.m(this.zza, "token is null");
        ise.m(uri, "uri is null");
        ise.c(j >= 0, "startOffset is negative: %s", Long.valueOf(j));
        ise.c(j2 >= 0 || j2 == -1, "invalid length: %s", Long.valueOf(j2));
        return cVar.a(new zzcg(this, cVar, uri, j, j2));
    }
}
