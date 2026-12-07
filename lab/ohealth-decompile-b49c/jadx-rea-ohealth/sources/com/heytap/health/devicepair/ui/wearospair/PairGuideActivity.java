package com.heytap.health.devicepair.ui.wearospair;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.service.SetupService;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.view.PairFailView;
import com.heytap.health.wearos.SetupNavigator;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kk3;
import com.oplus.aiunit.vision.kx1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xkd;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J(\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/devicepair/ui/wearospair/PairGuideActivity;", "Lcom/heytap/health/base/BaseOobeActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "hb", "onDestroy", "Lcom/heytap/health/account/IAccount$HealthBrand;", "currentBrand", "Sa", "(Lcom/heytap/health/account/IAccount$HealthBrand;)V", "fb", "", "deviceMac", "deviceModel", "", "transfer", "Ua", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/watchpair/view/PairFailView;", "o", "Lcom/heytap/health/watchpair/view/PairFailView;", "pairView", "Lcom/oplus/aiunit/vision/kx1;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/kx1;", "mBluetoothPermissionTool", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PairGuideActivity extends BaseOobeActivity {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "PairGuideActivity";

    /* renamed from: o, reason: from kotlin metadata */
    public PairFailView pairView;

    /* renamed from: p, reason: from kotlin metadata */
    public kx1 mBluetoothPermissionTool;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/devicepair/ui/wearospair/PairGuideActivity$a", "Lcom/alibaba/android/arouter/facade/callback/NavCallback;", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "", "onArrival", "(Lcom/alibaba/android/arouter/facade/Postcard;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends NavCallback {
        public a() {
        }

        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onArrival(Postcard postcard) {
            Intrinsics.checkNotNullParameter(postcard, "postcard");
            bm.a().j(PairGuideActivity.this);
        }
    }

    public static final void Ta(PairGuideActivity pairGuideActivity, View view) {
        pairGuideActivity.fb();
    }

    public static final void Va(PairGuideActivity pairGuideActivity, View view) {
        xkd.u(pairGuideActivity, false, false, 0L, null, 30, null);
    }

    public static final boolean Wa(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.M8();
    }

    public static final void Xa(PairGuideActivity pairGuideActivity, View view) {
        xkd.u(pairGuideActivity, false, false, 0L, null, 30, null);
    }

    public static final boolean Ya(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return !applyMode.v8();
    }

    public static final void Za(PairGuideActivity pairGuideActivity, View view) {
        pairGuideActivity.hb();
    }

    public static final void ab(PairGuideActivity pairGuideActivity, View view) {
        xkd.u(pairGuideActivity, false, false, 0L, null, 30, null);
    }

    public static final boolean bb(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    public static final void cb(PairGuideActivity pairGuideActivity, View view) {
        xkd.u(pairGuideActivity, false, false, 0L, null, 30, null);
    }

    public static final void db(final PairGuideActivity pairGuideActivity, View view) {
        al0.e(jf8.a());
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.y6e
            @Override // java.lang.Runnable
            public final void run() {
                PairGuideActivity.eb(this.i);
            }
        }, 500L);
    }

    public static final void eb(PairGuideActivity pairGuideActivity) {
        bt.j().i();
        c0f.i(pairGuideActivity, "checkIsApplicable");
    }

    public static final void gb(PairGuideActivity pairGuideActivity) {
        pairGuideActivity.finish();
    }

    public final void Sa(IAccount.HealthBrand currentBrand) {
        String string;
        String string2 = getString(R$string.oobe_account_device_notmatch_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (currentBrand == IAccount.HealthBrand.ONEPLUS) {
            string = getString(R$string.oobe_account_device_notmatch_tip_oneplus_account);
            Intrinsics.checkNotNull(string);
        } else {
            string = getString(R$string.oobe_account_device_notmatch_tip_oppo_account);
            Intrinsics.checkNotNull(string);
        }
        PairFailView pairFailView = this.pairView;
        PairFailView pairFailView2 = null;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView = null;
        }
        pairFailView.setVisibility(0);
        PairFailView pairFailView3 = this.pairView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView3 = null;
        }
        pairFailView3.setTopImg(R$drawable.oobe_fail_error);
        PairFailView pairFailView4 = this.pairView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView4 = null;
        }
        pairFailView4.p(string2, string);
        PairFailView pairFailView5 = this.pairView;
        if (pairFailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView5 = null;
        }
        String string3 = getString(R$string.oobe_pair_exit_login);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        pairFailView5.o(string3, "");
        PairFailView pairFailView6 = this.pairView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
        } else {
            pairFailView2 = pairFailView6;
        }
        pairFailView2.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o6e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PairGuideActivity.Ta(this.i, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Ua(String str, String str2, boolean z, Continuation<? super Boolean> continuation) {
        PairGuideActivity$checkIsSupport$1 pairGuideActivity$checkIsSupport$1;
        ?? r2;
        Object objM4889constructorimpl;
        boolean z2;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof PairGuideActivity$checkIsSupport$1) {
            pairGuideActivity$checkIsSupport$1 = (PairGuideActivity$checkIsSupport$1) continuation;
            int i = pairGuideActivity$checkIsSupport$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                pairGuideActivity$checkIsSupport$1.label = i - Integer.MIN_VALUE;
            } else {
                pairGuideActivity$checkIsSupport$1 = new PairGuideActivity$checkIsSupport$1(this, continuation);
            }
        }
        Object obj = pairGuideActivity$checkIsSupport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = pairGuideActivity$checkIsSupport$1.label;
        boolean z3 = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            kk3 kk3VarE = ur5.e(str2);
            PairFailView pairFailView = null;
            if (!((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.n6e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(PairGuideActivity.Ya((DeviceModel) obj2));
                }
            })).booleanValue()) {
                if (((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.s6e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(PairGuideActivity.bb((DeviceModel) obj2));
                    }
                })).booleanValue()) {
                    dk3.Companion aVar = dk3.INSTANCE;
                    boolean zK = aVar.a(this).getIsApplicable();
                    boolean zH = aVar.a(this).getGmsIsSupportWearable();
                    ?? r14 = (zK && zH) ? 1 : 0;
                    if (r14 == 0) {
                        PairFailView pairFailView2 = this.pairView;
                        if (pairFailView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pairView");
                            pairFailView2 = null;
                        }
                        pairFailView2.setVisibility(0);
                        PairFailView pairFailView3 = this.pairView;
                        if (pairFailView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pairView");
                            pairFailView3 = null;
                        }
                        pairFailView3.setTopImg(R$drawable.oobe_fail_error);
                        if (!zK) {
                            PairFailView pairFailView4 = this.pairView;
                            if (pairFailView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView4 = null;
                            }
                            String string = getString(R$string.oobe_exit_pair);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            pairFailView4.o(string, "");
                            PairFailView pairFailView5 = this.pairView;
                            if (pairFailView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView5 = null;
                            }
                            pairFailView5.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.t6e
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PairGuideActivity.cb(this.i, view);
                                }
                            });
                            PairFailView pairFailView6 = this.pairView;
                            if (pairFailView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                            } else {
                                pairFailView = pairFailView6;
                            }
                            String string2 = getString(R$string.oobe_wearos4_not_applicaable);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            pairFailView.p(string2, "");
                        } else if (!zH) {
                            PairFailView pairFailView7 = this.pairView;
                            if (pairFailView7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView7 = null;
                            }
                            String string3 = getString(R$string.oobe_wearos4_gms_not_support_new);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            pairFailView7.p(string3, "");
                            PairFailView pairFailView8 = this.pairView;
                            if (pairFailView8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView8 = null;
                            }
                            String string4 = getString(R$string.oobe_go_to_googleplay);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String string5 = getString(R$string.oobe_exit_pair);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            pairFailView8.o(string4, string5);
                            PairFailView pairFailView9 = this.pairView;
                            if (pairFailView9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView9 = null;
                            }
                            pairFailView9.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u6e
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PairGuideActivity.db(this.i, view);
                                }
                            });
                            PairFailView pairFailView10 = this.pairView;
                            if (pairFailView10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                            } else {
                                pairFailView = pairFailView10;
                            }
                            pairFailView.setSecondOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v6e
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PairGuideActivity.Va(this.i, view);
                                }
                            });
                        }
                    } else if (z && ((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.w6e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(PairGuideActivity.Wa((DeviceModel) obj2));
                        }
                    })).booleanValue()) {
                        Set<String> setP = lo4.businessApi.p();
                        if (setP.contains(str)) {
                            PairFailView pairFailView11 = this.pairView;
                            if (pairFailView11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView11 = null;
                            }
                            pairFailView11.setVisibility(0);
                            PairFailView pairFailView12 = this.pairView;
                            if (pairFailView12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView12 = null;
                            }
                            pairFailView12.setTopImg(R$drawable.oobe_fail_error);
                            PairFailView pairFailView13 = this.pairView;
                            if (pairFailView13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView13 = null;
                            }
                            String string6 = getString(R$string.oobe_exit_pair);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            pairFailView13.o(string6, "");
                            PairFailView pairFailView14 = this.pairView;
                            if (pairFailView14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView14 = null;
                            }
                            pairFailView14.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x6e
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PairGuideActivity.Xa(this.i, view);
                                }
                            });
                            PairFailView pairFailView15 = this.pairView;
                            if (pairFailView15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                            } else {
                                pairFailView = pairFailView15;
                            }
                            String string7 = getString(R$string.oobe_transfer_unable_transfer);
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            String string8 = getString(R$string.oobe_transfer_anable_transfer_tips);
                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                            pairFailView.p(string7, string8);
                        } else {
                            PairFailView pairFailView16 = this.pairView;
                            if (pairFailView16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView16 = null;
                            }
                            pairFailView16.setVisibility(0);
                            PairFailView pairFailView17 = this.pairView;
                            if (pairFailView17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                                pairFailView17 = null;
                            }
                            pairFailView17.getDevicePageLayout().setCurrentPageType(DevicePageType.LOADING);
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                PairGuideActivity$checkIsSupport$11$1 pairGuideActivity$checkIsSupport$11$1 = new PairGuideActivity$checkIsSupport$11$1(str, null);
                                pairGuideActivity$checkIsSupport$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                                pairGuideActivity$checkIsSupport$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                pairGuideActivity$checkIsSupport$1.L$2 = SpillingKt.nullOutSpilledVariable(kk3VarE);
                                pairGuideActivity$checkIsSupport$1.L$3 = SpillingKt.nullOutSpilledVariable(setP);
                                pairGuideActivity$checkIsSupport$1.Z$0 = z;
                                pairGuideActivity$checkIsSupport$1.Z$1 = zK;
                                pairGuideActivity$checkIsSupport$1.Z$2 = zH;
                                pairGuideActivity$checkIsSupport$1.I$0 = r14;
                                pairGuideActivity$checkIsSupport$1.I$1 = 0;
                                pairGuideActivity$checkIsSupport$1.label = 1;
                                if (TimeoutKt.withTimeout(20000L, pairGuideActivity$checkIsSupport$11$1, pairGuideActivity$checkIsSupport$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r14;
                            } catch (Throwable th) {
                                th = th;
                                r2 = r14;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                z2 = r2;
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl != null) {
                                }
                                Result.m4888boximpl(objM4889constructorimpl);
                                z3 = z2;
                                return Boxing.boxBoolean(z3);
                            }
                        }
                    }
                    z3 = r14;
                }
                return Boxing.boxBoolean(z3);
            }
            PairFailView pairFailView18 = this.pairView;
            if (pairFailView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                pairFailView18 = null;
            }
            pairFailView18.setVisibility(0);
            PairFailView pairFailView19 = this.pairView;
            if (pairFailView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                pairFailView19 = null;
            }
            pairFailView19.setTopImg(R$drawable.oobe_fail_tip);
            PairFailView pairFailView20 = this.pairView;
            if (pairFailView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                pairFailView20 = null;
            }
            String string9 = getString(R$string.oobe_pair_update_des);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            pairFailView20.p(string9, "");
            PairFailView pairFailView21 = this.pairView;
            if (pairFailView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                pairFailView21 = null;
            }
            String string10 = getString(R$string.oobe_pair_update_now);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            String string11 = getString(R$string.oobe_pair_update_later);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            pairFailView21.o(string10, string11);
            PairFailView pairFailView22 = this.pairView;
            if (pairFailView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairView");
                pairFailView22 = null;
            }
            pairFailView22.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q6e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PairGuideActivity.Za(this.i, view);
                }
            });
            PairFailView pairFailView23 = this.pairView;
            if (pairFailView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairView");
            } else {
                pairFailView = pairFailView23;
            }
            pairFailView.setSecondOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r6e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PairGuideActivity.ab(this.i, view);
                }
            });
            z3 = false;
            return Boxing.boxBoolean(z3);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r2 = pairGuideActivity$checkIsSupport$1.I$0;
        try {
            ResultKt.throwOnFailure(obj);
            r2 = r2;
        } catch (Throwable th2) {
            th = th2;
            Result.Companion companion22 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            z2 = r2;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            Result.m4888boximpl(objM4889constructorimpl);
            z3 = z2;
            return Boxing.boxBoolean(z3);
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        z2 = r2;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "clearAllWearosDevicesSync timeout " + thM4892exceptionOrNullimpl.getMessage());
        }
        Result.m4888boximpl(objM4889constructorimpl);
        z3 = z2;
        return Boxing.boxBoolean(z3);
    }

    public final void fb() {
        u1.c().a("/app/MainActivity").withBoolean("from_oobe", true).withFlags(335544320).navigation(this, new a());
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p6e
            @Override // java.lang.Runnable
            public final void run() {
                PairGuideActivity.gb(this.i);
            }
        }, 500L);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() {
        al0.d(this, getPackageName());
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        za(false);
        PairFailView pairFailView = new PairFailView(this, null, 0, 6, null);
        this.pairView = pairFailView;
        setContentView(pairFailView);
        PairFailView pairFailView2 = this.pairView;
        kx1 kx1Var = null;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView2 = null;
        }
        pairFailView2.setVisibility(8);
        PairFailView pairFailView3 = this.pairView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView3 = null;
        }
        COUIToolbar toolbar = pairFailView3.getToolbar();
        this.mToolbar = toolbar;
        toolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        kx1 kx1VarO = kx1.o(this, false);
        Intrinsics.checkNotNullExpressionValue(kx1VarO, "getTool(...)");
        this.mBluetoothPermissionTool = kx1VarO;
        if (kx1VarO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBluetoothPermissionTool");
            kx1VarO = null;
        }
        kx1VarO.A(new kx1.b() { // from class: com.heytap.health.devicepair.ui.wearospair.PairGuideActivity.onCreate.1
            @Override // com.oplus.aiunit.vision.kx1.b
            @SuppressLint({"MissingPermission"})
            public void a() {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(PairGuideActivity.this), null, null, new PairGuideActivity$onCreate$1$granted$1(PairGuideActivity.this, null), 3, null);
            }

            @Override // com.oplus.aiunit.vision.kx1.b
            public void b() {
                PairGuideActivity.this.finish();
            }
        });
        kx1 kx1Var2 = this.mBluetoothPermissionTool;
        if (kx1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBluetoothPermissionTool");
        } else {
            kx1Var = kx1Var2;
        }
        kx1Var.F();
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        OobeStatusBean value = lo4.devicePrimary.nodeApi.c().getValue();
        if (value != null) {
            gp4.d(this.TAG, "onDestroy " + value);
            if (TextUtils.equals(value.getMac(), this.k) && !value.isOobeFinish()) {
                if (!SetupNavigator.INSTANCE.a(this).getCurrIsTransfer() || g5d.b(this, this.k) >= 18) {
                    xkd.u(this, false, true, 0L, null, 24, null);
                } else {
                    gp4.d(this.TAG, "deletePairedDeviceInPhone");
                    UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(this.k);
                    if (boundDeviceInfoByMac != null) {
                        lo4.businessApi.t(boundDeviceInfoByMac);
                    }
                    xkd.u(this, false, false, 0L, null, 30, null);
                }
            }
        }
        stopService(new Intent(this, (Class<?>) SetupService.class));
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        kx1 kx1Var = this.mBluetoothPermissionTool;
        if (kx1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBluetoothPermissionTool");
            kx1Var = null;
        }
        kx1Var.F();
    }
}
