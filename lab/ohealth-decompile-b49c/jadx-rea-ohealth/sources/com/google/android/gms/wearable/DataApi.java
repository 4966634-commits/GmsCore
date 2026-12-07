package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.sug;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Deprecated
/* loaded from: classes3.dex */
public interface DataApi {

    @NonNull
    public static final String ACTION_DATA_CHANGED = "com.google.android.gms.wearable.DATA_CHANGED";
    public static final int FILTER_LITERAL = 0;
    public static final int FILTER_PREFIX = 1;

    @Deprecated
    public interface DataItemResult extends p2h {
        @NonNull
        DataItem getDataItem();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @Deprecated
    public interface DataListener {
        void onDataChanged(@NonNull DataEventBuffer dataEventBuffer);
    }

    @Deprecated
    public interface DeleteDataItemsResult extends p2h {
        int getNumDeleted();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FilterType {
    }

    @Deprecated
    public interface GetFdForAssetResult extends p2h, sug {
        @NonNull
        ParcelFileDescriptor getFd();

        @NonNull
        InputStream getInputStream();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();

        @Override // com.oplus.aiunit.vision.sug
        /* synthetic */ void release();
    }

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull DataListener dataListener);

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull DataListener dataListener, @NonNull Uri uri, int i);

    @NonNull
    hbe<DeleteDataItemsResult> deleteDataItems(@NonNull c cVar, @NonNull Uri uri);

    @NonNull
    hbe<DeleteDataItemsResult> deleteDataItems(@NonNull c cVar, @NonNull Uri uri, int i);

    @NonNull
    hbe<DataItemResult> getDataItem(@NonNull c cVar, @NonNull Uri uri);

    @NonNull
    hbe<DataItemBuffer> getDataItems(@NonNull c cVar);

    @NonNull
    hbe<DataItemBuffer> getDataItems(@NonNull c cVar, @NonNull Uri uri);

    @NonNull
    hbe<DataItemBuffer> getDataItems(@NonNull c cVar, @NonNull Uri uri, int i);

    @NonNull
    hbe<GetFdForAssetResult> getFdForAsset(@NonNull c cVar, @NonNull Asset asset);

    @NonNull
    hbe<GetFdForAssetResult> getFdForAsset(@NonNull c cVar, @NonNull DataItemAsset dataItemAsset);

    @NonNull
    hbe<DataItemResult> putDataItem(@NonNull c cVar, @NonNull PutDataRequest putDataRequest);

    @NonNull
    hbe<Status> removeListener(@NonNull c cVar, @NonNull DataListener dataListener);
}
