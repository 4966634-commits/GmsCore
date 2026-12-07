package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class PutDataRequest extends AbstractSafeParcelable {

    @NonNull
    public static final String WEAR_URI_SCHEME = "wear";
    private final Uri zzc;
    private final Bundle zzd;

    @Nullable
    private byte[] zze;
    private long zzf;

    @NonNull
    public static final Parcelable.Creator<PutDataRequest> CREATOR = new zzu();
    private static final long zza = TimeUnit.MINUTES.toMillis(30);
    private static final Random zzb = new SecureRandom();

    private PutDataRequest(Uri uri) {
        this(uri, new Bundle(), null, zza);
    }

    @NonNull
    public static PutDataRequest create(@NonNull String str) {
        ise.m(str, "path must not be null");
        return zza(zzb(str));
    }

    @NonNull
    public static PutDataRequest createFromDataItem(@NonNull DataItem dataItem) {
        ise.m(dataItem, "source must not be null");
        PutDataRequest putDataRequestZza = zza(dataItem.getUri());
        for (Map.Entry<String, DataItemAsset> entry : dataItem.getAssets().entrySet()) {
            if (entry.getValue().getId() == null) {
                throw new IllegalStateException("Cannot create an asset for a put request without a digest: ".concat(String.valueOf(entry.getKey())));
            }
            putDataRequestZza.putAsset(entry.getKey(), Asset.createFromRef(entry.getValue().getId()));
        }
        putDataRequestZza.setData(dataItem.getData());
        return putDataRequestZza;
    }

    @NonNull
    public static PutDataRequest createWithAutoAppendedId(@NonNull String str) {
        ise.m(str, "pathPrefix must not be null");
        StringBuilder sb = new StringBuilder(str);
        if (!str.endsWith("/")) {
            sb.append("/");
        }
        sb.append("PN");
        sb.append(zzb.nextLong());
        return new PutDataRequest(zzb(sb.toString()));
    }

    @NonNull
    public static PutDataRequest zza(@NonNull Uri uri) {
        ise.m(uri, "uri must not be null");
        return new PutDataRequest(uri);
    }

    private static Uri zzb(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("An empty path was supplied.");
        }
        if (!str.startsWith("/")) {
            throw new IllegalArgumentException("A path must start with a single / .");
        }
        if (str.startsWith("//")) {
            throw new IllegalArgumentException("A path must start with a single / .");
        }
        return new Uri.Builder().scheme(WEAR_URI_SCHEME).path(str).build();
    }

    @Nullable
    public Asset getAsset(@NonNull String str) {
        ise.m(str, "key must not be null");
        return (Asset) this.zzd.getParcelable(str);
    }

    @NonNull
    public Map<String, Asset> getAssets() {
        HashMap map = new HashMap();
        Bundle bundle = this.zzd;
        for (String str : bundle.keySet()) {
            map.put(str, (Asset) bundle.getParcelable(str));
        }
        return Collections.unmodifiableMap(map);
    }

    @Nullable
    public byte[] getData() {
        return this.zze;
    }

    @NonNull
    public Uri getUri() {
        return this.zzc;
    }

    public boolean hasAsset(@NonNull String str) {
        ise.m(str, "key must not be null");
        return this.zzd.containsKey(str);
    }

    public boolean isUrgent() {
        return this.zzf == 0;
    }

    @NonNull
    public PutDataRequest putAsset(@NonNull String str, @NonNull Asset asset) {
        ise.l(str);
        ise.l(asset);
        this.zzd.putParcelable(str, asset);
        return this;
    }

    @NonNull
    public PutDataRequest removeAsset(@NonNull String str) {
        ise.m(str, "key must not be null");
        this.zzd.remove(str);
        return this;
    }

    @NonNull
    public PutDataRequest setData(@Nullable byte[] bArr) {
        this.zze = bArr;
        return this;
    }

    @NonNull
    public PutDataRequest setUrgent() {
        this.zzf = 0L;
        return this;
    }

    @NonNull
    public String toString() {
        return toString(Log.isLoggable(DataMap.TAG, 3));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        ise.m(parcel, "dest must not be null");
        int iA = xoh.a(parcel);
        xoh.F(parcel, 2, getUri(), i, false);
        xoh.j(parcel, 4, this.zzd, false);
        xoh.l(parcel, 5, getData(), false);
        xoh.z(parcel, 6, this.zzf);
        xoh.b(parcel, iA);
    }

    public PutDataRequest(Uri uri, Bundle bundle, @Nullable byte[] bArr, long j) {
        this.zzc = uri;
        this.zzd = bundle;
        bundle.setClassLoader((ClassLoader) ise.l(DataItemAssetParcelable.class.getClassLoader()));
        this.zze = bArr;
        this.zzf = j;
    }

    @NonNull
    public String toString(boolean z) {
        StringBuilder sb = new StringBuilder("PutDataRequest[");
        byte[] bArr = this.zze;
        sb.append("dataSz=".concat((bArr == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(bArr.length)).toString()));
        Bundle bundle = this.zzd;
        int size = bundle.size();
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 12);
        sb2.append(", numAssets=");
        sb2.append(size);
        sb.append(sb2.toString());
        sb.append(", uri=".concat(String.valueOf(this.zzc)));
        long j = this.zzf;
        StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 15);
        sb3.append(", syncDeadline=");
        sb3.append(j);
        sb.append(sb3.toString());
        if (!z) {
            sb.append("]");
            return sb.toString();
        }
        sb.append("]\n  assets: ");
        for (String str : bundle.keySet()) {
            String strValueOf = String.valueOf(bundle.getParcelable(str));
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 7 + strValueOf.length());
            sb4.append("\n    ");
            sb4.append(str);
            sb4.append(": ");
            sb4.append(strValueOf);
            sb.append(sb4.toString());
        }
        sb.append("\n  ]");
        return sb.toString();
    }
}
