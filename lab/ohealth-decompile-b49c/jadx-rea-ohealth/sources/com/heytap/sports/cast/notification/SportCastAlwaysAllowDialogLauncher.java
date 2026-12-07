package com.heytap.sports.cast.notification;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.provider.Settings;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sports.cast.notification.SportCastAlwaysAllowDialogLauncher;
import com.heytap.sports.cast.notification.SportLaunchConsentNotificationStyle;
import com.heytap.sports.sportcast.R$string;
import com.heytap.sports.sportcast.R$style;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.l5d;
import com.oplus.aiunit.vision.n1k;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.t2k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/notification/SportCastAlwaysAllowDialogLauncher;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/t2k;", "b", "Lcom/oplus/aiunit/vision/t2k;", "mainScope", "Landroidx/appcompat/app/AlertDialog;", "c", "Landroidx/appcompat/app/AlertDialog;", "dialog", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastAlwaysAllowDialogLauncher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastAlwaysAllowDialogLauncher.kt\ncom/heytap/sports/cast/notification/SportCastAlwaysAllowDialogLauncher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastAlwaysAllowDialogLauncher {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public AlertDialog dialog;

    public SportCastAlwaysAllowDialogLauncher(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        this.mainScope = new t2k(null, 1, null);
    }

    public static final void j(DialogInterface dialogInterface, int i) {
        f2b.o("SportCastAlwaysAllowDialog", "always-allow dialog cancelled");
        pqc.a().a("pageid", "cast.Authorization").a("moduleid", 2).a("position1", 1).b();
    }

    public static final void k(SportCastAlwaysAllowDialogLauncher sportCastAlwaysAllowDialogLauncher, DialogInterface dialogInterface, int i) {
        new n1k().d(sportCastAlwaysAllowDialogLauncher.appContext);
        f2b.o("SportCastAlwaysAllowDialog", "always-allow preference saved");
        pqc.a().a("pageid", "cast.Authorization").a("moduleid", 2).a("position1", 2).b();
    }

    public static final void l(SportCastAlwaysAllowDialogLauncher sportCastAlwaysAllowDialogLauncher, DialogInterface dialogInterface) {
        sportCastAlwaysAllowDialogLauncher.dialog = null;
    }

    public final void f() {
        this.mainScope.c(new SportCastAlwaysAllowDialogLauncher$dismiss$1(this));
    }

    public final void g() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        this.dialog = null;
    }

    public final void h() {
        this.mainScope.c(new SportCastAlwaysAllowDialogLauncher$show$1(this));
    }

    public final void i() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            f2b.c("SportCastAlwaysAllowDialog", "show: already showing");
            return;
        }
        if (!Settings.canDrawOverlays(this.appContext)) {
            f2b.v("SportCastAlwaysAllowDialog", "show: no overlay permission, skip");
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.appContext, R$style.sport_cast_always_allow_dialog_theme);
        SportLaunchConsentNotificationStyle.Companion companion = SportLaunchConsentNotificationStyle.INSTANCE;
        int i = Build.VERSION.SDK_INT;
        e5k e5kVar = e5k.a;
        boolean zD = companion.d(i, e5kVar.a(), l5d.f());
        try {
            AlertDialog alertDialogCreate = new HealthAlertDialogBuilder(contextThemeWrapper, com.support.dialog.R$style.COUIAlertDialog_Bottom).f0(80).setTitle(companion.c(zD, e5kVar.b())).setMessage(companion.a(zD, e5kVar.b())).setCancelable(true).setNegativeButton(R$string.sport_cast_watch_always_allow_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uzj
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    SportCastAlwaysAllowDialogLauncher.j(dialogInterface, i2);
                }
            }).setPositiveButton(R$string.sport_cast_watch_always_allow_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vzj
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    SportCastAlwaysAllowDialogLauncher.k(this.i, dialogInterface, i2);
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.wzj
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    SportCastAlwaysAllowDialogLauncher.l(this.i, dialogInterface);
                }
            }).create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setType(2038);
            }
            alertDialogCreate.show();
            this.dialog = alertDialogCreate;
            f2b.o("SportCastAlwaysAllowDialog", "always-allow overlay dialog shown");
        } catch (Exception e2) {
            this.dialog = null;
            f2b.h("SportCastAlwaysAllowDialog", "show failed: " + e2.getMessage(), e2);
        }
    }
}
