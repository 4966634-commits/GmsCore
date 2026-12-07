package com.heytap.health.watchpair.setting.wearos;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.wearos.SetupNavigator;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.z64;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010\u0002\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0017\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00028\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0007R\u001d\u0010\u001e\u001a\u0004\u0018\u00018\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R#\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u000eR\u0014\u0010,\u001a\u00020\u00108$X¤\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "setup", "", "status", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "t", "Landroidx/lifecycle/LiveData;", "C", "(Lcom/google/android/libraries/wear/companion/setup/SetupStep;)Landroidx/lifecycle/LiveData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/lifecycle/LiveData;", "R", "", "reason", "default", "", "showErrorDialog", "Lkotlin/Function1;", Constants.EXTRA_INTENT_ACTION, "x", "(Ljava/lang/String;Ljava/lang/Object;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "G", "j", "Lkotlin/Lazy;", "v", "()Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "currSetup", "Lkotlin/Function0;", "k", "Lkotlin/jvm/functions/Function0;", "getSetupManagerErrorListener", "()Lkotlin/jvm/functions/Function0;", UserInfo.SEX_FEMALE, "(Lkotlin/jvm/functions/Function0;)V", "setupManagerErrorListener", CmcdData.STREAM_TYPE_LIVE, "w", "mStatusLiveData", "B", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class BaseWearosViewModel<setup extends SetupStep, status> extends BaseViewModel {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> setupManagerErrorListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy currSetup = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.eh1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseWearosViewModel.u(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mStatusLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fh1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseWearosViewModel.D(this.i);
        }
    });

    public static final LiveData D(final BaseWearosViewModel baseWearosViewModel) {
        return (LiveData) y(baseWearosViewModel, "mStatusLiveData init", null, false, new Function1() { // from class: com.oplus.aiunit.vision.gh1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWearosViewModel.E(this.i, (SetupStep) obj);
            }
        }, 4, null);
    }

    public static final LiveData E(BaseWearosViewModel baseWearosViewModel, SetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return baseWearosViewModel.C(it);
    }

    public static final SetupStep u(BaseWearosViewModel baseWearosViewModel) {
        SetupStep setupStepH = SetupNavigator.INSTANCE.a(z64.a.a()).h();
        if (setupStepH != null) {
            return setupStepH;
        }
        baseWearosViewModel.G();
        return null;
    }

    public static /* synthetic */ Object y(BaseWearosViewModel baseWearosViewModel, String str, Object obj, boolean z, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSetup");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return baseWearosViewModel.x(str, obj, z, function1);
    }

    public static final void z(BaseWearosViewModel baseWearosViewModel) {
        baseWearosViewModel.G();
    }

    @Nullable
    public final LiveData<status> A() {
        return w();
    }

    @NotNull
    public abstract String B();

    @NotNull
    public abstract LiveData<status> C(@NotNull setup setup);

    public final void F(@Nullable Function0<Unit> function0) {
        this.setupManagerErrorListener = function0;
    }

    public final void G() {
        Function0<Unit> function0 = this.setupManagerErrorListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void t() {
        if (SetupNavigator.INSTANCE.a(z64.a.a()).h() == null) {
            gp4.b(B(), "checkSetupAvailable fail");
            G();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final setup v() {
        return (setup) this.currSetup.getValue();
    }

    public final LiveData<status> w() {
        return (LiveData) this.mStatusLiveData.getValue();
    }

    public final <R> R x(@NotNull String reason, R r, boolean showErrorDialog, @NotNull Function1<? super setup, ? extends R> action) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(action, "action");
        SetupStep setupStepV = v();
        if (setupStepV != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                boolean zIsAvailable = setupStepV.isAvailable();
                gp4.d(B(), reason + " getSetup available:" + zIsAvailable);
                objM4889constructorimpl = Result.m4889constructorimpl(action.invoke(setupStepV));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b(B(), reason + " getSetup fail " + thM4892exceptionOrNullimpl.getMessage());
                if (showErrorDialog) {
                    ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseWearosViewModel.z(this.i);
                        }
                    });
                }
                objM4889constructorimpl = r;
            }
            if (objM4889constructorimpl != null) {
                return (R) objM4889constructorimpl;
            }
        }
        gp4.b(B(), reason + " getSetup setup is null");
        return r;
    }
}
