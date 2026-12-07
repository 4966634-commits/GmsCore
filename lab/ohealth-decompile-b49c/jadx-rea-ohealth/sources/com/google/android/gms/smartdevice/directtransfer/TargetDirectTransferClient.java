package com.google.android.gms.smartdevice.directtransfer;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface TargetDirectTransferClient {
    @NonNull
    nkm<Void> abortDirectTransfer();

    @NonNull
    nkm<Void> startDirectTransfer(@NonNull DirectTransferOptions directTransferOptions, @NonNull ParcelFileDescriptor[] parcelFileDescriptorArr, @NonNull DirectTransferListener directTransferListener);
}
