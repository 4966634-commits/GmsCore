package com.google.android.gms.smartdevice.directtransfer;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface SourceDirectTransferClient {
    @NonNull
    nkm<Void> abortDirectTransfer();

    @NonNull
    nkm<Void> startDirectTransfer(@NonNull DirectTransferConfigurations directTransferConfigurations, @NonNull ParcelFileDescriptor[] parcelFileDescriptorArr, @NonNull DirectTransferListener directTransferListener);
}
