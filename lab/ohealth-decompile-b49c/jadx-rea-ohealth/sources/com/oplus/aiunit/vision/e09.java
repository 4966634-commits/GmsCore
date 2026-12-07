package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.homev4.cards.health_setting.HealthSettingCardVM;
import com.heytap.health.homev4.cards.health_setting.SettingCardItemAdapter;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.oplus.aiunit.vision.zde;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dR\"\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'\"\u0004\b(\u0010\u001dR\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\"\u00104\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00106¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/e09;", "", "Lcom/oplus/aiunit/vision/gv9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/vz8;", "bean", "Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;", "adapter", "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "model", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "simpleItemAnimator", "", "g", "(Lcom/oplus/aiunit/vision/vz8;Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;Lcom/heytap/health/base/base/BaseActivity;Landroidx/recyclerview/widget/SimpleItemAnimator;)V", "e", "R", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/recyclerview/widget/SimpleItemAnimator;)V", "w", "r", "(Lcom/heytap/health/base/base/BaseActivity;)V", "o", "Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;", "u", "(Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;)V", "itemAdapter", "j", "Lcom/heytap/health/base/base/BaseActivity;", "()Lcom/heytap/health/base/base/BaseActivity;", CmcdData.STREAMING_FORMAT_SS, "k", "Lcom/oplus/aiunit/vision/vz8;", "()Lcom/oplus/aiunit/vision/vz8;", "t", "(Lcom/oplus/aiunit/vision/vz8;)V", "healthSettingBean", "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "n", "()Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "v", "(Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;)V", "viewModel", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "healthSettingType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthSettingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthSettingUtil.kt\ncom/heytap/health/homev4/cards/health_setting/utils/HealthSettingUtil\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,319:1\n37#2:320\n36#2,3:321\n37#2:324\n36#2,3:325\n*S KotlinDebug\n*F\n+ 1 HealthSettingUtil.kt\ncom/heytap/health/homev4/cards/health_setting/utils/HealthSettingUtil\n*L\n253#1:320\n253#1:321,3\n304#1:324\n304#1:325,3\n*E\n"})
/* loaded from: classes10.dex */
public final class e09 implements gv9 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int o = 8;

    @Nullable
    public static e09 p;

    /* renamed from: i, reason: from kotlin metadata */
    public SettingCardItemAdapter itemAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    public BaseActivity activity;

    /* renamed from: k, reason: from kotlin metadata */
    public vz8 healthSettingBean;

    /* renamed from: l, reason: from kotlin metadata */
    public HealthSettingCardVM viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public HealthSettingType healthSettingType;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/e09$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/e09;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/e09;", "", "TAG", "Ljava/lang/String;", "sInstance", "Lcom/oplus/aiunit/vision/e09;", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.e09$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e09 a() {
            if (e09.p == null) {
                e09.p = new e09();
            }
            e09 e09Var = e09.p;
            Intrinsics.checkNotNull(e09Var);
            return e09Var;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HealthSettingType.values().length];
            try {
                iArr[HealthSettingType.TYPE_ARCHIVES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HealthSettingType.TYPE_AUXILIARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HealthSettingType.TYPE_CALENDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HealthSettingType.TYPE_CLOUD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HealthSettingType.TYPE_NOTIFICATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HealthSettingType.TYPE_NOTIFY_USE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HealthSettingType.TYPE_PHONE_CALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HealthSettingType.TYPE_SPORT_PERMISSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[HealthSettingType.TYPE_WECHAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[HealthSettingType.TYPE_SLEEP_CALIBRATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[HealthSettingType.TYPE_DEVICE_INTERRUPT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[HealthSettingType.TYPE_ALIPAY_SPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/e09$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public final /* synthetic */ BaseActivity b;
        public final /* synthetic */ SimpleItemAnimator c;

        public c(BaseActivity baseActivity, SimpleItemAnimator simpleItemAnimator) {
            this.b = baseActivity;
            this.c = simpleItemAnimator;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            f2b.o("SportPerSettingBean", "hasPermissions");
            if (e09.this.l().u().size() == 1) {
                e09.this.n().g(this.b);
            } else {
                e09.this.l().B(e09.this.k().d());
            }
            this.c.setSupportsChangeAnimations(false);
            iin.e(w0h.j(com.heytap.health.home.impl.R$string.home_setting_open_success));
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            f2b.o("SportPerSettingBean", "onClickNegBtn");
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/e09$d", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements zde.f {
        public final /* synthetic */ BaseActivity b;

        public d(BaseActivity baseActivity) {
            this.b = baseActivity;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            if (e09.this.l().u().size() == 1) {
                e09.this.n().g(this.b);
            } else {
                e09.this.l().B(e09.this.k().d());
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/e09$e", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements zde.f {
        public final /* synthetic */ BaseActivity b;

        public e(BaseActivity baseActivity) {
            this.b = baseActivity;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            if (e09.this.l().u().size() == 1) {
                e09.this.n().g(this.b);
            } else {
                e09.this.l().B(e09.this.k().d());
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public f(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/e09$g", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c("HealthSettingUtil", "syncDBData errorCode=" + result.getErrorCode());
            Intent intent = new Intent("sport_one_time_record_update");
            intent.setPackage(jf8.a().getPackageName());
            jf8.a().sendBroadcast(intent);
        }
    }

    public static final boolean p(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    public static final Unit q(UserDeviceInfo userDeviceInfo, e09 e09Var, BaseActivity baseActivity, CompanionDeviceManagerApi.AssociationStatus associationStatus) {
        Intrinsics.checkNotNullParameter(associationStatus, "associationStatus");
        f2b.o("HealthSettingUtil", d7b.a(userDeviceInfo.getMac()) + " companionDeviceManagerApi associate result " + associationStatus.name());
        if (associationStatus == CompanionDeviceManagerApi.AssociationStatus.SUCCEEDED) {
            if (e09Var.l().u().size() == 1) {
                e09Var.n().g(baseActivity);
            } else {
                e09Var.l().B(e09Var.k().d());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.gv9
    public void R() {
        f2b.o("HealthSettingUtil", "HealthCloudSettingBean doNext");
        iin.e(w0h.j(com.heytap.health.home.impl.R$string.home_setting_open_success));
        w();
        if (l().u().size() == 1) {
            n().g(j());
        } else {
            l().B(k().d());
        }
    }

    public final void e() {
        if (HealthSettingType.TYPE_NOTIFY_USE != this.healthSettingType || NotificationListenerUtil.INSTANCE.g(j())) {
            return;
        }
        this.healthSettingType = null;
    }

    public final void f() {
        if (iln.c()) {
            return;
        }
        if (wrc.e()) {
            u1.c().a("/settings/PrivacyDataSettingActivity").navigation();
        } else {
            iin.e(w0h.j(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
        }
    }

    public final void g(@NotNull vz8 bean, @NotNull SettingCardItemAdapter adapter, @NotNull HealthSettingCardVM model, @NotNull BaseActivity activity, @NotNull SimpleItemAnimator simpleItemAnimator) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(simpleItemAnimator, "simpleItemAnimator");
        u(adapter);
        t(bean);
        s(activity);
        v(model);
        this.healthSettingType = bean.d();
        switch (b.$EnumSwitchMapping$0[bean.d().ordinal()]) {
            case 1:
                pm0.INSTANCE.b();
                u1.c().a("/settings/me/HeightWeightActivity").navigation();
                return;
            case 2:
                r(activity);
                return;
            case 3:
            case 9:
            case 12:
                return;
            case 4:
                f();
                return;
            case 5:
                h();
                return;
            case 6:
                u1.c().a("/ntf/NotificationGuideActivity").navigation();
                return;
            case 7:
                o(activity);
                return;
            case 8:
                i(activity, simpleItemAnimator);
                return;
            case 10:
                b4e.e(activity);
                return;
            case 11:
                u1.c().a("/settings/SportPermissionActivity").navigation();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void h() {
        twc.d(j());
    }

    public final void i(BaseActivity activity, SimpleItemAnimator simpleItemAnimator) {
        new zde.d(activity, 5).o(new String[]{"android.permission.ACTIVITY_RECOGNITION"}).n(new c(activity, simpleItemAnimator)).t();
    }

    @NotNull
    public final BaseActivity j() {
        BaseActivity baseActivity = this.activity;
        if (baseActivity != null) {
            return baseActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    @NotNull
    public final vz8 k() {
        vz8 vz8Var = this.healthSettingBean;
        if (vz8Var != null) {
            return vz8Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("healthSettingBean");
        return null;
    }

    @NotNull
    public final SettingCardItemAdapter l() {
        SettingCardItemAdapter settingCardItemAdapter = this.itemAdapter;
        if (settingCardItemAdapter != null) {
            return settingCardItemAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemAdapter");
        return null;
    }

    @NotNull
    public final String m() {
        String strU = hnh.m("privacy_sync_data_state").u("privacy_data_sync_state", "-1");
        f2b.o("HealthSettingUtil", "Local syncState = " + strU);
        Intrinsics.checkNotNull(strU);
        return strU;
    }

    @NotNull
    public final HealthSettingCardVM n() {
        HealthSettingCardVM healthSettingCardVM = this.viewModel;
        if (healthSettingCardVM != null) {
            return healthSettingCardVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void o(final BaseActivity activity) {
        Watch watchQ;
        final UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            f2b.g("HealthSettingUtil", "requestPermission userDeviceInfo is null");
        } else if (!((Boolean) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.c09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e09.p((uv5) obj));
            }
        })).booleanValue() || (watchQ = WearOsHelper.a.q(userDeviceInfoH.getMac())) == null) {
            new zde.d(activity, 9).o((String[]) gjd.c(userDeviceInfoH.getModel()).R3().toArray(new String[0])).n(new d(activity)).t();
        } else {
            CompanionSdk.INSTANCE.getApiProvider().getCompanionDeviceManagerApi().associate(watchQ).toLiveData().observe(activity, new f(new Function1() { // from class: com.oplus.aiunit.vision.d09
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e09.q(userDeviceInfoH, this, activity, (CompanionDeviceManagerApi.AssociationStatus) obj);
                }
            }));
        }
    }

    public final void r(BaseActivity activity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        new zde.d(activity, 13).o((String[]) arrayList.toArray(new String[0])).n(new e(activity)).t();
    }

    public final void s(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "<set-?>");
        this.activity = baseActivity;
    }

    public final void t(@NotNull vz8 vz8Var) {
        Intrinsics.checkNotNullParameter(vz8Var, "<set-?>");
        this.healthSettingBean = vz8Var;
    }

    public final void u(@NotNull SettingCardItemAdapter settingCardItemAdapter) {
        Intrinsics.checkNotNullParameter(settingCardItemAdapter, "<set-?>");
        this.itemAdapter = settingCardItemAdapter;
    }

    public final void v(@NotNull HealthSettingCardVM healthSettingCardVM) {
        Intrinsics.checkNotNullParameter(healthSettingCardVM, "<set-?>");
        this.viewModel = healthSettingCardVM;
    }

    public final void w() {
        f2b.o("HealthSettingUtil", "syncDBData enter");
        DataSyncOption dataSyncOption = new DataSyncOption(0, 0, 0, 0, null, null, 0L, 127, null);
        dataSyncOption.setSyncAction(0);
        dataSyncOption.setSyncDataType(1000);
        SportHealthDataAPI.getInstance().synCloud(dataSyncOption).D0(mqh.d()).subscribe(new g());
    }
}
