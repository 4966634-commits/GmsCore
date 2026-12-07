package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.Insets;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestActivity;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import com.heytap.sporthealth.blib.basic.ui.DeviceStateFragment;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.SleepHabit;
import com.oplus.aiunit.vision.UIState;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.w0h;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestViewModel;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestFragment;", "Ta", "()Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestFragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "sleepRest", "Ra", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAllRestUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAllRestUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestActivity\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,303:1\n200#2:304\n1#3:305\n256#4,2:306\n*S KotlinDebug\n*F\n+ 1 SleepAllRestUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestActivity\n*L\n94#1:304\n96#1:306,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepAllRestActivity extends BasicStateActivity<SleepAllRestViewModel> {
    public static final int l = BasicStateActivity.k;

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

    public static final Unit Ka(final SleepAllRestActivity sleepAllRestActivity, final FrameLayout box) {
        Intrinsics.checkNotNullParameter(box, "$this$box");
        box.setClipChildren(false);
        sleepAllRestActivity.floatingButton(box, new Function1() { // from class: com.oplus.aiunit.vision.sri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestActivity.La(this.i, (COUIFloatingButton) obj);
            }
        });
        sleepAllRestActivity.frameLayoutParam(box, -1, -1, new Function1() { // from class: com.oplus.aiunit.vision.tri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestActivity.Oa((FrameLayout.LayoutParams) obj);
            }
        });
        sleepAllRestActivity.mapChangeNoNull(sleepAllRestActivity.ua().F(), new Function1() { // from class: com.oplus.aiunit.vision.uri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestActivity.Pa((UIState) obj);
            }
        }).observe(sleepAllRestActivity, new a(new Function1() { // from class: com.oplus.aiunit.vision.vri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestActivity.Qa(box, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit La(final SleepAllRestActivity sleepAllRestActivity, COUIFloatingButton floatingButton) {
        Intrinsics.checkNotNullParameter(floatingButton, "$this$floatingButton");
        floatingButton.setMainFabDrawable(w0h.g(R$drawable.settings_sleep_add_habit));
        sleepAllRestActivity.frameLayoutParam(floatingButton, w0h.b(56.0f), w0h.b(56.0f), new Function1() { // from class: com.oplus.aiunit.vision.wri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestActivity.Ma((FrameLayout.LayoutParams) obj);
            }
        });
        floatingButton.setFloatingButtonClickListener(new COUIFloatingButton.n() { // from class: com.oplus.aiunit.vision.xri
            @Override // com.coui.appcompat.floatingactionbutton.COUIFloatingButton.n
            public final void a() {
                SleepAllRestActivity.Na(this.a);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Ma(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.bottomMargin = w0h.b(36.0f);
        frameLayoutParam.rightMargin = w0h.b(26.0f);
        frameLayoutParam.gravity = 8388693;
        return Unit.INSTANCE;
    }

    public static final void Na(SleepAllRestActivity sleepAllRestActivity) {
        Sa(sleepAllRestActivity, null, 1, null);
    }

    public static final Unit Oa(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean Pa(UIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.getState() != DevicePageType.UI_EMPTY) {
            if (it.getState() == DevicePageType.NORMAL) {
                Object objC = it.c();
                if (!(objC instanceof SleepHabit)) {
                    objC = null;
                }
                if (!(((SleepHabit) objC) != null ? !r4.getEditMode() : false)) {
                    z = false;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Unit Qa(FrameLayout frameLayout, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        frameLayout.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Sa(SleepAllRestActivity sleepAllRestActivity, SleepSettingBean.SleepRest sleepRest, int i, Object obj) {
        if ((i & 1) != 0) {
            sleepRest = null;
        }
        sleepAllRestActivity.Ra(sleepRest);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return R$string.device_settings_title_accord_rest;
    }

    public final void Ra(@Nullable SleepSettingBean.SleepRest sleepRest) {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new SleepRestEditFrag(sleepRest));
        cOUIBottomSheetDialogFragment.setIsShowInMaxHeight(true);
        cOUIBottomSheetDialogFragment.show(getSupportFragmentManager(), "DIALOG_FRAGMENT_TAG");
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Ta, reason: merged with bridge method [inline-methods] */
    public SleepAllRestFragment Aa() {
        return new SleepAllRestFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        UIState<SleepHabit> value = ua().F().getValue();
        if ((value != null ? value.getState() : null) == DevicePageType.NORMAL && ua().X().getEditMode()) {
            ua().W0(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestActivity.onCreate.1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "androidx/core/view/ViewKt$doOnPreDraw$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 SleepAllRestUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestActivity$onCreate$1\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,414:1\n67#2,6:415\n74#2,2:425\n326#3,4:421\n*S KotlinDebug\n*F\n+ 1 SleepAllRestUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestActivity$onCreate$1\n*L\n72#1:421,4\n*E\n"})
            /* renamed from: com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestActivity$onCreate$1$a */
            public static final class a implements Runnable {
                public final /* synthetic */ View i;
                public final /* synthetic */ AnonymousClass1 j;
                public final /* synthetic */ int k;
                public final /* synthetic */ View l;
                public final /* synthetic */ Fragment m;

                public a(View view, AnonymousClass1 anonymousClass1, int i, View view2, Fragment fragment) {
                    this.i = view;
                    this.j = anonymousClass1;
                    this.k = i;
                    this.l = view2;
                    this.m = fragment;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object objM4889constructorimpl;
                    Insets insets;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ViewCompat.getRootWindowInsets(this.m.requireActivity().getWindow().getDecorView()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        objM4889constructorimpl = null;
                    }
                    WindowInsetsCompat windowInsetsCompat = (WindowInsetsCompat) objM4889constructorimpl;
                    int i = (windowInsetsCompat == null || (insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars())) == null) ? 0 : insets.top;
                    f2b.o("SleepAllRest", "statusBarFix static=" + this.k + ", topInset=" + i);
                    if (i > this.k) {
                        View view = this.l;
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams.height = i;
                        view.setLayoutParams(layoutParams);
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentViewCreated(FragmentManager fm, Fragment fragment, View view, Bundle savedInstanceState2) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(view, "view");
                if ((fragment instanceof DeviceStateFragment) && (view instanceof ViewGroup)) {
                    int iG = oth.g();
                    ViewGroup viewGroup = (ViewGroup) view;
                    View view2 = new View(viewGroup.getContext());
                    viewGroup.addView(view2, 0);
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = -1;
                    layoutParams.height = iG;
                    view2.setLayoutParams(layoutParams);
                    view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
                    OneShotPreDrawListener.add(view, new a(view, this, iG, view2, fragment));
                }
            }
        }, false);
        ViewDsl.M9(this, (FrameLayout) findViewById(R.id.content), 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.rri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestActivity.Ka(this.i, (FrameLayout) obj);
            }
        }, 3, null);
    }
}
