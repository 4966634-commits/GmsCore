package com.heytap.sports.cast.watch.lifecycle;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.KeyEvent;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sports.cast.watch.lifecycle.SportCastForegroundConsentDialogHost;
import com.heytap.sports.sportcast.R$string;
import com.heytap.sports.sportcast.R$style;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.orf;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0006*\u0001#\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/SportCastForegroundConsentDialogHost;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "", "sessionId", "q", "(J)V", "Landroid/app/Activity;", "activity", "k", "(Landroid/app/Activity;J)V", CmcdData.STREAMING_FORMAT_HLS, "", Constants.EXTRA_INTENT_ACTION, "j", "(JI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Landroidx/appcompat/app/AlertDialog;", "b", "Landroidx/appcompat/app/AlertDialog;", "dialog", "c", "J", "boundSessionId", "", "d", "Z", "receiverRegistered", "com/heytap/sports/cast/watch/lifecycle/SportCastForegroundConsentDialogHost$receiver$1", "e", "Lcom/heytap/sports/cast/watch/lifecycle/SportCastForegroundConsentDialogHost$receiver$1;", "receiver", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastForegroundConsentDialogHost {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public AlertDialog dialog;

    /* renamed from: c, reason: from kotlin metadata */
    public long boundSessionId;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean receiverRegistered;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SportCastForegroundConsentDialogHost$receiver$1 receiver;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.heytap.sports.cast.watch.lifecycle.SportCastForegroundConsentDialogHost$receiver$1] */
    public SportCastForegroundConsentDialogHost(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.receiver = new BroadcastReceiver() { // from class: com.heytap.sports.cast.watch.lifecycle.SportCastForegroundConsentDialogHost$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1946541957) {
                        if (iHashCode == -1783806464 && action.equals("com.heytap.sports.ACTION_DISMISS_FOREGROUND_CONSENT_DIALOG")) {
                            this.a.h(intent.getLongExtra("extra_session_id", 0L));
                            return;
                        }
                        return;
                    }
                    if (action.equals("com.heytap.sports.ACTION_SHOW_FOREGROUND_CONSENT_DIALOG")) {
                        long longExtra = intent.getLongExtra("extra_session_id", 0L);
                        if (longExtra <= 0) {
                            f2b.v("SportCastFgConsentDialog", "show dialog ignored: invalid sessionId");
                        } else {
                            this.a.q(longExtra);
                        }
                    }
                }
            }
        };
    }

    public static final void l(SportCastForegroundConsentDialogHost sportCastForegroundConsentDialogHost, long j, DialogInterface dialogInterface, int i) {
        sportCastForegroundConsentDialogHost.j(j, 0);
    }

    public static final void m(SportCastForegroundConsentDialogHost sportCastForegroundConsentDialogHost, long j, DialogInterface dialogInterface, int i) {
        sportCastForegroundConsentDialogHost.j(j, 1);
    }

    public static final void n(SportCastForegroundConsentDialogHost sportCastForegroundConsentDialogHost, long j, DialogInterface dialogInterface, int i) {
        sportCastForegroundConsentDialogHost.j(j, 2);
    }

    public static final void o(SportCastForegroundConsentDialogHost sportCastForegroundConsentDialogHost, long j, DialogInterface dialogInterface) {
        if (sportCastForegroundConsentDialogHost.boundSessionId == j) {
            sportCastForegroundConsentDialogHost.dialog = null;
        }
    }

    public static final boolean p(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4 && keyEvent.getAction() == 1;
    }

    public final void h(long sessionId) {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null) {
            return;
        }
        if (!alertDialog.isShowing()) {
            this.dialog = null;
            this.boundSessionId = 0L;
            return;
        }
        if (sessionId > 0) {
            long j = this.boundSessionId;
            if (j != sessionId) {
                f2b.c("SportCastFgConsentDialog", "dismiss ignored: session mismatch want=" + sessionId + " bound=" + j);
                return;
            }
        }
        f2b.o("SportCastFgConsentDialog", "dismiss foreground consent dialog sessionId=" + this.boundSessionId);
        this.boundSessionId = 0L;
        this.dialog = null;
        try {
            alertDialog.dismiss();
        } catch (Exception e) {
            f2b.v("SportCastFgConsentDialog", "dismiss dialog failed: " + e.getMessage());
        }
    }

    public final void i() {
        if (this.receiverRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.sports.ACTION_SHOW_FOREGROUND_CONSENT_DIALOG");
        intentFilter.addAction("com.heytap.sports.ACTION_DISMISS_FOREGROUND_CONSENT_DIALOG");
        orf.a(this.appContext, this.receiver, intentFilter, 4);
        this.receiverRegistered = true;
        f2b.o("SportCastFgConsentDialog", "registered SHOW/DISMISS_FOREGROUND_CONSENT_DIALOG");
    }

    public final void j(long sessionId, int action) {
        f2b.o("SportCastFgConsentDialog", "reportForegroundConsentResult sessionId=" + sessionId + " action=" + action);
        com.heytap.sports.cast.watch.ipc.a.a.u(sessionId, action);
    }

    public final void k(Activity activity, final long sessionId) {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null && alertDialog.isShowing() && this.boundSessionId == sessionId) {
            f2b.c("SportCastFgConsentDialog", "dialog already showing for sessionId=" + sessionId);
            return;
        }
        AlertDialog alertDialog2 = this.dialog;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        this.boundSessionId = sessionId;
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(new ContextThemeWrapper(activity, R$style.sport_cast_always_allow_dialog_theme), com.support.dialog.R$style.COUIAlertDialog_Bottom);
        healthAlertDialogBuilder.setTitle(R$string.sport_cast_foreground_consent_title);
        healthAlertDialogBuilder.setPositiveButton(R$string.sport_cast_watch_launch_consent_view, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.b1k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportCastForegroundConsentDialogHost.l(this.i, sessionId, dialogInterface, i);
            }
        });
        healthAlertDialogBuilder.W(R$string.sport_cast_watch_always_allow_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.c1k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportCastForegroundConsentDialogHost.m(this.i, sessionId, dialogInterface, i);
            }
        }, true);
        healthAlertDialogBuilder.setNegativeButton(R$string.sport_cast_watch_launch_consent_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.d1k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportCastForegroundConsentDialogHost.n(this.i, sessionId, dialogInterface, i);
            }
        });
        healthAlertDialogBuilder.setCancelable(false);
        healthAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.e1k
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SportCastForegroundConsentDialogHost.o(this.i, sessionId, dialogInterface);
            }
        });
        try {
            AlertDialog alertDialogShow = healthAlertDialogBuilder.show();
            alertDialogShow.setCanceledOnTouchOutside(false);
            alertDialogShow.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.f1k
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return SportCastForegroundConsentDialogHost.p(dialogInterface, i, keyEvent);
                }
            });
            this.dialog = alertDialogShow;
            f2b.o("SportCastFgConsentDialog", "foreground consent dialog shown sessionId=" + sessionId);
        } catch (Exception e) {
            this.dialog = null;
            f2b.h("SportCastFgConsentDialog", "show dialog failed: " + e.getMessage(), e);
            com.heytap.sports.cast.watch.ipc.a.a.s(sessionId);
        }
    }

    public final void q(long sessionId) {
        Activity activityN = bt.j().n();
        if (activityN != null && !activityN.isFinishing()) {
            k(activityN, sessionId);
            return;
        }
        f2b.v("SportCastFgConsentDialog", "no Activity for consent dialog, degrade to PANEL sessionId=" + sessionId);
        com.heytap.sports.cast.watch.ipc.a.a.s(sessionId);
    }
}
