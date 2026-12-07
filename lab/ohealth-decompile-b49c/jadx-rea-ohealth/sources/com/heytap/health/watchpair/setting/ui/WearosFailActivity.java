package com.heytap.health.watchpair.setting.ui;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.ui.WearosFailActivity;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.z2h;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watchpair/setting/ui/WearosFailActivity;", "Lcom/heytap/health/base/BaseOobeActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/watchpair/view/PairFailView;", "n", "Lcom/heytap/health/watchpair/view/PairFailView;", "pairView", "", "o", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosFailActivity extends BaseOobeActivity {

    /* renamed from: n, reason: from kotlin metadata */
    public PairFailView pairView;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosFailActivity";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public static final void Fa(final WearosFailActivity wearosFailActivity, View view) {
        PairFailView pairFailView = wearosFailActivity.pairView;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView = null;
        }
        pairFailView.getDevicePageLayout().setCurrentPageType(DevicePageType.LOADING);
        WearOsHelper.a.s().l().observe(wearosFailActivity, new a(new Function1() { // from class: com.oplus.aiunit.vision.e8p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosFailActivity.Ga(this.i, (z2h) obj);
            }
        }));
    }

    public static final Unit Ga(WearosFailActivity wearosFailActivity, z2h z2hVar) {
        xkd.u(wearosFailActivity, false, false, 0L, null, 30, null);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OobeHelper.a.g();
        PairFailView pairFailView = new PairFailView(this, null, 0, 6, null);
        this.pairView = pairFailView;
        setContentView(pairFailView);
        za(false);
        PairFailView pairFailView2 = this.pairView;
        PairFailView pairFailView3 = null;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView2 = null;
        }
        COUIToolbar toolbar = pairFailView2.getToolbar();
        this.mToolbar = toolbar;
        toolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        PairFailView pairFailView4 = this.pairView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView4 = null;
        }
        pairFailView4.setTopImg(R$drawable.oobe_fail_error);
        PairFailView pairFailView5 = this.pairView;
        if (pairFailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView5 = null;
        }
        String string = getString(R$string.oobe_pair_default);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        pairFailView5.p(string, "");
        PairFailView pairFailView6 = this.pairView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
            pairFailView6 = null;
        }
        String string2 = getString(R$string.oobe_exit_pair);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        pairFailView6.o(string2, "");
        PairFailView pairFailView7 = this.pairView;
        if (pairFailView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairView");
        } else {
            pairFailView3 = pairFailView7;
        }
        pairFailView3.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d8p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosFailActivity.Fa(this.i, view);
            }
        });
    }
}
