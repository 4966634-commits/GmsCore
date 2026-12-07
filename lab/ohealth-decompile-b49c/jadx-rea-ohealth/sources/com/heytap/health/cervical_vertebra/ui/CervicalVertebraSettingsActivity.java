package com.heytap.health.cervical_vertebra.ui;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoice;
import com.heytap.health.cervical_vertebra.bean.CervicalVertebraSettings;
import com.heytap.health.cervical_vertebra.bean.HandsetState;
import com.heytap.health.cervical_vertebra.bean.SettingsRequest;
import com.heytap.health.cervical_vertebra.ui.CervicalVertebraSettingsActivity;
import com.heytap.health.cervical_vertebra.viewmodel.CalibrationPrepareViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.CervicalVertebraViewModel;
import com.oplus.aiunit.vision.c43;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.m33;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u1;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervical_vertebra/CervicalVertebraSettingsActivity")
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0015¢\u0006\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00104\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u0010#\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R\"\u00108\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-\"\u0004\b7\u0010/R\"\u0010<\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'R\"\u0010@\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b>\u0010-\"\u0004\b?\u0010/R\u0016\u0010B\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010#R\u0016\u0010D\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010#R\u0016\u0010F\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010#R\u0016\u0010H\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010#R\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR5\u0010Z\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b\u0012\u0004\u0012\u00020\u00040U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR)\u0010]\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00040U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010W\u001a\u0004\b\\\u0010YR\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CervicalVertebraSettingsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Na", "Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;", "data", "Za", "(Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;)V", "Lkotlin/Pair;", "", "result", "Ya", "(Lkotlin/Pair;)V", "Landroidx/appcompat/app/AlertDialog;", "kotlin.jvm.PlatformType", "hb", "()Landroidx/appcompat/app/AlertDialog;", "type", "kb", "(I)V", "db", "Va", "Lcom/heytap/health/cervical_vertebra/bean/HandsetState;", "handsetState", "Xa", "(Lcom/heytap/health/cervical_vertebra/bean/HandsetState;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View;", "La", "()Landroid/view/View;", "setMRealTimeView", "(Landroid/view/View;)V", "mRealTimeView", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "j", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "Ka", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "cb", "(Lcom/coui/appcompat/couiswitch/COUISwitch;)V", "mRealTime", "k", "Ia", "setMFatigueRemindView", "mFatigueRemindView", CmcdData.STREAM_TYPE_LIVE, "Ha", "bb", "mFatigueRemind", CmcdData.OBJECT_TYPE_MANIFEST, "Ga", "setMCervicalSpineRemindView", "mCervicalSpineRemindView", "n", "Fa", "ab", "mCervicalSpineRemind", "o", "mCalibrationView", TtmlNode.TAG_P, "mFatigueDivider", "q", "mCervicalSpineDivider", "r", "mExplanationView", "Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel;", "mCervicalVertebraeViewModel", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "t", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "mCalibrationVoice", "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationPrepareViewModel;", "u", "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationPrepareViewModel;", "mCalibrationPrepareViewModel", "Lkotlin/Function1;", "v", "Lkotlin/Lazy;", "Ma", "()Lkotlin/jvm/functions/Function1;", "mSettingsObserver", "w", "Ja", "mHandStateObserver", "", "x", "Z", "hadClick", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalVertebraSettingsActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public View mRealTimeView;

    /* renamed from: j, reason: from kotlin metadata */
    public COUISwitch mRealTime;

    /* renamed from: k, reason: from kotlin metadata */
    public View mFatigueRemindView;

    /* renamed from: l, reason: from kotlin metadata */
    public COUISwitch mFatigueRemind;

    /* renamed from: m, reason: from kotlin metadata */
    public View mCervicalSpineRemindView;

    /* renamed from: n, reason: from kotlin metadata */
    public COUISwitch mCervicalSpineRemind;

    /* renamed from: o, reason: from kotlin metadata */
    public View mCalibrationView;

    /* renamed from: p, reason: from kotlin metadata */
    public View mFatigueDivider;

    /* renamed from: q, reason: from kotlin metadata */
    public View mCervicalSpineDivider;

    /* renamed from: r, reason: from kotlin metadata */
    public View mExplanationView;

    /* renamed from: s, reason: from kotlin metadata */
    public CervicalVertebraViewModel mCervicalVertebraeViewModel;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public CalibrationVoice mCalibrationVoice;

    /* renamed from: u, reason: from kotlin metadata */
    public CalibrationPrepareViewModel mCalibrationPrepareViewModel;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSettingsObserver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v33
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CervicalVertebraSettingsActivity.Ua(this.i);
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy mHandStateObserver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w33
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CervicalVertebraSettingsActivity.Ta(this.i);
        }
    });

    /* renamed from: x, reason: from kotlin metadata */
    public boolean hadClick;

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

    private final void Na() {
        La().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CervicalVertebraSettingsActivity.Oa(this.i, view);
            }
        });
        Ia().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                CervicalVertebraSettingsActivity.Pa(this.i, view);
            }
        });
        Ga().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                CervicalVertebraSettingsActivity.Qa(this.i, view);
            }
        });
        View view = this.mCalibrationView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationView");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CervicalVertebraSettingsActivity.Ra(this.i, view3);
            }
        });
        View view3 = this.mExplanationView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExplanationView");
        } else {
            view2 = view3;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                CervicalVertebraSettingsActivity.Sa(this.i, view4);
            }
        });
    }

    public static final void Oa(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, View view) {
        cervicalVertebraSettingsActivity.hadClick = true;
        CervicalVertebraViewModel cervicalVertebraViewModel = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
        CervicalVertebraViewModel cervicalVertebraViewModel2 = null;
        if (cervicalVertebraViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel = null;
        }
        if (cervicalVertebraViewModel.s(false)) {
            cervicalVertebraSettingsActivity.Ka().G();
            if (cervicalVertebraSettingsActivity.Ka().isChecked()) {
                cervicalVertebraSettingsActivity.hb();
                return;
            }
            CervicalVertebraViewModel cervicalVertebraViewModel3 = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
            if (cervicalVertebraViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
                cervicalVertebraViewModel3 = null;
            }
            if (!cervicalVertebraViewModel3.z()) {
                cervicalVertebraSettingsActivity.db();
                return;
            }
            CervicalVertebraViewModel cervicalVertebraViewModel4 = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
            if (cervicalVertebraViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            } else {
                cervicalVertebraViewModel2 = cervicalVertebraViewModel4;
            }
            cervicalVertebraViewModel2.O(new SettingsRequest(1, true));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void Pa(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, View view) throws Resources.NotFoundException {
        cervicalVertebraSettingsActivity.hadClick = true;
        if (!m33.INSTANCE.a()) {
            cervicalVertebraSettingsActivity.kb(1);
            return;
        }
        CervicalVertebraViewModel cervicalVertebraViewModel = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
        CervicalVertebraViewModel cervicalVertebraViewModel2 = null;
        if (cervicalVertebraViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel = null;
        }
        if (cervicalVertebraViewModel.s(false)) {
            cervicalVertebraSettingsActivity.Ha().G();
            boolean zIsChecked = cervicalVertebraSettingsActivity.Ha().isChecked();
            CervicalVertebraViewModel cervicalVertebraViewModel3 = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
            if (cervicalVertebraViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            } else {
                cervicalVertebraViewModel2 = cervicalVertebraViewModel3;
            }
            cervicalVertebraViewModel2.O(new SettingsRequest(2, true ^ zIsChecked));
        }
    }

    public static final void Qa(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, View view) throws Resources.NotFoundException {
        cervicalVertebraSettingsActivity.hadClick = true;
        if (!m33.INSTANCE.a()) {
            cervicalVertebraSettingsActivity.kb(2);
            return;
        }
        CervicalVertebraViewModel cervicalVertebraViewModel = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
        CervicalVertebraViewModel cervicalVertebraViewModel2 = null;
        if (cervicalVertebraViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel = null;
        }
        if (cervicalVertebraViewModel.s(false)) {
            cervicalVertebraSettingsActivity.Fa().G();
            boolean zIsChecked = cervicalVertebraSettingsActivity.Fa().isChecked();
            CervicalVertebraViewModel cervicalVertebraViewModel3 = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
            if (cervicalVertebraViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            } else {
                cervicalVertebraViewModel2 = cervicalVertebraViewModel3;
            }
            cervicalVertebraViewModel2.O(new SettingsRequest(3, true ^ zIsChecked));
        }
    }

    public static final void Ra(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, View view) {
        u1.c().a("/cervical_vertebra/CalibrationPrepareActivity").navigation(cervicalVertebraSettingsActivity);
    }

    public static final void Sa(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, View view) {
        u1.c().a("/cervical_vertebra/CervicalVertebraDescActivity").navigation(cervicalVertebraSettingsActivity);
    }

    public static final KFunction Ta(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity) {
        return new CervicalVertebraSettingsActivity$mHandStateObserver$2$1(cervicalVertebraSettingsActivity);
    }

    public static final KFunction Ua(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity) {
        return new CervicalVertebraSettingsActivity$mSettingsObserver$2$1(cervicalVertebraSettingsActivity);
    }

    public static final Unit Wa(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, CalibrationVoice calibrationVoice) {
        cervicalVertebraSettingsActivity.mCalibrationVoice = calibrationVoice;
        return Unit.INSTANCE;
    }

    public static final void eb(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, DialogInterface dialogInterface) {
        cervicalVertebraSettingsActivity.Va();
    }

    public static final void fb(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        cervicalVertebraSettingsActivity.Va();
        dialog.dismiss();
    }

    public static final void gb(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        cervicalVertebraSettingsActivity.Ka().H();
        cervicalVertebraSettingsActivity.Ka().setChecked(false);
        Intent intent = new Intent(cervicalVertebraSettingsActivity, (Class<?>) CalibrationDetectActivity.class);
        intent.putExtra("calibration_voice", cervicalVertebraSettingsActivity.mCalibrationVoice);
        intent.putExtra("pageFrom", 3);
        cervicalVertebraSettingsActivity.startActivity(intent);
        dialog.dismiss();
    }

    public static final void ib(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        cervicalVertebraSettingsActivity.Ka().H();
        cervicalVertebraSettingsActivity.Ka().setChecked(true);
        dialog.dismiss();
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.realtime);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setMRealTimeView(viewFindViewById);
        View viewLa = La();
        int i = R$id.item_title;
        View viewFindViewById2 = viewLa.findViewById(i);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setText(getString(R$string.cervical_setting_realtime_title));
        View viewLa2 = La();
        int i2 = R$id.item_content;
        View viewFindViewById3 = viewLa2.findViewById(i2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ((TextView) viewFindViewById3).setText(getString(R$string.cervical_setting_realtime_desc));
        View viewLa3 = La();
        int i3 = R$id.item_switch;
        View viewFindViewById4 = viewLa3.findViewById(i3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        cb((COUISwitch) viewFindViewById4);
        Ka().setLoadingStyle(true);
        View viewFindViewById5 = findViewById(R$id.calibration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.mCalibrationView = viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.fatigue_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.mFatigueDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.fatigue_remind);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setMFatigueRemindView(viewFindViewById7);
        View viewFindViewById8 = Ia().findViewById(i);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        ((TextView) viewFindViewById8).setText(getString(R$string.cervical_setting_fatigue_title));
        View viewFindViewById9 = Ia().findViewById(i2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        ((TextView) viewFindViewById9).setText(getString(R$string.cervical_setting_fatigue_desc));
        View viewFindViewById10 = Ia().findViewById(i3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        bb((COUISwitch) viewFindViewById10);
        Ha().setLoadingStyle(true);
        Ia().setVisibility(8);
        View viewFindViewById11 = findViewById(R$id.cervical_spine_remind);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        setMCervicalSpineRemindView(viewFindViewById11);
        View viewFindViewById12 = Ga().findViewById(i);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        ((TextView) viewFindViewById12).setText(getString(R$string.cervical_setting_cervical_spine_title));
        View viewFindViewById13 = Ga().findViewById(i2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        ((TextView) viewFindViewById13).setText(getString(R$string.cervical_setting_cervical_spine_desc));
        View viewFindViewById14 = Ga().findViewById(i3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        ab((COUISwitch) viewFindViewById14);
        Fa().setLoadingStyle(true);
        Ga().setVisibility(8);
        View viewFindViewById15 = findViewById(R$id.cervical_spine_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.mCervicalSpineDivider = viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.explanation);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.mExplanationView = viewFindViewById16;
    }

    public static final void jb(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CervicalVertebraViewModel cervicalVertebraViewModel = cervicalVertebraSettingsActivity.mCervicalVertebraeViewModel;
        if (cervicalVertebraViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel = null;
        }
        cervicalVertebraViewModel.O(new SettingsRequest(1, false));
        dialog.dismiss();
    }

    public static final void lb(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void mb(CervicalVertebraSettingsActivity cervicalVertebraSettingsActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        twc.b(cervicalVertebraSettingsActivity);
    }

    @NotNull
    public final COUISwitch Fa() {
        COUISwitch cOUISwitch = this.mCervicalSpineRemind;
        if (cOUISwitch != null) {
            return cOUISwitch;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineRemind");
        return null;
    }

    @NotNull
    public final View Ga() {
        View view = this.mCervicalSpineRemindView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineRemindView");
        return null;
    }

    @NotNull
    public final COUISwitch Ha() {
        COUISwitch cOUISwitch = this.mFatigueRemind;
        if (cOUISwitch != null) {
            return cOUISwitch;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFatigueRemind");
        return null;
    }

    @NotNull
    public final View Ia() {
        View view = this.mFatigueRemindView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFatigueRemindView");
        return null;
    }

    public final Function1<HandsetState, Unit> Ja() {
        return (Function1) this.mHandStateObserver.getValue();
    }

    @NotNull
    public final COUISwitch Ka() {
        COUISwitch cOUISwitch = this.mRealTime;
        if (cOUISwitch != null) {
            return cOUISwitch;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRealTime");
        return null;
    }

    @NotNull
    public final View La() {
        View view = this.mRealTimeView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRealTimeView");
        return null;
    }

    public final Function1<Pair<Integer, CervicalVertebraSettings>, Unit> Ma() {
        return (Function1) this.mSettingsObserver.getValue();
    }

    public final void Va() {
        Ka().H();
        Ka().setChecked(false);
    }

    public final void Xa(HandsetState handsetState) {
        CervicalVertebraViewModel cervicalVertebraViewModel = this.mCervicalVertebraeViewModel;
        CervicalVertebraViewModel cervicalVertebraViewModel2 = null;
        if (cervicalVertebraViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel = null;
        }
        Pair<Integer, CervicalVertebraSettings> value = cervicalVertebraViewModel.M().getValue();
        CervicalVertebraSettings second = value != null ? value.getSecond() : null;
        if (handsetState == null || second == null || !second.getRealtime() || !Intrinsics.areEqual(handsetState.isCalibration(), Boolean.FALSE)) {
            return;
        }
        CervicalVertebraViewModel cervicalVertebraViewModel3 = this.mCervicalVertebraeViewModel;
        if (cervicalVertebraViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
        } else {
            cervicalVertebraViewModel2 = cervicalVertebraViewModel3;
        }
        if (!cervicalVertebraViewModel2.A() || isFinishing()) {
            return;
        }
        db();
    }

    public final void Ya(Pair<Integer, CervicalVertebraSettings> result) {
        int iT = 1;
        if ((result.getSecond() == null || result.getFirst().intValue() != 1) && this.hadClick) {
            CervicalVertebraViewModel cervicalVertebraViewModel = this.mCervicalVertebraeViewModel;
            CervicalVertebraViewModel cervicalVertebraViewModel2 = null;
            if (cervicalVertebraViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
                cervicalVertebraViewModel = null;
            }
            if (c43.a.i()) {
                CervicalVertebraViewModel cervicalVertebraViewModel3 = this.mCervicalVertebraeViewModel;
                if (cervicalVertebraViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
                } else {
                    cervicalVertebraViewModel2 = cervicalVertebraViewModel3;
                }
                iT = cervicalVertebraViewModel2.t(result.getFirst().intValue());
            }
            cervicalVertebraViewModel.E(iT);
        }
        Za(result.getSecond());
    }

    public final void Za(CervicalVertebraSettings data) {
        l33.INSTANCE.b("onQueryResult: " + (data == null));
        Ka().H();
        Ha().H();
        Fa().H();
        if (data == null) {
            return;
        }
        int i = data.getRealtime() ? 0 : 8;
        Ka().setChecked(data.getRealtime());
        View view = this.mCalibrationView;
        CervicalVertebraViewModel cervicalVertebraViewModel = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationView");
            view = null;
        }
        view.setVisibility(i);
        View view2 = this.mFatigueDivider;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFatigueDivider");
            view2 = null;
        }
        view2.setVisibility(i);
        Ia().setVisibility(i);
        COUISwitch cOUISwitchHa = Ha();
        m33.Companion companion = m33.INSTANCE;
        cOUISwitchHa.setChecked(companion.a() ? data.getFatigueRemind() : false);
        View view3 = this.mCervicalSpineDivider;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineDivider");
            view3 = null;
        }
        view3.setVisibility(i);
        Ga().setVisibility(i);
        Fa().setChecked(companion.a() ? data.getCervicalSpineRemind() : false);
        if (data.getRealtime()) {
            CervicalVertebraViewModel cervicalVertebraViewModel2 = this.mCervicalVertebraeViewModel;
            if (cervicalVertebraViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
                cervicalVertebraViewModel2 = null;
            }
            if (cervicalVertebraViewModel2.A()) {
                CervicalVertebraViewModel cervicalVertebraViewModel3 = this.mCervicalVertebraeViewModel;
                if (cervicalVertebraViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
                    cervicalVertebraViewModel3 = null;
                }
                if (cervicalVertebraViewModel3.getMHandState() != null) {
                    CervicalVertebraViewModel cervicalVertebraViewModel4 = this.mCervicalVertebraeViewModel;
                    if (cervicalVertebraViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
                    } else {
                        cervicalVertebraViewModel = cervicalVertebraViewModel4;
                    }
                    if (cervicalVertebraViewModel.z() || isFinishing()) {
                        return;
                    }
                    db();
                }
            }
        }
    }

    public final void ab(@NotNull COUISwitch cOUISwitch) {
        Intrinsics.checkNotNullParameter(cOUISwitch, "<set-?>");
        this.mCervicalSpineRemind = cOUISwitch;
    }

    public final void bb(@NotNull COUISwitch cOUISwitch) {
        Intrinsics.checkNotNullParameter(cOUISwitch, "<set-?>");
        this.mFatigueRemind = cOUISwitch;
    }

    public final void cb(@NotNull COUISwitch cOUISwitch) {
        Intrinsics.checkNotNullParameter(cOUISwitch, "<set-?>");
        this.mRealTime = cOUISwitch;
    }

    public final AlertDialog db() {
        return new AlertDismissDialog.Builder(this).setTitle(R$string.cervical_vertebra_setting_open_title).setMessage(R$string.cervical_vertebra_setting_open_message).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.n33
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CervicalVertebraSettingsActivity.eb(this.i, dialogInterface);
            }
        }).setNegativeButton(R$string.cervical_vertebra_settings_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalVertebraSettingsActivity.fb(this.i, dialogInterface, i);
            }
        }).setPositiveButton(R$string.cervical_vertebra_calibration_start, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.u33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalVertebraSettingsActivity.gb(this.i, dialogInterface, i);
            }
        }).show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final AlertDialog hb() {
        return new AlertDismissDialog.Builder(this).setTitle(R$string.cervical_vertebra_settings_dialog_title).setMessage(R$string.cervical_vertebra_settings_dialog_content).setNegativeButton(R$string.cervical_vertebra_settings_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.r33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalVertebraSettingsActivity.ib(this.i, dialogInterface, i);
            }
        }).setPositiveButton(R$string.cervical_vertebra_settings_dialog_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalVertebraSettingsActivity.jb(this.i, dialogInterface, i);
            }
        }).show();
    }

    public final void kb(int type) throws Resources.NotFoundException {
        new AlertDismissDialog.Builder(this).setTitle(R$string.cervical_vertebra_notification_dialog_title).setMessage(type == 1 ? R$string.cervical_vertebra_notificaiton_dialog_message : R$string.cervical_vertebra_notificaiton_dialog_message1).setNegativeButton(R$string.cervical_vertebra_settings_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.p33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalVertebraSettingsActivity.lb(dialogInterface, i);
            }
        }).setPositiveButton(R$string.cervical_vertebra_notificaiton_dialog_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.q33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalVertebraSettingsActivity.mb(this.i, dialogInterface, i);
            }
        }).show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_cervical_vertebra_settings);
        View viewFindViewById = findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        cOUIToolbar.setTitle(getString(R$string.cervical_settings_title));
        initToolbar(cOUIToolbar, true);
        initView();
        Na();
        CervicalVertebraViewModel cervicalVertebraViewModel = (CervicalVertebraViewModel) ViewModelProviders.of(this).get(CervicalVertebraViewModel.class);
        this.mCervicalVertebraeViewModel = cervicalVertebraViewModel;
        CalibrationPrepareViewModel calibrationPrepareViewModel = null;
        if (cervicalVertebraViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel = null;
        }
        cervicalVertebraViewModel.v().observe(this, new a(Ja()));
        CervicalVertebraViewModel cervicalVertebraViewModel2 = this.mCervicalVertebraeViewModel;
        if (cervicalVertebraViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel2 = null;
        }
        cervicalVertebraViewModel2.C();
        CervicalVertebraViewModel cervicalVertebraViewModel3 = this.mCervicalVertebraeViewModel;
        if (cervicalVertebraViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel3 = null;
        }
        cervicalVertebraViewModel3.M().observe(this, new a(Ma()));
        CervicalVertebraViewModel cervicalVertebraViewModel4 = this.mCervicalVertebraeViewModel;
        if (cervicalVertebraViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalVertebraeViewModel");
            cervicalVertebraViewModel4 = null;
        }
        cervicalVertebraViewModel4.N(true);
        CalibrationPrepareViewModel calibrationPrepareViewModel2 = (CalibrationPrepareViewModel) ViewModelProviders.of(this).get(CalibrationPrepareViewModel.class);
        this.mCalibrationPrepareViewModel = calibrationPrepareViewModel2;
        if (calibrationPrepareViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationPrepareViewModel");
            calibrationPrepareViewModel2 = null;
        }
        calibrationPrepareViewModel2.o().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.x33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CervicalVertebraSettingsActivity.Wa(this.i, (CalibrationVoice) obj);
            }
        }));
        CalibrationPrepareViewModel calibrationPrepareViewModel3 = this.mCalibrationPrepareViewModel;
        if (calibrationPrepareViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationPrepareViewModel");
        } else {
            calibrationPrepareViewModel = calibrationPrepareViewModel3;
        }
        calibrationPrepareViewModel.onComplete();
    }

    public final void setMCervicalSpineRemindView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mCervicalSpineRemindView = view;
    }

    public final void setMFatigueRemindView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mFatigueRemindView = view;
    }

    public final void setMRealTimeView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mRealTimeView = view;
    }
}
