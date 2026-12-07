package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzhm extends AbstractSafeParcelable implements DataItem {
    public static final Parcelable.Creator<zzhm> CREATOR = new zzhn();
    private final Uri zza;
    private final Map zzb;

    @Nullable
    private byte[] zzc;

    public zzhm(Uri uri, Bundle bundle, @Nullable byte[] bArr) {
        this.zza = uri;
        HashMap map = new HashMap();
        bundle.setClassLoader((ClassLoader) ise.l(DataItemAssetParcelable.class.getClassLoader()));
        for (String str : bundle.keySet()) {
            map.put(str, (DataItemAssetParcelable) ise.l(bundle.getParcelable(str)));
        }
        this.zzb = map;
        this.zzc = bArr;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final /* bridge */ /* synthetic */ Object freeze() {
        return this;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Map<String, DataItemAsset> getAssets() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.DataItem
    @Nullable
    public final byte[] getData() {
        return this.zzc;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Uri getUri() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final boolean isDataValid() {
        return true;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final /* synthetic */ DataItem setData(@Nullable byte[] bArr) {
        this.zzc = bArr;
        return this;
    }

    public final String toString() {
        boolean zIsLoggable = Log.isLoggable("DataItem", 3);
        StringBuilder sb = new StringBuilder("DataItemParcelable[");
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        byte[] bArr = this.zzc;
        sb.append(",dataSz=".concat((bArr == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(bArr.length)).toString()));
        Map map = this.zzb;
        int size = map.size();
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 12);
        sb2.append(", numAssets=");
        sb2.append(size);
        sb.append(sb2.toString());
        sb.append(", uri=".concat(String.valueOf(this.zza)));
        if (!zIsLoggable) {
            sb.append("]");
            return sb.toString();
        }
        sb.append("]\n  assets: ");
        for (String str : map.keySet()) {
            String strValueOf = String.valueOf(map.get(str));
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 7 + strValueOf.length());
            sb3.append("\n    ");
            sb3.append(str);
            sb3.append(": ");
            sb3.append(strValueOf);
            sb.append(sb3.toString());
        }
        sb.append("\n  ]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 2, this.zza, i, false);
        Bundle bundle = new Bundle();
        bundle.setClassLoader((ClassLoader) ise.l(DataItemAssetParcelable.class.getClassLoader()));
        for (Map.Entry entry : this.zzb.entrySet()) {
            bundle.putParcelable((String) entry.getKey(), new DataItemAssetParcelable((DataItemAsset) entry.getValue()));
        }
        xoh.j(parcel, 4, bundle, false);
        xoh.l(parcel, 5, this.zzc, false);
        xoh.b(parcel, iA);
    }
}
