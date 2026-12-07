package com.google.android.gms.common.images;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import com.google.android.gms.common.annotation.KeepName;
import com.oplus.aiunit.vision.rbq;
import com.oplus.aiunit.vision.xeq;
import com.oplus.aiunit.vision.xn0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ImageManager {

    @KeepName
    public final class ImageReceiver extends ResultReceiver {
        final /* synthetic */ ImageManager zaa;
        private final Uri zab;
        private final ArrayList zac;

        public ImageReceiver(ImageManager imageManager, Uri uri) {
            throw null;
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor");
            new rbq(null, this.zab, parcelFileDescriptor != null ? new AssetFileDescriptor(parcelFileDescriptor, bundle.getLong("assetFdStartOffset", 0L), bundle.getLong("assetFdLength", -1L)) : null);
            throw null;
        }

        public final void zaa(xeq xeqVar) {
            xn0.a("ImageReceiver.addImageRequest() must be called in the main thread");
            this.zac.add(xeqVar);
        }

        public final void zab(xeq xeqVar) {
            xn0.a("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.zac.remove(xeqVar);
        }

        public final void zac() {
            Intent intent = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
            intent.setPackage("com.google.android.gms");
            intent.putExtra("com.google.android.gms.extras.uri", this.zab);
            intent.putExtra("com.google.android.gms.extras.resultReceiver", this);
            intent.putExtra("com.google.android.gms.extras.priority", 3);
            throw null;
        }

        public final /* synthetic */ ArrayList zad() {
            return this.zac;
        }
    }
}
