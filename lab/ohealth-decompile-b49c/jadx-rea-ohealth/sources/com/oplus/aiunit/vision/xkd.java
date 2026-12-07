package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicepair.ui.devicepair.DevicePairActivity;
import com.heytap.health.utils.QuickDiscoveryHelper;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.clause.ClauseActivity;
import com.heytap.health.watchpair.clause.ExperienceActivity;
import com.heytap.health.watchpair.setting.ui.OobePasswordActivity;
import com.heytap.health.watchpair.setting.ui.OobePermissionActivity;
import com.heytap.health.watchpair.setting.ui.SetNotificationPermissionActivity;
import com.heytap.health.watchpair.setup.OobeStepTracker;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity;
import com.heytap.health.wearos.SetupNavigator;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J3\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\bJA\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#JQ\u0010$\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b)\u0010\bJ\u0017\u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b0\u0010\bJ\u0017\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b1\u0010\bJ\u0017\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b2\u0010\bJ\u0017\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b3\u0010\bJ+\u00105\u001a\u0002042\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00060\u0016H\u0003¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/xkd;", "", "<init>", "()V", "Lcom/heytap/health/base/BaseOobeActivity;", "activity", "", "z", "(Lcom/heytap/health/base/BaseOobeActivity;)V", "G", ExifInterface.LONGITUDE_EAST, "", "skipPair", "", ServiceNodeBundleKeys.DEVICE_NAME, "isTransfer", "S", "(Lcom/heytap/health/base/BaseOobeActivity;ZLjava/lang/String;Z)V", "Landroid/content/Context;", "context", "deviceMac", "deviceModel", "Lkotlin/Function1;", "block", ExifInterface.LONGITUDE_WEST, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "I", "B", "jumpMain", "disCon", "", "jumpMainDelayTime", "Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;", "callback", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/base/BaseOobeActivity;ZZJLcom/alibaba/android/arouter/facade/callback/NavigationCallback;)V", "q", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZZJLcom/alibaba/android/arouter/facade/callback/NavigationCallback;)V", "Lcom/heytap/health/devicepair/ui/devicepair/DevicePairActivity;", "M", "(Lcom/heytap/health/devicepair/ui/devicepair/DevicePairActivity;)V", "x", "Lcom/heytap/health/watchpair/setting/ui/OobePermissionActivity;", "Q", "(Lcom/heytap/health/watchpair/setting/ui/OobePermissionActivity;)V", "Lcom/heytap/health/watchpair/setting/ui/SetNotificationPermissionActivity;", "J", "(Lcom/heytap/health/watchpair/setting/ui/SetNotificationPermissionActivity;)V", "C", UserInfo.SEX_OTHER, "a0", "Z", "Landroid/content/Intent;", "w", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/content/Intent;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOobeSetupHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeSetupHelper.kt\ncom/heytap/health/watchpair/setup/OobeSetupHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,340:1\n1#2:341\n*E\n"})
/* loaded from: classes2.dex */
public final class xkd {

    @NotNull
    public static final xkd a = new xkd();

