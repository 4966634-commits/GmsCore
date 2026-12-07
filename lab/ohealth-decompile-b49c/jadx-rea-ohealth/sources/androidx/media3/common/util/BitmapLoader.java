package androidx.media3.common.util;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import com.oplus.aiunit.vision.dwa;

@UnstableApi
/* loaded from: classes5.dex */
public interface BitmapLoader {
    dwa<Bitmap> decodeBitmap(byte[] bArr);

    dwa<Bitmap> loadBitmap(Uri uri);

    @Nullable
    default dwa<Bitmap> loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        byte[] bArr = mediaMetadata.artworkData;
        if (bArr != null) {
            return decodeBitmap(bArr);
        }
        Uri uri = mediaMetadata.artworkUri;
        if (uri != null) {
            return loadBitmap(uri);
        }
        return null;
    }

    boolean supportsMimeType(String str);
}
