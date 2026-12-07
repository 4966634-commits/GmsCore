package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.core.text.HtmlCompat;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfmr implements zzfmp {
    private final Context zza;
    private final zzgcu zzb;
    private boolean zzc;
    private boolean zzd;
    private zzfml zze;

    public zzfmr(Context appContext, zzgcu appsModel) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(appsModel, "appsModel");
        this.zza = appContext;
        this.zzb = appsModel;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    public final void zza() {
        if (this.zzc) {
            this.zzd = true;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    public final void zzb() {
        if (this.zzd) {
            zzfml zzfmlVar = this.zze;
            if (zzfmlVar != null) {
                zzfmlVar.zza.zzf(zzf());
            }
            this.zzc = false;
            this.zzd = false;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    public final void zzc(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.zzc = true;
        String packageName = activity.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String strZzd = this.zzb.zzd(packageName, null);
        if (strZzd == null) {
            strZzd = activity.getString(R.string.app_name_placeholder);
            Intrinsics.checkNotNullExpressionValue(strZzd, "getString(...)");
        }
        activity.getContentResolver().registerContentObserver(zzfms.zzb, false, new zzfmq(this, activity));
        Toast.makeText(activity.getApplicationContext(), HtmlCompat.fromHtml(activity.getString(R.string.enable_notifications_toast, strZzd), 63), 1).show();
        activity.startActivityForResult(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"), 1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    public final void zzd() {
        this.zze = null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    public final void zze(zzfml modelListener) {
        Intrinsics.checkNotNullParameter(modelListener, "modelListener");
        this.zze = modelListener;
    }

    public final boolean zzf() {
        Context context = this.zza;
        String strFlattenToString = new ComponentName(context, (Class<?>) CompanionNotificationListenerService.class).flattenToString();
        Intrinsics.checkNotNullExpressionValue(strFlattenToString, "flattenToString(...)");
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (string == null) {
            String str = zzfms.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Settings string for enabled_notification_listeners was null.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{":"}, false, 0, 6, (Object) null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return false;
        }
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual((String) it2.next(), strFlattenToString)) {
                return true;
            }
        }
        return false;
    }
}
