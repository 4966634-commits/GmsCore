package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzevo {
    private zzevo() {
        throw null;
    }

    public final Bitmap zza(Bundle bundle) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                parcelable = (Parcelable) bundle.getParcelable(NotificationCompat.EXTRA_PICTURE, Bitmap.class);
            } else {
                Parcelable parcelable2 = bundle.getParcelable(NotificationCompat.EXTRA_PICTURE);
                if (true != (parcelable2 instanceof Bitmap)) {
                    parcelable2 = null;
                }
                parcelable = (Bitmap) parcelable2;
            }
            return (Bitmap) parcelable;
        } catch (BadParcelableException e) {
            String str = zzevp.zzc;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get EXTRA_PICTURE from Notification extras", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return null;
        }
    }

    @RequiresApi(31)
    public final Icon zzb(Bundle bundle) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                parcelable = (Parcelable) bundle.getParcelable(NotificationCompat.EXTRA_PICTURE_ICON, Icon.class);
            } else {
                Parcelable parcelable2 = bundle.getParcelable(NotificationCompat.EXTRA_PICTURE_ICON);
                if (true != (parcelable2 instanceof Icon)) {
                    parcelable2 = null;
                }
                parcelable = (Icon) parcelable2;
            }
            return (Icon) parcelable;
        } catch (BadParcelableException e) {
            String str = zzevp.zzc;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get EXTRA_PICTURE_ICON from Notification extras", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return null;
        }
    }

    public /* synthetic */ zzevo(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
