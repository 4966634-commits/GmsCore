package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.sug;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class DataClient extends b<Wearable.WearableOptions> {

    @NonNull
    public static final String ACTION_DATA_CHANGED = "com.google.android.gms.wearable.DATA_CHANGED";
    public static final int FILTER_LITERAL = 0;
    public static final int FILTER_PREFIX = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FilterType {
    }

    public static abstract class GetFdForAssetResponse implements sug {
        @NonNull
        public abstract ParcelFileDescriptor getFdForAsset();

        @NonNull
        public abstract InputStream getInputStream();

        @Override // com.oplus.aiunit.vision.sug
        public abstract /* synthetic */ void release();
    }

    public interface OnDataChangedListener extends DataApi.DataListener {
        @Override // com.google.android.gms.wearable.DataApi.DataListener
        void onDataChanged(@NonNull DataEventBuffer dataEventBuffer);
    }

    public DataClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    public abstract nkm<Void> addListener(@NonNull OnDataChangedListener onDataChangedListener);

    @NonNull
    public abstract nkm<Void> addListener(@NonNull OnDataChangedListener onDataChangedListener, @NonNull Uri uri, int i);

    @NonNull
    public abstract nkm<Integer> deleteDataItems(@NonNull Uri uri);

    @NonNull
    public abstract nkm<Integer> deleteDataItems(@NonNull Uri uri, int i);

    @NonNull
    public abstract nkm<DataItem> getDataItem(@NonNull Uri uri);

    @NonNull
    public abstract nkm<DataItemBuffer> getDataItems();

    @NonNull
    public abstract nkm<DataItemBuffer> getDataItems(@NonNull Uri uri);

    @NonNull
    public abstract nkm<DataItemBuffer> getDataItems(@NonNull Uri uri, int i);

    @NonNull
    public abstract nkm<GetFdForAssetResponse> getFdForAsset(@NonNull Asset asset);

    @NonNull
    public abstract nkm<GetFdForAssetResponse> getFdForAsset(@NonNull DataItemAsset dataItemAsset);

    @NonNull
    public abstract nkm<DataItem> putDataItem(@NonNull PutDataRequest putDataRequest);

    @NonNull
    public abstract nkm<Boolean> removeListener(@NonNull OnDataChangedListener onDataChangedListener);

    public DataClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
