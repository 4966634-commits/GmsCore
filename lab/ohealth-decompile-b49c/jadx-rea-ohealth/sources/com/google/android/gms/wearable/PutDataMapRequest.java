package com.google.android.gms.wearable;

import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.xn0;
import java.util.List;

/* loaded from: classes3.dex */
public class PutDataMapRequest {
    private final PutDataRequest zza;
    private final DataMap zzb;

    private PutDataMapRequest(PutDataRequest putDataRequest, @Nullable DataMap dataMap) {
        this.zza = putDataRequest;
        DataMap dataMap2 = new DataMap();
        this.zzb = dataMap2;
        if (dataMap != null) {
            dataMap2.putAll(dataMap);
        }
    }

    @NonNull
    public static PutDataMapRequest create(@NonNull String str) {
        xn0.d(str, "path must not be null");
        return new PutDataMapRequest(PutDataRequest.create(str), null);
    }

    @NonNull
    public static PutDataMapRequest createFromDataMapItem(@NonNull DataMapItem dataMapItem) {
        xn0.d(dataMapItem, "source must not be null");
        return new PutDataMapRequest(PutDataRequest.zza(dataMapItem.getUri()), dataMapItem.getDataMap());
    }

    @NonNull
    public static PutDataMapRequest createWithAutoAppendedId(@NonNull String str) {
        xn0.d(str, "pathPrefix must not be null");
        return new PutDataMapRequest(PutDataRequest.createWithAutoAppendedId(str), null);
    }

    @NonNull
    public PutDataRequest asPutDataRequest() {
        com.google.android.gms.internal.wearable_oem.zzs zzsVarZza = com.google.android.gms.internal.wearable_oem.zzt.zza(this.zzb);
        com.google.android.gms.internal.wearable_oem.zzad zzadVar = zzsVarZza.zza;
        PutDataRequest putDataRequest = this.zza;
        putDataRequest.setData(zzadVar.zzI());
        List list = zzsVarZza.zzb;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String string = Integer.toString(i);
            Asset asset = (Asset) list.get(i);
            if (string == null) {
                throw new IllegalStateException("asset key cannot be null: ".concat(String.valueOf(asset)));
            }
            if (asset == null) {
                throw new IllegalStateException("asset cannot be null: key=".concat(string));
            }
            if (Log.isLoggable(DataMap.TAG, 3)) {
                String string2 = asset.toString();
                StringBuilder sb = new StringBuilder(string.length() + 33 + string2.length());
                sb.append("asPutDataRequest: adding asset: ");
                sb.append(string);
                sb.append(" ");
                sb.append(string2);
                Log.d(DataMap.TAG, sb.toString());
            }
            putDataRequest.putAsset(string, asset);
        }
        return putDataRequest;
    }

    @NonNull
    public DataMap getDataMap() {
        return this.zzb;
    }

    @NonNull
    public Uri getUri() {
        return this.zza.getUri();
    }

    public boolean isUrgent() {
        return this.zza.isUrgent();
    }

    @NonNull
    public PutDataMapRequest setUrgent() {
        this.zza.setUrgent();
        return this;
    }
}
