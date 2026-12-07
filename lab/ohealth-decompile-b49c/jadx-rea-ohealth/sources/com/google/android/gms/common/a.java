package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C;
import com.google.android.gms.base.R$drawable;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabs;
import com.oplus.aiunit.vision.cdq;
import com.oplus.aiunit.vision.feq;
import com.oplus.aiunit.vision.hdq;
import com.oplus.aiunit.vision.ifq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.j26;
import com.oplus.aiunit.vision.vta;
import com.oplus.aiunit.vision.xca;
import com.oplus.aiunit.vision.yeq;
import com.oplus.aiunit.vision.zoe;

/* loaded from: classes3.dex */
public class a extends b {

    @GuardedBy("lock")
    public String c;
    public static final Object e = new Object();
    public static final a f = new a();
    public static final int d = b.a;

    @NonNull
    public static a m() {
        return f;
    }

    @Override // com.google.android.gms.common.b
    @Nullable
    public Intent b(@Nullable Context context, int i, @Nullable String str) {
        return super.b(context, i, str);
    }

    @Override // com.google.android.gms.common.b
    @Nullable
    public PendingIntent c(@NonNull Context context, int i, int i2) {
        return super.c(context, i, i2);
    }

    @Override // com.google.android.gms.common.b
    @NonNull
    public final String e(int i) {
        return super.e(i);
    }

    @Override // com.google.android.gms.common.b
    public int g(@NonNull Context context) {
        return super.g(context);
    }

    @Override // com.google.android.gms.common.b
    public int h(@NonNull Context context, int i) {
        return super.h(context, i);
    }

    @Override // com.google.android.gms.common.b
    public final boolean j(int i) {
        return super.j(i);
    }

    @Nullable
    public Dialog k(@NonNull Activity activity, int i, int i2, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        return p(activity, i, yeq.b(activity, b(activity, i, "d"), i2), onCancelListener, null);
    }

    @Nullable
    public PendingIntent l(@NonNull Context context, @NonNull ConnectionResult connectionResult) {
        return connectionResult.hasResolution() ? connectionResult.getResolution() : c(context, connectionResult.getErrorCode(), 0);
    }

    public boolean n(@NonNull Activity activity, int i, int i2, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogK = k(activity, i, i2, onCancelListener);
        if (dialogK == null) {
            return false;
        }
        v(activity, dialogK, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public void o(@NonNull Context context, int i) throws Resources.NotFoundException {
        r(context, i, null, d(context, i, 0, "n"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Dialog p(@NonNull Context context, int i, @Nullable yeq yeqVar, @Nullable DialogInterface.OnCancelListener onCancelListener, @Nullable DialogInterface.OnClickListener onClickListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(hdq.c(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strE = hdq.e(context, i);
        if (strE != null) {
            if (yeqVar == null) {
                yeqVar = onClickListener;
            }
            builder.setPositiveButton(strE, yeqVar);
        }
        String strA = hdq.a(context, i);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return builder.create();
    }

    public final boolean q(@NonNull Activity activity, @NonNull vta vtaVar, int i, int i2, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogP = p(activity, i, yeq.d(vtaVar, b(activity, i, "d"), 2), onCancelListener, null);
        if (dialogP == null) {
            return false;
        }
        v(activity, dialogP, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public final void r(Context context, int i, @Nullable String str, @Nullable PendingIntent pendingIntent) throws Resources.NotFoundException {
        int i2;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            w(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strB = hdq.b(context, i);
        String strD = hdq.d(context, i);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) ise.l(context.getSystemService("notification"));
        NotificationCompat.Builder style = new NotificationCompat.Builder(context).setLocalOnly(true).setAutoCancel(true).setContentTitle(strB).setStyle(new NotificationCompat.BigTextStyle().bigText(strD));
        boolean zF = j26.f(context);
        int i3 = R.drawable.stat_sys_warning;
        if (zF) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            style.setSmallIcon(i3).setPriority(2);
            if (j26.g(context)) {
                style.addAction(R$drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R$string.common_open_on_phone), pendingIntent);
            } else {
                style.setContentIntent(pendingIntent);
            }
        } else {
            style.setSmallIcon(R.drawable.stat_sys_warning).setTicker(resources.getString(com.google.android.gms.base.R$string.common_google_play_services_notification_ticker)).setWhen(System.currentTimeMillis()).setContentIntent(pendingIntent).setContentText(strD);
        }
        if (zoe.e()) {
            ise.r(zoe.e());
            synchronized (e) {
                str2 = this.c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(com.google.android.gms.base.R$string.common_google_play_services_notification_channel_name);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            style.setChannelId(str2);
        }
        Notification notificationBuild = style.build();
        if (i == 1 || i == 2 || i == 3) {
            c.sCanceledAvailabilityNotification.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationBuild);
    }

    public final boolean s(@NonNull Context context, @NonNull ConnectionResult connectionResult, int i) throws Resources.NotFoundException {
        PendingIntent pendingIntentL;
        if (xca.a(context) || (pendingIntentL = l(context, connectionResult)) == null) {
            return false;
        }
        r(context, connectionResult.getErrorCode(), null, ifq.a(context, 0, GoogleApiActivity.a(context, pendingIntentL, i, true), ifq.a | C.BUFFER_FLAG_FIRST_SAMPLE));
        return true;
    }

    @NonNull
    public final Dialog t(@NonNull Activity activity, @NonNull DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(hdq.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        v(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    @Nullable
    public final zabs u(Context context, cdq cdqVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabs zabsVar = new zabs(cdqVar);
        ContextCompat.registerReceiver(context, zabsVar, intentFilter, 2);
        zabsVar.a(context);
        if (i(context, "com.google.android.gms")) {
            return zabsVar;
        }
        cdqVar.a();
        zabsVar.b();
        return null;
    }

    public final void v(Activity activity, Dialog dialog, String str, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                SupportErrorDialogFragment.g0(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        ErrorDialogFragment.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    public final void w(Context context) {
        new feq(this, context).sendEmptyMessageDelayed(1, 120000L);
    }
}
