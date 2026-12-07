package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.epona.Request;

@SuppressLint({"LongLogTag"})
/* loaded from: classes7.dex */
public class xyc {
    @RequiresApi(api = 29)
    public static void a(Context context, int i, Uri uri, String str) throws UnSupportedApiVersionException {
        if (vbo.g()) {
            if (az6.o(new Request.b().c("android.app.NotificationManager").b("setZenMode").d("mode", i).e("conditionId", uri).f("reason", str).a()).d().isSuccessful()) {
                return;
            }
            Log.e("NotificationManagerNative", "setZenMode: call failed");
        } else {
            if (!vbo.f()) {
                throw new UnSupportedApiVersionException("Not supported before Q");
            }
            ((NotificationManager) context.getSystemService("notification")).setZenMode(i, uri, str);
        }
    }
}
