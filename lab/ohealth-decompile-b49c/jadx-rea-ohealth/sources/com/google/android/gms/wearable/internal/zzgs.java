package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.PutDataRequest;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xn0;

/* loaded from: classes3.dex */
public final class zzgs implements DataApi {
    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<Status> addListener(c cVar, DataApi.DataListener dataListener) {
        return zzg.zza(cVar, new zzgn(new IntentFilter[]{zznx.zza("com.google.android.gms.wearable.DATA_CHANGED")}), dataListener);
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataApi.DeleteDataItemsResult> deleteDataItems(c cVar, Uri uri) {
        return deleteDataItems(cVar, uri, 0);
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataApi.DataItemResult> getDataItem(c cVar, Uri uri) {
        return cVar.a(new zzgh(this, cVar, uri));
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataItemBuffer> getDataItems(c cVar) {
        return cVar.a(new zzgi(this, cVar));
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataApi.GetFdForAssetResult> getFdForAsset(c cVar, Asset asset) {
        if (asset == null) {
            throw new IllegalArgumentException("asset is null");
        }
        if (asset.getDigest() == null) {
            throw new IllegalArgumentException("invalid asset");
        }
        if (asset.getData() == null) {
            return cVar.a(new zzgl(this, cVar, asset));
        }
        throw new IllegalArgumentException("invalid asset");
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataApi.DataItemResult> putDataItem(c cVar, PutDataRequest putDataRequest) {
        return cVar.a(new zzgg(this, cVar, putDataRequest));
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<Status> removeListener(c cVar, DataApi.DataListener dataListener) {
        return cVar.a(new zzgo(this, cVar, dataListener));
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataApi.DeleteDataItemsResult> deleteDataItems(c cVar, Uri uri, int i) {
        xn0.d(uri, "uri must not be null");
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.b(z, "invalid filter type");
        return cVar.a(new zzgk(this, cVar, uri, i));
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataItemBuffer> getDataItems(c cVar, Uri uri) {
        return getDataItems(cVar, uri, 0);
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<Status> addListener(c cVar, DataApi.DataListener dataListener, Uri uri, int i) {
        xn0.d(uri, "uri must not be null");
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.b(z, "invalid filter type");
        return zzg.zza(cVar, new zzgn(new IntentFilter[]{zznx.zzb("com.google.android.gms.wearable.DATA_CHANGED", uri, i)}), dataListener);
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataItemBuffer> getDataItems(c cVar, Uri uri, int i) {
        xn0.d(uri, "uri must not be null");
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.b(z, "invalid filter type");
        return cVar.a(new zzgj(this, cVar, uri, i));
    }

    @Override // com.google.android.gms.wearable.DataApi
    public final hbe<DataApi.GetFdForAssetResult> getFdForAsset(c cVar, DataItemAsset dataItemAsset) {
        return cVar.a(new zzgm(this, cVar, dataItemAsset));
    }
}
