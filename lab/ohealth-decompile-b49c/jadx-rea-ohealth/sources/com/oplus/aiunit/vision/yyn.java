package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lf1;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* loaded from: classes11.dex */
public class yyn extends lf1 {
    public AlertDialog e;

    public class a implements ls {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            if (yyn.this.a != null && yyn.this.a.getClass().getSimpleName().equals(activity.getClass().getSimpleName())) {
                yyn.this.a.getApplication().unregisterActivityLifecycleCallbacks(this);
                yyn.this.p();
                yyn.this.a = null;
            }
        }
    }

    public class b implements qyn {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.qyn
        public void onSuccess() {
            yyn.this.u(this.a);
        }
    }

    public class c extends yv0<z2h<Unit>> {
        public final /* synthetic */ String i;

        public c(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(z2h<Unit> z2hVar) {
            yyn.this.q(this.i);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g("UnPairHelper", "disableUnbindDeviceTryConnectAndDeletePairedRelation fail " + th.getMessage());
            yyn.this.q(this.i);
        }
    }

    public class d implements kp4 {
        public final /* synthetic */ Runnable a;

        public d(Runnable runnable) {
            this.a = runnable;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            f2b.o("UnPairHelper", "send reset msg success");
            ThreadUtils.doInUiThread(this.a);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            f2b.o("UnPairHelper", "send reset msg fail " + dMCallException.getMessage());
            ThreadUtils.doInUiThread(this.a);
        }
    }

    public static class e implements DialogInterface.OnClickListener {
        public WeakReference<yyn> i;

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            yyn yynVar = this.i.get();
            if (yynVar != null) {
                if (yynVar.d != null) {
                    yynVar.d.c();
                }
                yynVar.w(false);
                yynVar.z(yynVar.b);
            }
        }

        public e(yyn yynVar) {
            this.i = new WeakReference<>(yynVar);
        }
    }

    public yyn(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        this.a.getApplication().registerActivityLifecycleCallbacks(new a());
    }

    public final void p() {
        AlertDialog alertDialog = this.e;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.e.cancel();
    }

    public final void q(String str) {
        p();
        lf1.a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public boolean r() {
        AppCompatActivity appCompatActivity = this.a;
        return (appCompatActivity == null || appCompatActivity.isFinishing() || this.a.isDestroyed()) ? false : true;
    }

    public final /* synthetic */ void s(String str) {
        ryn.a.c(str, this.c).subscribe(new c(str));
    }

    public final /* synthetic */ void t(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        lf1.a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void u(final String str) {
        if (!r()) {
            f2b.c("UnPairHelper", "sendReset: isActivityAvail");
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.xyn
            @Override // java.lang.Runnable
            public final void run() {
                this.i.s(str);
            }
        };
        if (!pyn.a(str).J0()) {
            runnable.run();
        } else {
            f2b.c("UnPairHelper", " start send reset message to watch");
            lo4.deviceMultiple.callApi.l(tq5.a.c, d5c.U(), new d(runnable), kq4.c.a, 10000L, 0);
        }
    }

    public final void v() {
        if (!r()) {
            f2b.c("UnPairHelper", "shouSecond: isActivityAvail");
            return;
        }
        f2b.c("MoreSettingsPresenter", " showSecondConfirmationDialog");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.a);
        cOUIAlertDialogBuilder.setTitle(pyn.a(this.b).H2(false));
        cOUIAlertDialogBuilder.setPositiveButton(com.heytap.health.device_settings.impl.R$string.settings_unbind_text_01, new e()).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.wyn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.t(dialogInterface, i);
            }
        }).setCancelable(false).show().setCanceledOnTouchOutside(false);
    }

    public final void w(boolean z) {
        if (!r()) {
            f2b.c("UnPairHelper", "showUnbindDialog: isActivityAvail");
            return;
        }
        if (this.e == null) {
            this.e = af2.a.b(this.a, z ? com.heytap.health.device_settings.impl.R$string.settings_unbinding_checking : com.heytap.health.device_settings.impl.R$string.settings_unbinding_text_new);
        }
        ed0.a(this.e);
    }

    public void x(String str, String str2, boolean z) {
        if (!r()) {
            f2b.c("UnPairHelper", "unPair: isActivityAvail " + this.a);
            return;
        }
        this.b = str;
        this.c = str2;
        f2b.c("UnPairHelper", "unPair mac:" + this.b + ",model:" + this.c + ",checkNfcAndEsim:" + z);
        v();
    }

    public void y(String str, String str2) {
        if (r()) {
            ryn.a.e(this.a, this.b, this.c, new b(str));
        } else {
            f2b.c("UnPairHelper", "unbindAfter: isActivityAvail");
        }
    }

    public final void z(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        y(str, this.c);
    }
}
