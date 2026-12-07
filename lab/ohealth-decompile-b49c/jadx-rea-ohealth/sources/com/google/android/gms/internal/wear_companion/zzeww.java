package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.wear.companion.notification.parser.MessageImage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeww {
    private static final zzewv zza = new zzewv(null);
    private final zzete zzb;

    public zzeww(zzete notificationImageProcessor) {
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        this.zzb = notificationImageProcessor;
    }

    @WorkerThread
    public final MessageImage zza(NotificationCompat.MessagingStyle.Message message) {
        Uri dataUri;
        byte[] bArrZze;
        Intrinsics.checkNotNullParameter(message, "message");
        String dataMimeType = message.getDataMimeType();
        if (dataMimeType == null || (dataUri = message.getDataUri()) == null || !zza.zza(dataMimeType)) {
            return null;
        }
        zzete zzeteVar = this.zzb;
        if (zzeteVar.zzf(message.getDataMimeType()) && (bArrZze = zzeteVar.zze(dataUri)) != null) {
            return new MessageImage.BytesImage(bArrZze, dataMimeType);
        }
        Bitmap bitmapZzd = zzeteVar.zzd(dataUri, zzetf.zze);
        if (bitmapZzd != null) {
            return new MessageImage.BitmapImage(bitmapZzd, dataMimeType);
        }
        return null;
    }
}
