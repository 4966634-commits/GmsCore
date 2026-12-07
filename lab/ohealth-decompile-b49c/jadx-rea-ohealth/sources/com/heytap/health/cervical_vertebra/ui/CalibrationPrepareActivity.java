package com.heytap.health.cervical_vertebra.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoice;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoiceItem;
import com.heytap.health.cervical_vertebra.ui.CalibrationPrepareActivity;
import com.heytap.health.cervical_vertebra.viewmodel.CalibrationPrepareViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.nk8;
import java.io.File;
import java.util.Arrays;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervical_vertebra/CalibrationPrepareActivity")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalibrationPrepareActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "qa", "()Z", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "mHandsetStateViewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationPrepareViewModel;", "j", "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationPrepareViewModel;", "mCalibrationPrepareViewModel", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "k", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "mCalibrationVoice", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CalibrationPrepareActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public HandsetStateViewModel mHandsetStateViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    public CalibrationPrepareViewModel mCalibrationPrepareViewModel;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public CalibrationVoice mCalibrationVoice;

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

    public static final void ra(CalibrationPrepareActivity calibrationPrepareActivity, View view) {
        l33.INSTANCE.b("mCalibration: " + nk8.g(calibrationPrepareActivity.mCalibrationVoice));
        HandsetStateViewModel handsetStateViewModel = calibrationPrepareActivity.mHandsetStateViewModel;
        if (handsetStateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandsetStateViewModel");
            handsetStateViewModel = null;
        }
        if (handsetStateViewModel.s(true)) {
            if (!calibrationPrepareActivity.qa()) {
                iin.e(calibrationPrepareActivity.getString(R$string.health_cervical_vertebra_download_video_toast));
                return;
            }
            Intent intent = new Intent(calibrationPrepareActivity, (Class<?>) CalibrationDetectActivity.class);
            intent.putExtra("calibration_voice", calibrationPrepareActivity.mCalibrationVoice);
            calibrationPrepareActivity.startActivity(intent);
        }
    }

    public static final Unit sa(CalibrationPrepareActivity calibrationPrepareActivity, CalibrationVoice calibrationVoice) {
        calibrationPrepareActivity.mCalibrationVoice = calibrationVoice;
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"AutoDispose"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_calibration_prepare);
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        cOUIToolbar.setTitle("");
        initToolbar(cOUIToolbar, true);
        View viewFindViewById2 = findViewById(com.heytap.health.cervical_vertebra.R$id.calibration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setText(getString(R$string.health_cs_menu_angle_adjustment));
        View viewFindViewById3 = findViewById(com.heytap.health.cervical_vertebra.R$id.calibration_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s\n%s", Arrays.copyOf(new Object[]{getString(R$string.calibration_prepare_tip1), getString(R$string.calibration_prepare_tip2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((TextView) viewFindViewById3).setText(str);
        ((COUIButton) findViewById(com.heytap.health.cervical_vertebra.R$id.calibration_prepare)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalibrationPrepareActivity.ra(this.i, view);
            }
        });
        HandsetStateViewModel handsetStateViewModel = (HandsetStateViewModel) ViewModelProviders.of(this).get(HandsetStateViewModel.class);
        this.mHandsetStateViewModel = handsetStateViewModel;
        CalibrationPrepareViewModel calibrationPrepareViewModel = null;
        if (handsetStateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandsetStateViewModel");
            handsetStateViewModel = null;
        }
        handsetStateViewModel.C();
        CalibrationPrepareViewModel calibrationPrepareViewModel2 = (CalibrationPrepareViewModel) ViewModelProviders.of(this).get(CalibrationPrepareViewModel.class);
        this.mCalibrationPrepareViewModel = calibrationPrepareViewModel2;
        if (calibrationPrepareViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationPrepareViewModel");
        } else {
            calibrationPrepareViewModel = calibrationPrepareViewModel2;
        }
        calibrationPrepareViewModel.o().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.nn2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CalibrationPrepareActivity.sa(this.i, (CalibrationVoice) obj);
            }
        }));
    }

    public final boolean qa() {
        CalibrationVoiceItem prepare;
        String url;
        CalibrationVoice calibrationVoice = this.mCalibrationVoice;
        if (calibrationVoice == null || (prepare = calibrationVoice.getPrepare()) == null || (url = prepare.getUrl()) == null) {
            return false;
        }
        String strSubstringAfterLast = StringsKt.substringAfterLast(url, "/", "");
        if (strSubstringAfterLast.length() == 0) {
            return false;
        }
        return new File(d43.a.e(), strSubstringAfterLast).exists();
    }
}