    public static final Unit A(DeviceModel deviceModel, BaseOobeActivity baseOobeActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(baseOobeActivity, deviceModel.n6() ? HandSettingActivity.class : OobePermissionActivity.class);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void B(@NotNull BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (DeviceUtilsKt.i(gjd.c(activity.l)).S5()) {
            SetupStep setupStepH = SetupNavigator.INSTANCE.a(activity).h();
            if (setupStepH == null) {
                activity.Ca();
                gp4.b("OobeSetupHelper", "finishCustomSetup step is null");
                return;
            }
            gp4.d("OobeSetupHelper", "finishCustomSetup step " + setupStepH);
            if (setupStepH instanceof yd1) {
                ((yd1) setupStepH).finish();
                activity.finish();
            }
        }
    }

    @JvmStatic
    public static final void C(@NotNull final BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final OobeAbility.b bVarC = gjd.c(activity.l);
        if (DeviceUtilsKt.i(bVarC).S5()) {
            B(activity);
        } else {
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.lkd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.D(activity, bVarC, (Intent) obj);
                }
            }));
        }
    }

    public static final Unit D(BaseOobeActivity baseOobeActivity, OobeAbility.b bVar, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(baseOobeActivity, bVar.t4() ? OobePasswordActivity.class : bVar.A4());
        return Unit.INSTANCE;
    }

    public static final void F() {
        hjd.c().b();
    }

    @JvmStatic
    public static final void G(@NotNull final BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (NotificationListenerUtil.INSTANCE.g(activity)) {
            a.E();
        } else {
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.nkd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.H(activity, (Intent) obj);
                }
            }));
        }
        activity.finish();
    }

    public static final Unit H(BaseOobeActivity baseOobeActivity, Intent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setClass(baseOobeActivity, SetNotificationPermissionActivity.class);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void I(@NotNull BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (DeviceUtilsKt.i(gjd.c(activity.l)).S5()) {
            SetupStep setupStepH = SetupNavigator.INSTANCE.a(activity).h();
            if (setupStepH == null) {
                gp4.b("OobeSetupHelper", "navigateBack step is null");
                return;
            }
            gp4.d("OobeSetupHelper", "navigateBack step " + setupStepH + " " + activity.getClass() + " ");
            if (setupStepH instanceof yd1) {
                yd1 yd1Var = (yd1) setupStepH;
                if (Intrinsics.areEqual(activity.getClass(), yd1Var.a())) {
                    yd1Var.h();
                }
            }
        }
    }

    @JvmStatic
    public static final void J(@NotNull final SetNotificationPermissionActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (((Boolean) ur5.d(activity.k).a(new Function1() { // from class: com.oplus.aiunit.vision.okd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(xkd.K((uv5) obj));
            }
        })).booleanValue()) {
            a.E();
        } else {
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.pkd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.L(activity, (Intent) obj);
                }
            }));
        }
    }

    public static final boolean K(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M();
    }

    public static final Unit L(SetNotificationPermissionActivity setNotificationPermissionActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        OobeAbility.a aVarB = gjd.b(setNotificationPermissionActivity.k);
        intent.setClass(setNotificationPermissionActivity, DeviceUtilsKt.h(aVarB).g9() ? aVarB.A4() : HandSettingActivity.class);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void M(@NotNull final DevicePairActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (DeviceUtilsKt.i(gjd.c(activity.l)).S5()) {
            B(activity);
        } else {
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.mkd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.N(activity, (Intent) obj);
                }
            }));
        }
        activity.finish();
    }

    public static final Unit N(DevicePairActivity devicePairActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(devicePairActivity, ClauseActivity.class);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void O(@NotNull final BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final OobeAbility.b bVarC = gjd.c(activity.l);
        activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.jkd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xkd.P(activity, bVarC, (Intent) obj);
            }
        }));
    }

    public static final Unit P(BaseOobeActivity baseOobeActivity, OobeAbility.b bVar, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(baseOobeActivity, bVar.A4());
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void Q(@NotNull final OobePermissionActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.wkd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xkd.R(activity, (Intent) obj);
            }
        }));
    }

    public static final Unit R(OobePermissionActivity oobePermissionActivity, Intent intent) {
        Class clsA4;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (NotificationListenerUtil.INSTANCE.g(oobePermissionActivity)) {
            OobeAbility.a aVarB = gjd.b(oobePermissionActivity.k);
            clsA4 = DeviceUtilsKt.h(aVarB).g9() ? aVarB.A4() : HandSettingActivity.class;
        } else {
            clsA4 = SetNotificationPermissionActivity.class;
        }
        intent.setClass(oobePermissionActivity, clsA4);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void S(@NotNull final BaseOobeActivity activity, boolean skipPair, @NotNull String deviceName, boolean isTransfer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        OobeStepTracker.b(activity.l);
        if (!((Boolean) ur5.e(activity.l).a(new Function1() { // from class: com.oplus.aiunit.vision.skd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(xkd.T((DeviceModel) obj));
            }
        })).booleanValue()) {
            activity.finish();
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.ukd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.V(activity, (Intent) obj);
                }
            }));
            return;
        }
        dk3.INSTANCE.a(activity).o();
        String mDeviceMac = activity.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        String mDeviceModel = activity.l;
        Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
        W(activity, mDeviceMac, mDeviceModel, skipPair, deviceName, isTransfer, new Function1() { // from class: com.oplus.aiunit.vision.tkd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xkd.U(activity, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final boolean T(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    public static final Unit U(BaseOobeActivity baseOobeActivity, boolean z) {
        u(baseOobeActivity, z, false, 0L, null, 24, null);
        return Unit.INSTANCE;
    }

    public static final Unit V(BaseOobeActivity baseOobeActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(baseOobeActivity, DevicePairActivity.class);
        Bundle extras = baseOobeActivity.getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void W(@NotNull final Context context, @NotNull final String deviceMac, @NotNull final String deviceModel, final boolean skipPair, @NotNull final String deviceName, final boolean isTransfer, @NotNull final Function1<? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(block, "block");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.ikd
            @Override // java.lang.Runnable
            public final void run() {
                xkd.X(context, deviceMac, deviceModel, skipPair, deviceName, isTransfer, block);
            }
        });
    }

    public static final void X(Context context, String str, String str2, boolean z, String str3, boolean z2, final Function1 function1) {
        SetupNavigator.INSTANCE.a(context).t(str, str2, z, str3, z2, new Function2() { // from class: com.oplus.aiunit.vision.kkd
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return xkd.Y(function1, ((Boolean) obj).booleanValue(), (Watch) obj2);
            }
        });
    }

    public static final Unit Y(Function1 function1, boolean z, Watch watch) {
        if (!z || watch == null) {
            function1.invoke(Boolean.FALSE);
        } else {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void Z(@NotNull BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (DeviceUtilsKt.i(gjd.c(activity.l)).S5()) {
            B(activity);
        }
    }

    @JvmStatic
    public static final void a0(@NotNull BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (DeviceUtilsKt.i(gjd.c(activity.l)).S5()) {
            B(activity);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void q(@NotNull final Context context, @NotNull String deviceModel, @NotNull String deviceMac, boolean jumpMain, boolean disCon, long jumpMainDelayTime, @Nullable final NavigationCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        gp4.d("OobeSetupHelper", "abortSetup jumpMain:" + jumpMain + " model:" + deviceModel);
        if (DeviceUtilsKt.i(gjd.c(deviceModel)).S5()) {
            SetupNavigator.INSTANCE.a(context).d();
            if (disCon) {
                lo4.managerApi.disconnectDeviceByMac(new DMPairParams(deviceMac, deviceModel, "abortSetup", 0, null, null, null, 120, null));
            }
        }
        if (jumpMain) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.rkd
                @Override // java.lang.Runnable
                public final void run() {
                    xkd.v(context, callback);
                }
            }, jumpMainDelayTime);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void r(@NotNull BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        u(activity, false, false, 0L, null, 30, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void s(@NotNull BaseOobeActivity activity, boolean jumpMain, boolean disCon, long jumpMainDelayTime, @Nullable NavigationCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String mDeviceModel = activity.l;
        Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
        String mDeviceMac = activity.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        q(activity, mDeviceModel, mDeviceMac, jumpMain, disCon, jumpMainDelayTime, callback);
    }

    public static /* synthetic */ void t(Context context, String str, String str2, boolean z, boolean z2, long j, NavigationCallback navigationCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        if ((i & 32) != 0) {
            j = 0;
        }
        if ((i & 64) != 0) {
            navigationCallback = null;
        }
        q(context, str, str2, z, z2, j, navigationCallback);
    }

    public static /* synthetic */ void u(BaseOobeActivity baseOobeActivity, boolean z, boolean z2, long j, NavigationCallback navigationCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        if ((i & 16) != 0) {
            navigationCallback = null;
        }
        s(baseOobeActivity, z, z2, j, navigationCallback);
    }

    public static final void v(Context context, NavigationCallback navigationCallback) {
        u1.c().a("/app/MainActivity").withBoolean("from_oobe", true).withFlags(335544320).navigation(context, navigationCallback);
    }

    @JvmStatic
    public static final Intent w(Context context, Function1<? super Intent, Unit> block) {
        Intent intent = new Intent();
        block.invoke(intent);
        intent.addFlags(335544320);
        return intent;
    }

    @JvmStatic
    public static final void x(@NotNull final BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final OobeAbility.a aVarB = gjd.b(activity.k);
        final DeviceModel deviceModelI = DeviceUtilsKt.i(aVarB);
        if (deviceModelI.S5()) {
            B(activity);
        } else {
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.hkd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.y(aVarB, deviceModelI, activity, (Intent) obj);
                }
            }));
        }
    }

    public static final Unit y(OobeAbility.a aVar, DeviceModel deviceModel, BaseOobeActivity baseOobeActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(baseOobeActivity, aVar.I5() ? ExperienceActivity.class : deviceModel.n6() ? HandSettingActivity.class : OobePermissionActivity.class);
        return Unit.INSTANCE;
    }

    public final void E() {
        QuickDiscoveryHelper.h();
        u1.c().a("/app/MainActivity").withBoolean("from_oobe", true).navigation();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qkd
            @Override // java.lang.Runnable
            public final void run() {
                xkd.F();
            }
        }, 1000L);
    }

    public final void z(@NotNull final BaseOobeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final DeviceModel deviceModelI = DeviceUtilsKt.i(gjd.c(activity.l));
        if (deviceModelI.S5()) {
            B(activity);
        } else {
            activity.startActivity(w(activity, new Function1() { // from class: com.oplus.aiunit.vision.vkd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xkd.A(deviceModelI, activity, (Intent) obj);
                }
            }));
        }
    }
}
