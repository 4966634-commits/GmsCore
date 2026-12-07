package com.heytap.health.watchpair.setting.wearos.conenct;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.ArraySet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.conenct.WearosConnectActivity;
import com.heytap.health.watchpair.view.MaterialLoadingProgress;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.njo;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.ub2;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0006J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\u0006J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u0003H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0014¢\u0006\u0004\b/\u0010\u0006J\u001f\u00104\u001a\u00020\r2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020\r2\f\u00107\u001a\b\u0012\u0004\u0012\u00020206H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082D¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u00104R\"\u0010h\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010\u001d\"\u0004\bf\u0010gR\u0016\u0010k\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010ER\u001b\u0010q\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/conenct/WearosConnectViewModel;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "Lcom/oplus/aiunit/vision/up4$b;", "<init>", "()V", "", "fc", "()I", "progress", "", "tip", "", "yc", "(ILjava/lang/CharSequence;)V", "ac", "()Ljava/lang/CharSequence;", "uc", "zc", "jc", "bc", "", "cc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewProgress", "Cc", "(I)V", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Ta", "(Landroid/os/Bundle;)V", "Ac", "vc", "Bc", "Lcom/oplus/aiunit/vision/nsa;", "kc", "()Lcom/oplus/aiunit/vision/nsa;", "Wa", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "status", "rc", "(Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;)V", "onDestroy", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/util/ArraySet;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "", "C", "Ljava/lang/String;", "TAG", "D", "GMS_PACKAGE_NAME", "Landroid/os/Handler;", ExifInterface.LONGITUDE_EAST, "Landroid/os/Handler;", "handler", "Lcom/heytap/health/watchpair/view/MaterialLoadingProgress;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/watchpair/view/MaterialLoadingProgress;", "hc", "()Lcom/heytap/health/watchpair/view/MaterialLoadingProgress;", "wc", "(Lcom/heytap/health/watchpair/view/MaterialLoadingProgress;)V", "progressView", "Landroid/widget/TextView;", "G", "Landroid/widget/TextView;", "ic", "()Landroid/widget/TextView;", "xc", "(Landroid/widget/TextView;)V", "tvProgress", "Landroid/view/View;", "H", "Landroid/view/View;", "loadingRoot", "Landroid/animation/ValueAnimator;", "I", "Landroid/animation/ValueAnimator;", "mValueAnimator", "Lcom/heytap/health/watchpair/view/PairFailView;", "L", "Lcom/heytap/health/watchpair/view/PairFailView;", "failView", "", "M", "CON_TIMEOUT", "Q", "Z", "qc", "setTimeout", "(Z)V", "isTimeout", "", "R", "currSetupProgress", "Ljava/lang/Runnable;", ExifInterface.LONGITUDE_WEST, "Lkotlin/Lazy;", "gc", "()Ljava/lang/Runnable;", "errorRunnable", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearosConnectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearosConnectActivity.kt\ncom/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,418:1\n1#2:419\n351#3,11:420\n*S KotlinDebug\n*F\n+ 1 WearosConnectActivity.kt\ncom/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity\n*L\n367#1:420,11\n*E\n"})
/* loaded from: classes2.dex */
public final class WearosConnectActivity extends BaseWearosOobeActivity<WearosConnectViewModel, WatchConnectionSetupStep.Status> implements up4.b {

    /* renamed from: F, reason: from kotlin metadata */
    public MaterialLoadingProgress progressView;

    /* renamed from: G, reason: from kotlin metadata */
    public TextView tvProgress;

    /* renamed from: H, reason: from kotlin metadata */
    public View loadingRoot;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator mValueAnimator;

    /* renamed from: L, reason: from kotlin metadata */
    public PairFailView failView;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean isTimeout;

