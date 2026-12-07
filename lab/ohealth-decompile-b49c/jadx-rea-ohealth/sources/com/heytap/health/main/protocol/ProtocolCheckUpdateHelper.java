package com.heytap.health.main.protocol;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.international.R;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.m2f;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nye;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ol0;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.yb1;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class ProtocolCheckUpdateHelper implements m2f.b, LifecycleEventObserver {
    public AlertDialog i;
    public long j = -1;
    public long k = -1;

    public class a extends yb1<ProtocolUpdateBean> {
        public final /* synthetic */ Activity i;

        public a(Activity activity) {
            this.i = activity;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.g("ProtocolCheckUpdateHelper", "checkIfUpdateStatement onFailure()" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(ProtocolUpdateBean protocolUpdateBean) throws NumberFormatException {
            int minAppVersion;
            int maxAppVersion;
            f2b.o("ProtocolCheckUpdateHelper", "checkIfUpdateStatement onSuccess()" + protocolUpdateBean);
            if (protocolUpdateBean == null) {
                return;
            }
            ProtocolCheckUpdateHelper.this.j = hnh.m("health_oobe_protocol").r("privacy_version", -1L);
            if (protocolUpdateBean.getPrivacyVersion() != null) {
                minAppVersion = protocolUpdateBean.getPrivacyVersion().getMinAppVersion();
                maxAppVersion = protocolUpdateBean.getPrivacyVersion().getMaxAppVersion();
                ProtocolCheckUpdateHelper.this.k = protocolUpdateBean.getPrivacyVersion().getVersion();
                f2b.o("ProtocolCheckUpdateHelper", "privacyVersion from net:" + ProtocolCheckUpdateHelper.this.k + ",last cache userVersion:" + ProtocolCheckUpdateHelper.this.j);
            } else {
                minAppVersion = -1;
                maxAppVersion = -1;
            }
            ProtocolCheckUpdateHelper.this.G(minAppVersion, maxAppVersion);
            f2b.o("ProtocolCheckUpdateHelper", "lastPrivacyVersion:" + ProtocolCheckUpdateHelper.this.j + ",privacyVersion:" + ProtocolCheckUpdateHelper.this.k + ",nowAppVersion:" + ml0.g());
            ProtocolCheckUpdateHelper protocolCheckUpdateHelper = ProtocolCheckUpdateHelper.this;
            if (!protocolCheckUpdateHelper.u(protocolCheckUpdateHelper.j)) {
                f2b.o("ProtocolCheckUpdateHelper", "has no cache protocol version");
                ProtocolCheckUpdateHelper.this.F();
                return;
            }
            boolean z = ProtocolCheckUpdateHelper.this.z();
            f2b.o("ProtocolCheckUpdateHelper", "** needUpdatePrivacy ** " + z);
            if (z) {
                ProtocolCheckUpdateHelper.this.K(this.i);
            }
        }
    }

    public class b extends yb1<ProtocolUpdateBean> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            hnh.m("health_oobe_protocol").B("key_last_agree_time_cache", this.i);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(ProtocolUpdateBean protocolUpdateBean) {
            if (protocolUpdateBean == null) {
                hnh.m("health_oobe_protocol").B("key_last_agree_time_cache", this.i);
                return;
            }
            ProtocolCheckUpdateHelper.C(protocolUpdateBean.getPrivacyVersion().getVersion() + "", this.i);
        }
    }

    public class c extends yb1<Object> {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public c(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("ProtocolCheckUpdateHelper", "onFailure() called with: e = [" + th + "], errMsg = [" + str + "]");
            ProtocolCheckUpdateHelper.H(this.i, this.j);
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void d(Object obj) {
            f2b.c("ProtocolCheckUpdateHelper", "onSuccess() called with: result = [" + obj + "]");
            hnh.m("health_oobe_protocol").H("key_report");
            hnh.m("health_oobe_protocol").H("key_last_agree_time_cache");
        }
    }

    public static void B(String str) {
        f2b.c("ProtocolCheckUpdateHelper", "recordAgreeTime() called with: time = [" + str + "]");
        E().subscribe(new b(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void C(String str, String str2) {
        String strE = GsonUtil.e(nye.a(str, str2));
        f2b.c("ProtocolCheckUpdateHelper", "report() called with: json = [" + strE + "]");
        ocd<BaseResponse<Object>> ocdVarB = nye.b("privacyApp", strE);
        if (ocdVarB == null) {
            return;
        }
        ocdVarB.subscribe(new c(str, str2));
    }

    public static ocd<BaseResponse<ProtocolUpdateBean>> E() {
        HashMap map = new HashMap();
        map.put("contentType", 0);
        map.put("langCode", bra.d().replace("_", "-"));
        map.put("appPackName", tg0.a);
        map.put("osType", 1);
        map.put("appVersion", Integer.valueOf(ml0.g()));
        f2b.o("ProtocolCheckUpdateHelper", "==== request ==== " + map);
        return ((ol0) k3h.c(ol0.class)).a(map).D0(mqh.d()).h0(oc0.b());
    }

    public static void H(String str, String str2) {
        f2b.c("ProtocolCheckUpdateHelper", "saveReport() called with: version = [" + str + "], time = [" + str2 + "]");
        hnh hnhVarM = hnh.m("health_oobe_protocol");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        hnhVarM.B("key_report", sb.toString());
    }

    public final boolean A(long j, String str) throws NumberFormatException {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length != 3) {
            f2b.g("ProtocolCheckUpdateHelper", "needUpdateProto needUpdateUser msg from sp wrong:" + Arrays.toString(strArrSplit));
            return false;
        }
        try {
            long j2 = Long.parseLong(strArrSplit[2]);
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            f2b.o("ProtocolCheckUpdateHelper", "needUpdateProto oldProto:" + j + ",newProto:" + j2 + ",minApp:" + i + ",maxApp:" + i2);
            if (j < j2) {
                if (v(i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (NumberFormatException e) {
            f2b.g("ProtocolCheckUpdateHelper", "needUpdateProto error:" + e.getMessage());
            return false;
        }
    }

    public final void D() {
        String strT = hnh.m("health_oobe_protocol").t("key_report");
        String strT2 = hnh.m("health_oobe_protocol").t("key_last_agree_time_cache");
        f2b.c("ProtocolCheckUpdateHelper", "reportIfNeed cache is " + strT + ", lastRecordTime is " + strT2);
        if (TextUtils.isEmpty(strT)) {
            if (TextUtils.isEmpty(strT2)) {
                return;
            }
            B(strT2);
        } else {
            String[] strArrSplit = strT.split("-");
            if (strArrSplit.length == 2) {
                C(strArrSplit[0], strArrSplit[1]);
            }
        }
    }

    public final void F() {
        f2b.o("ProtocolCheckUpdateHelper", "saveNetVersion privacy:" + this.k);
        hnh.m("health_oobe_protocol").A("privacy_version", q(s()));
    }

    public final void G(int i, int i2) {
        f2b.o("ProtocolCheckUpdateHelper", "saveNewNetVersion privacy:" + this.k + ",minPrivacyApp:" + i + ", maxPrivacyApp:" + i2);
        if (this.k != -1) {
            hnh.m("health_oobe_protocol").B("net_privacy_version", r(i, i2, this.k));
        }
    }

    public final View I(Context context, boolean z) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.lib_base_statement_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.statement_ua_title)).setText(R.string.app_user_instructions_v1);
        J(context, (TextView) viewInflate.findViewById(R.id.statement_ua_content), z);
        return viewInflate;
    }

    public final void J(Context context, TextView textView, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        m2f m2fVar = new m2f(this);
        String string = context.getString(R.string.app_health_personal_policy);
        if (z) {
            String str = String.format(context.getString(R.string.app_user_instructions_content), string);
            spannableStringBuilder.append((CharSequence) str);
            int iLastIndexOf = str.lastIndexOf(string);
            spannableStringBuilder.setSpan(m2fVar.b(), iLastIndexOf, string.length() + iLastIndexOf, 33);
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
    }

    public final void K(final Activity activity) throws NumberFormatException {
        f2b.o("ProtocolCheckUpdateHelper", "== showProtocolUpdateDialog ==");
        final boolean z = z();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j2f
            @Override // java.lang.Runnable
            public final void run() {
                this.i.y(z, activity);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.m2f.b
    public void a() {
        f2b.o("ProtocolCheckUpdateHelper", "onClickPrivacyProtocol");
        u1.c().a("/settings/PrivacyStatementActivity").navigation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(Activity activity) {
        D();
        if (z()) {
            K(activity);
            return;
        }
        f2b.c("ProtocolCheckUpdateHelper", "checkIfUpdateStatement() called with: context = [" + activity + "]");
        ((LifecycleOwner) activity).getLifecycle().addObserver(this);
        E().subscribe(new a(activity));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        f2b.o("ProtocolCheckUpdateHelper", "onStateChanged event:" + event + ", dialog:" + this.i);
        if (event.equals(Lifecycle.Event.ON_DESTROY)) {
            AlertDialog alertDialog = this.i;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.i = null;
            }
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    public void p(Activity activity) {
        f2b.c("ProtocolCheckUpdateHelper", "clearAndCheck called() " + activity);
        hnh.m("health_oobe_protocol").H("key_report");
        hnh.m("health_oobe_protocol").H("key_last_agree_time_cache");
        hnh.m("health_oobe_protocol").z("privacy_version", 0);
        hnh.m("health_oobe_protocol").z("net_privacy_version", 0);
        o(activity);
    }

    public final long q(String str) {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length != 3) {
            f2b.g("ProtocolCheckUpdateHelper", "decodeVersionMsg needUpdateUser msg from sp wrong:" + Arrays.toString(strArrSplit));
            return -1L;
        }
        try {
            return Long.parseLong(strArrSplit[2]);
        } catch (NumberFormatException e) {
            f2b.g("ProtocolCheckUpdateHelper", "decodeVersionMsg error:" + e.getMessage());
            return -1L;
        }
    }

    public final String r(int i, int i2, long j) {
        return i + "/" + i2 + "/" + j;
    }

    public final String s() {
        return hnh.m("health_oobe_protocol").u("net_privacy_version", String.valueOf(-1L));
    }

    public final long t() {
        return hnh.m("health_oobe_protocol").r("privacy_version", -1L);
    }

    public final boolean u(long j) {
        boolean z = j != -1;
        f2b.o("ProtocolCheckUpdateHelper", "hasCacheProtocolVersion privacyVersionCode:" + j + ", hasCacheProtocolVersion is " + z);
        return z;
    }

    public final boolean v(int i, int i2) {
        if (i2 == 0) {
            f2b.g("ProtocolCheckUpdateHelper", "isInValidArea maxAppVersion is zero");
            i2 = ml0.g();
        }
        return ml0.g() >= i && ml0.g() <= i2;
    }

    public final /* synthetic */ void w(DialogInterface dialogInterface, int i) {
        f2b.o("ProtocolCheckUpdateHelper", "put newPrivacyVersionCode,newUserVersionCode in sp");
        F();
        C(q(s()) + "", System.currentTimeMillis() + "");
    }

    public final /* synthetic */ void x(DialogInterface dialogInterface, int i) {
        F();
        hnh.l().H("statement_region_key");
        hnh.m(LaunchConstant.OOBE_NAME).H(LaunchConstant.IS_AGREE_PROTOCOL);
        hnh.l().D("has_launched", false);
        hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false);
        bt.j().i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void y(boolean z, Activity activity) {
        if (!z) {
            f2b.o("ProtocolCheckUpdateHelper", "no need to show Dialog");
            return;
        }
        f2b.o("ProtocolCheckUpdateHelper", "showProtocolUpdateDialog time to show Dialog");
        if (activity == 0 || activity.isDestroyed() || activity.isFinishing()) {
            f2b.g("ProtocolCheckUpdateHelper", "activity is invalid, don't show dialog");
            return;
        }
        ((LifecycleOwner) activity).getLifecycle().addObserver(this);
        AlertDialog alertDialogCreate = new AlertDismissDialog.Builder(activity).setView(I(activity, z)).setCancelable(false).setPositiveButton(R.string.app_ua_agree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.k2f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.w(dialogInterface, i);
            }
        }).setNegativeButton(R.string.app_tourist_protocol_not_agree_now, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.l2f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.x(dialogInterface, i);
            }
        }).create();
        this.i = alertDialogCreate;
        alertDialogCreate.show();
    }

    public final boolean z() throws NumberFormatException {
        boolean zA = A(t(), s());
        f2b.o("ProtocolCheckUpdateHelper", "needUpdatePrivacy hasAgreePrivacyAndUser: needUpdatePrivacy is " + zA);
        return zA;
    }
}
