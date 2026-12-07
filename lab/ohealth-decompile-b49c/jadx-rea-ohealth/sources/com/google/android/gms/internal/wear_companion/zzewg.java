package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RemoteViews;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.WorkerThread;
import androidx.core.view.ViewGroupKt;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.oplus.aiunit.vision.y6a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzewg implements zzeoj {
    private final Context zza;
    private final String zzb;

    public zzewg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = context;
        this.zzb = "com.google.android.apps.chromecast.app";
    }

    private final CustomStyle zzc(RemoteViews remoteViews) {
        zzewf zzewfVar = new zzewf();
        Context context = this.zza;
        try {
            View viewApply = remoteViews.apply(context, new FrameLayout(context));
            Intrinsics.checkNotNull(viewApply);
            zzd(viewApply, zzewfVar);
        } catch (RuntimeException e) {
            String str = zzewh.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not inflate content view for notification", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
        }
        return zzewfVar.zza();
    }

    private final void zzd(View view, zzewf zzewfVar) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                zzd(childAt, zzewfVar);
            }
            return;
        }
        if (!(view instanceof TextView) || (view instanceof Button) || Intrinsics.areEqual(view.getClass().getName(), "android.widget.DateTimeView")) {
            return;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        CharSequence text = ((TextView) view).getText();
        Intrinsics.checkNotNull(text);
        zzewfVar.zzb(text);
    }

    @WorkerThread
    private final CustomStyle zze(RemoteViews remoteViews) {
        try {
            zzewf zzewfVar = new zzewf();
            Context context = this.zza;
            View viewApply = remoteViews.apply(context, new FrameLayout(context));
            Intrinsics.checkNotNull(viewApply);
            zzd(viewApply, zzewfVar);
            zzf(viewApply, zzewfVar);
            return zzewfVar.zza();
        } catch (Exception e) {
            String str = zzewh.zza;
            if (!Log.isLoggable(str, 6)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Failed to extract Image from GHA Remote View.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), e);
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    @SuppressLint({"WrongThread"})
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzf(View view, zzewf zzewfVar) throws IOException {
        BigPictureImage bitmapImage;
        String str = zzewh.zza;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Extracting Google Home Camera Animation", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt = ((ViewGroup) view).getChildAt(2);
        if (childAt instanceof ViewFlipper) {
            ViewFlipper viewFlipper = (ViewFlipper) childAt;
            if (viewFlipper.getChildCount() > 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzg zzgVar = new zzg();
                zzgVar.zzb(0);
                zzgVar.zza(viewFlipper.getFlipInterval());
                zzgVar.zze(byteArrayOutputStream);
                for (View view2 : ViewGroupKt.getChildren(viewFlipper)) {
                    if (byteArrayOutputStream.size() >= 5000000) {
                        break;
                    }
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.ImageView");
                    Drawable drawable = ((ImageView) view2).getDrawable();
                    zzche zzcheVar = zzche.zza;
                    Intrinsics.checkNotNull(drawable);
                    zzgVar.zzc(zzcheVar.zzb(drawable, y6a.PRIORITY_HIGH_20), 0, 0);
                }
                zzgVar.zzd();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                bitmapImage = new BigPictureImage.BytesImage(byteArray);
            } else if (childAt instanceof ImageView) {
                zzche zzcheVar2 = zzche.zza;
                Drawable drawable2 = ((ImageView) childAt).getDrawable();
                Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                Bitmap bitmapZzb = zzcheVar2.zzb(drawable2, y6a.PRIORITY_HIGH_20);
                bitmapImage = bitmapZzb != null ? new BigPictureImage.BitmapImage(bitmapZzb) : null;
            }
        }
        if (bitmapImage != null) {
            zzewfVar.zzc(bitmapImage);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeoj
    @WorkerThread
    public final CustomStyle zza(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (zzb(sbn)) {
            String str = zzewh.zza;
            if (Log.isLoggable(str, 3)) {
                Iterator<String> it = StringsKt.chunked("Detected Google Home Camera Notification", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            RemoteViews bigContentView = sbn.getNotification().bigContentView;
            Intrinsics.checkNotNullExpressionValue(bigContentView, "bigContentView");
            CustomStyle customStyleZze = zze(bigContentView);
            if (customStyleZze != null) {
                return customStyleZze;
            }
        }
        if (sbn.getNotification().contentView == null) {
            return new zzfav(null, null, null);
        }
        RemoteViews contentView = sbn.getNotification().contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        return zzc(contentView);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeoj
    public final boolean zzb(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        return Intrinsics.areEqual(sbn.getPackageName(), this.zzb) && sbn.getNotification().bigContentView != null;
    }
}
