package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.operation.ecg.business.EcgActivationActivity;
import com.heytap.health.operation.ecg.helper.EcgRegionController;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.oplus.aiunit.vision.n56;
import com.oplus.aiunit.vision.t84;
import com.oplus.aiunit.vision.yp6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010!\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0010*\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/yp6;", "", "<init>", "()V", "Landroid/view/View;", "transitionView", "", "isDataEmpty", "", "j", "(Landroid/view/View;Z)V", "Lkotlin/Function1;", "Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;", "onActiveMsgBack", "n", "(Lkotlin/jvm/functions/Function1;)V", "", "area", "r", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "oriAction", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", TtmlNode.TAG_P, "(Landroid/content/Context;)V", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "posBtnText", "negPosText", "onClickPos", "t", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "q", "(I)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "(Landroid/view/View;)V", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class yp6 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ Context j;
        public final /* synthetic */ Function0<Unit> k;

        public b(Context context, Function0<Unit> function0) {
            this.j = context;
            this.k = function0;
        }

        public static final Unit c() {
            f2b.o("EcgActivateOp", "Age too young to meet the requirements");
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            b(((Number) obj).intValue());
        }

        public final void b(int i) {
            if (i < tq6.i) {
                yp6 yp6Var = yp6.this;
                yp6Var.t(this.j, yp6Var.q(com.heytap.health.operation.R$string.operation_ecg_age_not_suitable), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_age_not_suitable_content), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_age_not_knew), null, new Function0() { // from class: com.oplus.aiunit.vision.zp6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return yp6.b.c();
                    }
                });
                return;
            }
            EcgRegionController ecgRegionController = new EcgRegionController();
            f2b.o("EcgActivateOp", "checkOnClickActivateButton check sim state");
            if (!ecgRegionController.k()) {
                f2b.g("EcgActivateOp", "checkOnClickActivateButton no sim card");
                yp6 yp6Var2 = yp6.this;
                yp6.u(yp6Var2, this.j, yp6Var2.q(com.heytap.health.operation.R$string.operation_ecg_activate_sim_title), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_activate_sim_content), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_activate_i_know), null, null, 32, null);
                return;
            }
            t84.Companion companion = t84.INSTANCE;
            if (ecgRegionController.h(companion.a())) {
                f2b.o("EcgActivateOp", "user in no activate country");
                this.k.invoke();
                return;
            }
            f2b.o("EcgActivateOp", "checkOnClickActivateButton check country");
            if (ecgRegionController.i(companion.a())) {
                this.k.invoke();
                return;
            }
            f2b.g("EcgActivateOp", "checkOnClickActivateButton not in white country list");
            if (ecgRegionController.j()) {
                f2b.o("EcgActivateOp", "country white list is null");
                iin.e(yp6.this.q(com.heytap.health.base.R$string.lib_base_network_error_tips));
            } else {
                yp6 yp6Var3 = yp6.this;
                yp6.u(yp6Var3, this.j, yp6Var3.q(com.heytap.health.operation.R$string.operation_ecg_activate_country_title), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_activate_country_content), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_activate_i_know), null, null, 32, null);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ Context j;

        public c(Context context) {
            this.j = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c() {
            f2b.o("EcgActivateOp", "Age requirement not met");
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            yp6 yp6Var = yp6.this;
            yp6Var.t(this.j, yp6Var.q(com.heytap.health.operation.R$string.operation_ecg_age_not_suitable), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_age_not_suitable_content), yp6.this.q(com.heytap.health.operation.R$string.operation_ecg_age_not_knew), null, new Function0() { // from class: com.oplus.aiunit.vision.aq6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return yp6.c.c();
                }
            });
            f2b.o("EcgActivateOp", " getAccountManager age fail " + throwable.getMessage());
        }
    }

    public static final Unit k(long j, yp6 yp6Var, View view, boolean z, EcgActiveStateBean ecgActiveStateBean) {
        f2b.o("EcgActivateOp", "getActivateMsg costTime:" + (System.currentTimeMillis() - j));
        f2b.o("EcgActivateOp", "checkIfCanActivate getActivateMsg countryCode:" + ecgActiveStateBean);
        if (ecgActiveStateBean == null) {
            yp6Var.s(view);
            return Unit.INSTANCE;
        }
        EcgRegionController ecgRegionController = new EcgRegionController();
        String area = ecgActiveStateBean.area;
        Intrinsics.checkNotNullExpressionValue(area, "area");
        if (!ecgRegionController.h(area)) {
            String area2 = ecgActiveStateBean.area;
            Intrinsics.checkNotNullExpressionValue(area2, "area");
            if (!ecgRegionController.i(area2)) {
                if (z) {
                    yp6Var.z(view);
                } else {
                    yp6Var.A(view);
                }
                return Unit.INSTANCE;
            }
        }
        if (z) {
            yp6Var.s(view);
            return Unit.INSTANCE;
        }
        yp6Var.A(view);
        return Unit.INSTANCE;
    }

    public static final Unit m(yp6 yp6Var, Context context) {
        yp6Var.p(context);
        return Unit.INSTANCE;
    }

    public static final void o(Function1 function1, EcgActiveStateBean ecgActiveStateBean) {
        function1.invoke(ecgActiveStateBean);
    }

    public static /* synthetic */ void u(yp6 yp6Var, Context context, String str, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
        if ((i & 32) != 0) {
            function0 = null;
        }
        yp6Var.t(context, str, str2, str3, str4, function0);
    }

    public static final void v(String str, Context context, String str2, String str3, String str4, final Function0 function0) throws Resources.NotFoundException {
        if (str == null || str.length() == 0) {
            new AlertDismissDialog.Builder(context).setTitle(str2).setMessage(str3).setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vp6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    yp6.w(function0, dialogInterface, i);
                }
            }).show();
        } else {
            new AlertDismissDialog.Builder(context).setTitle(str2).setMessage(str3).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.wp6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    yp6.x(dialogInterface, i);
                }
            }).setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.xp6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    yp6.y(function0, dialogInterface, i);
                }
            }).show();
        }
    }

    public static final void w(Function0 function0, DialogInterface dialogInterface, int i) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void x(DialogInterface dialogInterface, int i) {
    }

    public static final void y(Function0 function0, DialogInterface dialogInterface, int i) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void A(View transitionView) {
        f2b.o("EcgActivateOp", "toEcgH5");
        Activity activityL = bt.j().l();
        if (activityL != null && transitionView != null) {
            Intent intent = new Intent(activityL, (Class<?>) OperationWebViewActivity.class);
            intent.putExtra("jumpUrl", "ecg/index.html");
            at.INSTANCE.c(activityL, intent, transitionView);
        } else {
            Context contextA = jf8.a();
            Intent intent2 = new Intent(jf8.a(), (Class<?>) OperationWebViewActivity.class);
            intent2.addFlags(268435456);
            intent2.putExtra("jumpUrl", "ecg/index.html");
            contextA.startActivity(intent2);
        }
    }

    public final void j(@Nullable final View transitionView, final boolean isDataEmpty) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        f2b.o("EcgActivateOp", "doCheckIfCanActivate");
        sq6 sq6Var = sq6.a;
        boolean zA = sq6Var.a();
        boolean zIsLogin = bm.a().isLogin();
        boolean zB = sq6Var.b();
        f2b.o("EcgActivateOp", "checkIfCanActivate isLogin:" + zIsLogin + ", bindDevice:" + zA + ", isDeviceSupport:" + zB);
        if (zIsLogin) {
            n(new Function1() { // from class: com.oplus.aiunit.vision.rp6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return yp6.k(jCurrentTimeMillis, this, transitionView, isDataEmpty, (EcgActiveStateBean) obj);
                }
            });
            return;
        }
        if (!zA) {
            z(transitionView);
        } else if (zB) {
            z(transitionView);
        } else {
            A(transitionView);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void l(@NotNull final Context context, @NotNull Function0<Unit> oriAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oriAction, "oriAction");
        f2b.o("EcgActivateOp", "checkOnClickActivateButton");
        if (!(context instanceof Activity)) {
            f2b.g("EcgActivateOp", "checkOnClickActivateButton context invalid!!!");
            return;
        }
        if (!wrc.e()) {
            f2b.o("EcgActivateOp", "checkOnClickActivateButton no network");
            iin.e(q(com.heytap.health.base.R$string.lib_base_network_error_tips));
            return;
        }
        f2b.o("EcgActivateOp", "checkOnClickActivateButton check Login");
        if (!bm.a().isLogin()) {
            f2b.o("EcgActivateOp", "checkOnClickActivateButton no Login");
            t(context, q(com.heytap.health.operation.R$string.operation_ecg_activate_login_title), q(com.heytap.health.operation.R$string.operation_ecg_activate_login_content), q(com.heytap.health.operation.R$string.operation_ecg_activate_login), q(com.heytap.health.base.R$string.lib_base_share_dialog_cancel), new Function0() { // from class: com.oplus.aiunit.vision.tp6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return yp6.m(this.i, context);
                }
            });
        } else {
            new EcgRegionController().n();
            f2b.o("EcgActivateOp", "Age requirement check");
            bm.a().getAge().b(new b(context, oriAction), new c(context));
        }
    }

    public final void n(@NotNull final Function1<? super EcgActiveStateBean, Unit> onActiveMsgBack) {
        Intrinsics.checkNotNullParameter(onActiveMsgBack, "onActiveMsgBack");
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        ((IDeviceSettingService) objNavigation).W1(new ci3() { // from class: com.oplus.aiunit.vision.sp6
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                yp6.o(onActiveMsgBack, (EcgActiveStateBean) obj);
            }
        });
    }

    public final void p(Context context) {
        f2b.o("EcgActivateOp", "goLogin");
        n56 n56VarC = lz5.c();
        if (Intrinsics.areEqual(n56VarC, n56.c.c)) {
            IAccount iAccountA = bm.a();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            iAccountA.k((Activity) context);
            return;
        }
        if (Intrinsics.areEqual(n56VarC, n56.d.c)) {
            IAccount iAccountA2 = bm.a();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            iAccountA2.k((Activity) context);
        } else if (Intrinsics.areEqual(n56VarC, n56.e.c)) {
            IAccount iAccountA3 = bm.a();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            iAccountA3.l((Activity) context, IAccount.HealthBrand.ONEPLUS);
        } else if (Intrinsics.areEqual(n56VarC, n56.f.c)) {
            IAccount iAccountA4 = bm.a();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            iAccountA4.l((Activity) context, IAccount.HealthBrand.OPPO);
        } else {
            IAccount iAccountA5 = bm.a();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            iAccountA5.k((Activity) context);
        }
    }

    public final String q(int i) {
        String string = jf8.a().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean r(@NotNull String area) {
        Intrinsics.checkNotNullParameter(area, "area");
        EcgRegionController ecgRegionController = new EcgRegionController();
        return ecgRegionController.h(area) || ecgRegionController.i(area);
    }

    public final void s(View transitionView) {
        f2b.o("EcgActivateOp", "oriActivateProcess");
        ((IECGService) u1.c().g(IECGService.class)).m(true, transitionView);
    }

    public final void t(final Context context, final String title, final String content, final String posBtnText, final String negPosText, final Function0<Unit> onClickPos) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.up6
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                yp6.v(negPosText, context, title, content, posBtnText, onClickPos);
            }
        });
    }

    public final void z(View transitionView) {
        Activity activityN;
        f2b.o("EcgActivateOp", "toEcgActivePage");
        if (transitionView != null && (activityN = bt.j().n()) != null) {
            Intent intent = new Intent(activityN, (Class<?>) EcgActivationActivity.class);
            intent.addFlags(268435456);
            at.INSTANCE.c(activityN, intent, transitionView);
        } else {
            Context contextA = jf8.a();
            Intent intent2 = new Intent(contextA, (Class<?>) EcgActivationActivity.class);
            intent2.addFlags(268435456);
            contextA.startActivity(intent2);
        }
    }
}
