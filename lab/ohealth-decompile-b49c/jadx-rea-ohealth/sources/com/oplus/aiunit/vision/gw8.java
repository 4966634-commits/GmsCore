package com.oplus.aiunit.vision;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ni3;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class gw8 {
    public final ExecutorService a = Executors.newSingleThreadExecutor(new opc("Firebase-Messaging-Network-Io"));
    public final Context b;
    public final com.google.firebase.messaging.c c;

    public gw8(Context context, com.google.firebase.messaging.c cVar) {
        this.b = context;
        this.c = cVar;
    }

    public static Bundle a(PackageManager packageManager, String str) {
        try {
            Bundle bundle = packageManager.getApplicationInfo(str, 128).metaData;
            if (bundle != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e) {
            f2b.v("FirebaseMessaging", "O Couldn't get own application info: " + e);
        }
        return Bundle.EMPTY;
    }

    public void b() throws JSONException {
        Bundle bundleA = a(this.b.getPackageManager(), this.b.getPackageName());
        r0a r0aVarD = d();
        Context context = this.b;
        com.google.firebase.messaging.c cVar = this.c;
        ni3.a aVarD = ni3.d(context, context, cVar, ni3.k(context, cVar.k(), bundleA), bundleA);
        e(aVarD.a, r0aVarD);
        c(aVarD);
    }

    public final void c(ni3.a aVar) {
        ((NotificationManager) this.b.getSystemService("notification")).notify(aVar.b, aVar.c, aVar.a.build());
    }

    @Nullable
    public final r0a d() {
        r0a r0aVarC = r0a.C(this.c.p("gcm.n.image"));
        if (r0aVarC != null) {
            r0aVarC.T(this.a);
        }
        return r0aVarC;
    }

    public final void e(NotificationCompat.Builder builder, @Nullable r0a r0aVar) {
        if (r0aVar != null) {
            try {
                Bitmap bitmap = (Bitmap) mmm.b(r0aVar.S(), 5L, TimeUnit.SECONDS);
                builder.setLargeIcon(bitmap);
                builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmap).bigLargeIcon((Bitmap) null));
            } catch (InterruptedException unused) {
                f2b.v("FirebaseMessaging", "O Interrupted while downloading image, showing notification without it");
                r0aVar.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                f2b.v("FirebaseMessaging", "O Failed to download image: " + String.valueOf(e.getCause()));
            } catch (TimeoutException unused2) {
                f2b.v("FirebaseMessaging", "O Failed to download image in time, showing notification without it");
                r0aVar.close();
            }
        }
    }
}
