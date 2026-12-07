package com.heytap.health.watchpair.setting.wearos;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.BaseWearosViewModel;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u00052\b\u0012\u0004\u0012\u00028\u00010\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\bJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010+\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001c¨\u0006,"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "view", "", "status", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "Landroidx/lifecycle/Observer;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface$OnClickListener;", "positiveListener", "negativeListener", "Gb", "(Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;)V", "Fb", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Eb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Db", "()Lcom/heytap/health/watchpair/setting/wearos/BaseWearosViewModel;", "wb", "yb", "()Lcom/heytap/health/watchpair/view/WatchView;", "", "z", "Ljava/lang/String;", "TAG", "Landroidx/appcompat/app/AlertDialog;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/appcompat/app/AlertDialog;", "mSetupTimeoutDialog", "B", "Lkotlin/Lazy;", "zb", "viewModel", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseWearosOobeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWearosOobeActivity.kt\ncom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1#2:154\n1869#3,2:155\n*S KotlinDebug\n*F\n+ 1 BaseWearosOobeActivity.kt\ncom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity\n*L\n87#1:155,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class BaseWearosOobeActivity<view extends BaseWearosViewModel<?, status>, status> extends BaseOobeCompatActivity implements Observer<status> {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mSetupTimeoutDialog;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "BaseWearosOobeActivity";

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ah1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseWearosOobeActivity.Kb(this.i);
        }
    });

    public static final Fragment Ab() {
        return new WearosOobeContentFragment();
    }

    public static final Unit Bb(BaseWearosOobeActivity baseWearosOobeActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseWearosOobeActivity.Ma().setWatchCenterLayoutParams(it);
        return Unit.INSTANCE;
    }

    public static final Unit Cb(BaseWearosOobeActivity baseWearosOobeActivity) {
        gp4.b(baseWearosOobeActivity.getClass().getSimpleName(), "setupManagerError!!!!");
        baseWearosOobeActivity.za(false);
        baseWearosOobeActivity.Ka().setCurrentPageType(DevicePageType.LOADING);
        baseWearosOobeActivity.Ca();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Hb(BaseWearosOobeActivity baseWearosOobeActivity, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSetupTimeoutDialog");
        }
        if ((i & 1) != 0) {
            onClickListener = null;
        }
        if ((i & 2) != 0) {
            onClickListener2 = null;
        }
        baseWearosOobeActivity.Gb(onClickListener, onClickListener2);
    }

    public static final void Ib(DialogInterface.OnClickListener onClickListener, BaseWearosOobeActivity baseWearosOobeActivity, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        baseWearosOobeActivity.Fb();
        dialogInterface.dismiss();
    }

    public static final void Jb(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        dialogInterface.dismiss();
    }

    public static final BaseWearosViewModel Kb(BaseWearosOobeActivity baseWearosOobeActivity) {
        return baseWearosOobeActivity.Db();
    }

    public static final void xb(BaseWearosOobeActivity baseWearosOobeActivity) throws Resources.NotFoundException {
        WatchView watchViewYb = baseWearosOobeActivity.yb();
        if (watchViewYb == null) {
            return;
        }
        watchViewYb.E(baseWearosOobeActivity.k, baseWearosOobeActivity.l);
        baseWearosOobeActivity.Eb(watchViewYb);
    }

    public final view Db() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass == null || !(genericSuperclass instanceof ParameterizedType)) {
            throw new IllegalStateException("initViewModel fail");
        }
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<view of com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity>");
        return (view) viewModelProvider.get((Class) type);
    }

    public void Eb(@NotNull WatchView watchView) {
        Intrinsics.checkNotNullParameter(watchView, "watchView");
        gjd.c(this.l).M3(watchView);
    }

    public void Fb() {
        Intent intent = new Intent(this, (Class<?>) PairGuideActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("device_address", this.k);
        intent.putExtra("device_model", this.l);
        if (lo4.managerApi.getBoundDeviceInfoByMac(this.k) != null) {
            intent.putExtra("device_skip_pair", true);
        }
        startActivity(intent);
    }

    public final void Gb(@Nullable final DialogInterface.OnClickListener positiveListener, @Nullable final DialogInterface.OnClickListener negativeListener) {
        gp4.d(this.TAG, "showSetupTimeoutDialog");
        if (this.mSetupTimeoutDialog == null) {
            AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(R$string.oobe_setup_timeout).setPositiveButton(R$string.oobe_pair_repair, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ch1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BaseWearosOobeActivity.Ib(positiveListener, this, dialogInterface, i);
                }
            }).setNegativeButton(R$string.oobe_continue_pair, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dh1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BaseWearosOobeActivity.Jb(negativeListener, dialogInterface, i);
                }
            }).create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            this.mSetupTimeoutDialog = alertDialogCreate;
        }
        AlertDialog alertDialog = this.mSetupTimeoutDialog;
        if (alertDialog == null || alertDialog.isShowing()) {
            return;
        }
        alertDialog.show();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return new e68(new Function0() { // from class: com.oplus.aiunit.vision.yg1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseWearosOobeActivity.Ab();
            }
        }, "wearos_oobe_content", new Function1() { // from class: com.oplus.aiunit.vision.zg1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWearosOobeActivity.Bb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        za(false);
        zb().F(new Function0() { // from class: com.oplus.aiunit.vision.xg1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseWearosOobeActivity.Cb(this.i);
            }
        });
        zb().t();
        LiveData<status> liveDataA = zb().A();
        if (liveDataA != null) {
            liveDataA.observe(this, this);
        }
        wb();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void wb() throws Resources.NotFoundException {
        WatchView watchViewYb = yb();
        if (watchViewYb == null) {
            Ma().getContentFragmentContainer().post(new Runnable() { // from class: com.oplus.aiunit.vision.bh1
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    BaseWearosOobeActivity.xb(this.i);
                }
            });
        } else {
            watchViewYb.E(this.k, this.l);
            Eb(watchViewYb);
        }
    }

    public final WatchView yb() {
        WatchView watchView;
        WatchView watchViewG0;
        WatchView watchView2 = (WatchView) findViewById(R$id.watchview);
        if (watchView2 != null) {
            return watchView2;
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            WearosOobeContentFragment wearosOobeContentFragment = fragment instanceof WearosOobeContentFragment ? (WearosOobeContentFragment) fragment : null;
            if (wearosOobeContentFragment != null && (watchViewG0 = wearosOobeContentFragment.getWatchView()) != null) {
                return watchViewG0;
            }
            View view = fragment.getView();
            if (view != null && (watchView = (WatchView) view.findViewById(R$id.watchview)) != null) {
                return watchView;
            }
        }
        return (WatchView) Ma().getContentFragmentContainer().findViewById(R$id.watchview);
    }

    @NotNull
    public final view zb() {
        return (view) this.viewModel.getValue();
    }
}
