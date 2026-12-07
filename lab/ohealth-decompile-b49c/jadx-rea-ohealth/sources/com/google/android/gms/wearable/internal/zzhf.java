package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.PutDataRequest;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.xn0;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzhf extends DataClient {
    public static final /* synthetic */ int zza = 0;
    private final DataApi zzb;

    public zzhf(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zzb = new zzgs();
    }

    private final nkm zza(final DataClient.OnDataChangedListener onDataChangedListener, final IntentFilter[] intentFilterArr) {
        final twa twaVarA = uwa.a(onDataChangedListener, getLooper(), "DataListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzha
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzu(new zznr((nlm) obj2), onDataChangedListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzgz
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzD(new zznq((nlm) obj2), onDataChangedListener);
            }
        }).e(24015).a());
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<Void> addListener(@NonNull DataClient.OnDataChangedListener onDataChangedListener) {
        return zza(onDataChangedListener, new IntentFilter[]{zznx.zza("com.google.android.gms.wearable.DATA_CHANGED")});
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<Integer> deleteDataItems(@NonNull Uri uri) {
        return kbe.a(((zzgs) this.zzb).deleteDataItems(asGoogleApiClient(), uri, 0), zzgw.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataItem> getDataItem(@NonNull Uri uri) {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzgh((zzgs) this.zzb, cVarAsGoogleApiClient, uri)), zzgt.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataItemBuffer> getDataItems() {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzgi((zzgs) this.zzb, cVarAsGoogleApiClient)), zzhe.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataClient.GetFdForAssetResponse> getFdForAsset(@NonNull Asset asset) {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        if (asset == null) {
            throw new IllegalArgumentException("asset is null");
        }
        if (asset.getDigest() == null) {
            throw new IllegalArgumentException("invalid asset");
        }
        if (asset.getData() == null) {
            return kbe.a(cVarAsGoogleApiClient.a(new zzgl((zzgs) this.zzb, cVarAsGoogleApiClient, asset)), zzgy.zza);
        }
        throw new IllegalArgumentException("invalid asset");
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataItem> putDataItem(@NonNull PutDataRequest putDataRequest) {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzgg((zzgs) this.zzb, cVarAsGoogleApiClient, putDataRequest)), zzgu.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<Boolean> removeListener(@NonNull DataClient.OnDataChangedListener onDataChangedListener) {
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(onDataChangedListener, getLooper(), "DataListener").b(), "Key must not be null"), 24005);
    }

    public zzhf(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zzb = new zzgs();
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<Void> addListener(@NonNull DataClient.OnDataChangedListener onDataChangedListener, @NonNull Uri uri, int i) {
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
        return zza(onDataChangedListener, new IntentFilter[]{zznx.zzb("com.google.android.gms.wearable.DATA_CHANGED", uri, i)});
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<Integer> deleteDataItems(@NonNull Uri uri, int i) {
        return kbe.a(this.zzb.deleteDataItems(asGoogleApiClient(), uri, i), zzgv.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataItemBuffer> getDataItems(@NonNull Uri uri) {
        return kbe.a(((zzgs) this.zzb).getDataItems(asGoogleApiClient(), uri, 0), zzhc.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataItemBuffer> getDataItems(@NonNull Uri uri, int i) {
        return kbe.a(this.zzb.getDataItems(asGoogleApiClient(), uri, i), zzhd.zza);
    }

    @Override // com.google.android.gms.wearable.DataClient
    public final nkm<DataClient.GetFdForAssetResponse> getFdForAsset(@NonNull DataItemAsset dataItemAsset) {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzgm((zzgs) this.zzb, cVarAsGoogleApiClient, dataItemAsset)), zzgx.zza);
    }
}