    /* renamed from: R, reason: from kotlin metadata */
    public float currSetupProgress;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosConnectActivity";

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final String GMS_PACKAGE_NAME = "com.google.android.gms";

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* renamed from: M, reason: from kotlin metadata */
    public final long CON_TIMEOUT = 180000;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final Lazy errorRunnable = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q7p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WearosConnectActivity.dc(this.i);
        }
    });

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity$a", "Lcom/oplus/aiunit/vision/ub2;", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ub2 {
        public a() {
            super(WearosConnectActivity.this);
        }

        @Override // com.oplus.aiunit.vision.ub2, android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            WearosConnectActivity.this.uc();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kjc {
        public final /* synthetic */ CancellableContinuation<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.b = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.kjc
        public final void a(kjc.a aVar) {
            gp4.d(WearosConnectActivity.this.TAG, "checkOobeIsTimeout result code:" + aVar.a());
            CancellableContinuation<Boolean> cancellableContinuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(aVar.a() == 3)));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            gp4.d(WearosConnectActivity.this.TAG, "onAnimationEnd");
            WearosConnectActivity.this.zb().K();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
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

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity$e", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements kp4 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            gp4.d(WearosConnectActivity.this.TAG, "sendDeviceJumpResetMessage onSuccess");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            gp4.b(WearosConnectActivity.this.TAG, "sendDeviceJumpResetMessage onError " + throwable.getMessage());
        }
    }

    public static final Runnable dc(final WearosConnectActivity wearosConnectActivity) {
        return new Runnable() { // from class: com.oplus.aiunit.vision.w7p
            @Override // java.lang.Runnable
            public final void run() {
                WearosConnectActivity.ec(this.i);
            }
        };
    }

    public static final void ec(WearosConnectActivity wearosConnectActivity) {
        wearosConnectActivity.isTimeout = true;
        gp4.d(wearosConnectActivity.TAG, "timeout");
        LiveData<WatchConnectionSetupStep.Status> liveDataA = wearosConnectActivity.zb().A();
        int iFc = wearosConnectActivity.fc();
        if (liveDataA != null) {
            liveDataA.removeObserver(wearosConnectActivity);
        }
        wearosConnectActivity.vc();
        OobeHelper.a.g();
        if (iFc <= 25) {
            wearosConnectActivity.yc(iFc, wearosConnectActivity.ac());
            return;
        }
        String string = wearosConnectActivity.getString(R$string.oobe_wearos_connect_fail_title_new);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        wearosConnectActivity.yc(iFc, string);
    }

    public static final Unit lc(WearosConnectActivity wearosConnectActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosConnectActivity.db(it);
        return Unit.INSTANCE;
    }

    public static final void mc(WearosConnectActivity wearosConnectActivity) {
        wearosConnectActivity.Cc(0);
    }

    public static final Unit nc(WearosConnectActivity wearosConnectActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosConnectActivity.Pa(it);
        return Unit.INSTANCE;
    }

    public static final void oc(final WearosConnectActivity wearosConnectActivity, View view) {
        gp4.d(wearosConnectActivity.TAG, "failView click btn");
        wearosConnectActivity.Ma().getDevicePageLayout().setCurrentPageType(DevicePageType.LOADING);
        WearOsHelper.a.s().l().observe(wearosConnectActivity, new d(new Function1() { // from class: com.oplus.aiunit.vision.x7p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosConnectActivity.pc(this.i, (z2h) obj);
            }
        }));
    }

    public static final Unit pc(WearosConnectActivity wearosConnectActivity, z2h z2hVar) {
        xkd.u(wearosConnectActivity, false, false, 0L, null, 26, null);
        return Unit.INSTANCE;
    }

    public static final void sc(WearosConnectActivity wearosConnectActivity, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wearosConnectActivity.Cc((int) ((Float) animatedValue).floatValue());
    }

    public static final void tc(WearosConnectActivity wearosConnectActivity) {
        PairFailView pairFailView = wearosConnectActivity.failView;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView = null;
        }
        if (pairFailView.getVisibility() == 0) {
            wearosConnectActivity.zc();
        }
        wearosConnectActivity.Ac();
    }

    private final void zc() {
        gp4.d(this.TAG, "showNormal");
        jc();
        View view = this.loadingRoot;
        PairFailView pairFailView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingRoot");
            view = null;
        }
        view.setVisibility(0);
        hc().setVisibility(0);
        ic().setVisibility(0);
        Cc(0);
        PairFailView pairFailView2 = this.failView;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView2;
        }
        pairFailView.setVisibility(8);
        LiveData<WatchConnectionSetupStep.Status> liveDataA = zb().A();
        if (liveDataA != null) {
            liveDataA.observe(this, this);
        }
    }

    public final void Ac() {
        Bc();
        this.handler.postDelayed(gc(), this.CON_TIMEOUT);
    }

    public final void Bc() {
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void Cc(int viewProgress) {
        if (this.isTimeout) {
            return;
        }
        ic().setText(viewProgress + "%");
        hc().d(viewProgress);
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NotNull Node node, @NotNull mvc nodeStatus) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        super.J(node, nodeStatus);
        if (Intrinsics.areEqual(nodeStatus, mvc.g.e)) {
            PairFailView pairFailView = this.failView;
            if (pairFailView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("failView");
                pairFailView = null;
            }
            pairFailView.post(new Runnable() { // from class: com.oplus.aiunit.vision.y7p
                @Override // java.lang.Runnable
                public final void run() {
                    WearosConnectActivity.tc(this.i);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(nodeStatus, mvc.h.e)) {
            LiveData<WatchConnectionSetupStep.Status> liveDataA = zb().A();
            if (liveDataA != null) {
                liveDataA.removeObserver(this);
            }
            Bc();
        }
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        jc();
        View viewFindViewById = findViewById(R$id.wearos_connect_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.loadingRoot = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        wc((MaterialLoadingProgress) viewFindViewById2);
        View viewFindViewById3 = findViewById(R$id.progress_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        xc((TextView) viewFindViewById3);
        ((TextView) findViewById(R$id.wearos_connect_title)).setText(R$string.oobe_wearos_connect_title);
        ((TextView) findViewById(R$id.wearos_connect_title_tip)).setText(R$string.oobe_wearos_connect_title_tip);
        hc().post(new Runnable() { // from class: com.oplus.aiunit.vision.t7p
            @Override // java.lang.Runnable
            public final void run() {
                WearosConnectActivity.mc(this.i);
            }
        });
        this.failView = new PairFailView(this, null, 0, 6, null);
        OobeLayoutView oobeLayoutViewMa = Ma();
        PairFailView pairFailView = this.failView;
        PairFailView pairFailView2 = null;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView = null;
        }
        oobeLayoutViewMa.d(new njo(pairFailView, new Function1() { // from class: com.oplus.aiunit.vision.u7p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosConnectActivity.nc(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        }));
        PairFailView pairFailView3 = this.failView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView3 = null;
        }
        pairFailView3.getTvTitleTip().setGravity(GravityCompat.START);
        PairFailView pairFailView4 = this.failView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView4 = null;
        }
        pairFailView4.setVisibility(8);
        PairFailView pairFailView5 = this.failView;
        if (pairFailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView5 = null;
        }
        pairFailView5.setTopImg(R$drawable.oobe_fail_error);
        PairFailView pairFailView6 = this.failView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView6 = null;
        }
        String string = getString(R$string.oobe_wearos_connect_fail_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        pairFailView6.p(string, "");
        PairFailView pairFailView7 = this.failView;
        if (pairFailView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView7 = null;
        }
        String string2 = getString(R$string.oobe_pair_repair);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        pairFailView7.o(string2, "");
        PairFailView pairFailView8 = this.failView;
        if (pairFailView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView2 = pairFailView8;
        }
        pairFailView2.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v7p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosConnectActivity.oc(this.i, view);
            }
        });
        lo4.devicePrimary.nodeApi.b(this);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    public final CharSequence ac() {
        String string;
        String string2 = getString(R$string.oobe_google_play_services_name);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.oobe_wearos_pair_fail_12);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R$string.oobe_wearos_pair_fail_12_new);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = getString(R$string.oobe_wearos_pair_fail_12_tip_clear_cache_data, string2);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        if (Build.VERSION.SDK_INT >= 31) {
            string = getString(R$string.oobe_wearos_pair_fail_12_tip_nearby_devices_permission, string2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = "";
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) string3).append((CharSequence) "\n\n").append((CharSequence) string4).append((CharSequence) "\n\n").append((CharSequence) string5);
        if (string.length() > 0) {
            spannableStringBuilderAppend.append((CharSequence) "\n\n").append((CharSequence) string);
        }
        String string6 = spannableStringBuilderAppend.toString();
        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string6, string2, 0, false, 4, (Object) null);
        while (iIndexOf$default >= 0) {
            int length = string2.length() + iIndexOf$default;
            spannableStringBuilderAppend.setSpan(new a(), iIndexOf$default, length, 33);
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) string6, string2, length, false, 4, (Object) null);
        }
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        return spannableStringBuilderAppend;
    }

    public final void bc() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new WearosConnectActivity$checkDeviceIsError$1(this, null), 2, null);
    }

    public final Object cc(Continuation<? super Boolean> continuation) {
        Object objM4889constructorimpl;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(jz0.n().A(new MessageEvent(11, 11, null), 10000, new b(cancellableContinuationImpl)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "checkOobeIsTimeout is error " + thM4892exceptionOrNullimpl.getMessage());
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final int fc() {
        LiveData<WatchConnectionSetupStep.Status> liveDataA = zb().A();
        int progress = 0;
        if (liveDataA != null) {
            WatchConnectionSetupStep.Status value = liveDataA.getValue();
            if (value instanceof WatchConnectionSetupStep.Status.InProgress) {
                progress = ((WatchConnectionSetupStep.Status.InProgress) value).getProgress();
                gp4.d(this.TAG, "curr progress:" + progress);
            } else {
                gp4.d(this.TAG, "not progress:" + value);
            }
        }
        gp4.d(this.TAG, "getCurrProgress:" + progress);
        return progress;
    }

    public final Runnable gc() {
        return (Runnable) this.errorRunnable.getValue();
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.g.e);
        interests.add(mvc.h.e);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @NotNull
    public final MaterialLoadingProgress hc() {
        MaterialLoadingProgress materialLoadingProgress = this.progressView;
        if (materialLoadingProgress != null) {
            return materialLoadingProgress;
        }
        Intrinsics.throwUninitializedPropertyAccessException("progressView");
        return null;
    }

    @NotNull
    public final TextView ic() {
        TextView textView = this.tvProgress;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
        return null;
    }

    public final void jc() {
        Ma().getStepIcon().setVisibility(8);
        Na().setVisibility(8);
        Ma().getTitleTipRoot().setVisibility(8);
        Ma().getTipMask().setVisibility(8);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    /* renamed from: kc, reason: merged with bridge method [inline-methods] */
    public nsa Sa() {
        return new nsa(R$layout.layout_oobe_wearcon_loading, new Function1() { // from class: com.oplus.aiunit.vision.r7p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosConnectActivity.lc(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bc();
        lo4.devicePrimary.nodeApi.a(this);
    }

    /* renamed from: qc, reason: from getter */
    public final boolean getIsTimeout() {
        return this.isTimeout;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: rc, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull WatchConnectionSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (status instanceof WatchConnectionSetupStep.Status.Failed) {
            gp4.b(this.TAG, "Failed:" + ((WatchConnectionSetupStep.Status.Failed) status).getError());
            return;
        }
        if (!(status instanceof WatchConnectionSetupStep.Status.InProgress)) {
            if (Intrinsics.areEqual(status, WatchConnectionSetupStep.Status.NotStarted.INSTANCE)) {
                return;
            }
            if (!(status instanceof WatchConnectionSetupStep.Status.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            lo4.devicePrimary.nodeApi.a(this);
            LiveData<WatchConnectionSetupStep.Status> liveDataA = zb().A();
            if (liveDataA != null) {
                liveDataA.removeObserver(this);
            }
            Bc();
            ValueAnimator valueAnimator = this.mValueAnimator;
            if (valueAnimator != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                valueAnimator.cancel();
                valueAnimator.setFloatValues(fFloatValue, 100.0f);
                valueAnimator.setDuration(300L);
                valueAnimator.addListener(new c());
                valueAnimator.start();
                return;
            }
            return;
        }
        float progress = ((WatchConnectionSetupStep.Status.InProgress) status).getProgress();
        if (this.currSetupProgress != progress) {
            this.currSetupProgress = progress;
            Ac();
        }
        if (progress == 25.0f) {
            bc();
        }
        ValueAnimator valueAnimator2 = this.mValueAnimator;
        if (valueAnimator2 != null) {
            Object animatedValue2 = valueAnimator2.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue2 = ((Float) animatedValue2).floatValue();
            gp4.a(this.TAG, "syncStart animatedValue:" + fFloatValue2 + ",currentPercent:" + progress);
            valueAnimator2.cancel();
            if (progress >= 100.0f) {
                progress = 99.0f;
            }
            valueAnimator2.setFloatValues(fFloatValue2, progress);
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, progress);
            valueAnimatorOfFloat.setDuration(5000L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.s7p
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    WearosConnectActivity.sc(this.i, valueAnimator3);
                }
            });
            this.mValueAnimator = valueAnimatorOfFloat;
        }
        ValueAnimator valueAnimator3 = this.mValueAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void uc() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", this.GMS_PACKAGE_NAME, null));
            startActivity(intent);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "openGmsAppInfoPage error:" + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public final void vc() {
        nn4 nn4Var = lo4.devicePrimary.callApi;
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        MessageEvent messageEventO0 = d5c.o0();
        Intrinsics.checkNotNullExpressionValue(messageEventO0, "sendDeviceJumpResetMessage(...)");
        nn4.m(nn4Var, mDeviceMac, messageEventO0, new e(), null, 0L, 3, 24, null);
    }

    public final void wc(@NotNull MaterialLoadingProgress materialLoadingProgress) {
        Intrinsics.checkNotNullParameter(materialLoadingProgress, "<set-?>");
        this.progressView = materialLoadingProgress;
    }

    public final void xc(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvProgress = textView;
    }

    public final void yc(int progress, CharSequence tip) {
        gp4.d(this.TAG, "showError");
        jc();
        View view = this.loadingRoot;
        PairFailView pairFailView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingRoot");
            view = null;
        }
        view.setVisibility(8);
        PairFailView pairFailView2 = this.failView;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView2 = null;
        }
        pairFailView2.p(getString(R$string.oobe_pair_default) + "(G-" + progress + ")", tip);
        PairFailView pairFailView3 = this.failView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView3 = null;
        }
        pairFailView3.getTvTitleTip().setMovementMethod(LinkMovementMethod.getInstance());
        PairFailView pairFailView4 = this.failView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView4;
        }
        pairFailView.setVisibility(0);
    }
}
