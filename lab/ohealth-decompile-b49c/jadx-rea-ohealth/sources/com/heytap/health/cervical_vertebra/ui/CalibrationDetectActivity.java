package com.heytap.health.cervical_vertebra.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$raw;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoice;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoiceItem;
import com.heytap.health.cervical_vertebra.ui.CalibrationDetectActivity;
import com.heytap.health.cervical_vertebra.viewmodel.CalibrationDetectViewModel;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.hqo;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jqo;
import com.oplus.aiunit.vision.pqc;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalibrationDetectActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onPause", "onDestroy", "", "errCode", "Ba", "(Ljava/lang/Integer;)V", "", "fileName", "za", "(Ljava/lang/String;)V", "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel;", "mCalibrationDetectViewModel", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "mCalibrationDetectObserver", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "k", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "mCalibrationVoice", "Lcom/oplus/aiunit/vision/hqo;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "ua", "()Lcom/oplus/aiunit/vision/hqo;", "mVoicePlayer", "Lcom/oplus/aiunit/vision/jqo;", CmcdData.OBJECT_TYPE_MANIFEST, "va", "()Lcom/oplus/aiunit/vision/jqo;", "mutePlayer", "", "n", "Z", "isStartCalibration", "o", "isPause", "Lcom/coui/appcompat/toolbar/COUIToolbar;", TtmlNode.TAG_P, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "Ljava/lang/Runnable;", "q", "Ljava/lang/Runnable;", "startCalibrationRunnable", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalibrationDetectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalibrationDetectActivity.kt\ncom/heytap/health/cervical_vertebra/ui/CalibrationDetectActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes8.dex */
public final class CalibrationDetectActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public CalibrationDetectViewModel mCalibrationDetectViewModel;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public CalibrationVoice mCalibrationVoice;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isStartCalibration;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean isPause;

    /* renamed from: p, reason: from kotlin metadata */
    public COUIToolbar toolbar;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> mCalibrationDetectObserver = new CalibrationDetectActivity$mCalibrationDetectObserver$1(this);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mVoicePlayer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.in2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalibrationDetectActivity.wa();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mutePlayer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jn2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalibrationDetectActivity.xa(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Runnable startCalibrationRunnable = new Runnable() { // from class: com.oplus.aiunit.vision.kn2
        @Override // java.lang.Runnable
        public final void run() {
            CalibrationDetectActivity.Aa(this.i);
        }
    };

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

    public static final void Aa(CalibrationDetectActivity calibrationDetectActivity) {
        if (calibrationDetectActivity.isFinishing() || calibrationDetectActivity.isDestroyed()) {
            return;
        }
        calibrationDetectActivity.isStartCalibration = true;
        CalibrationDetectViewModel calibrationDetectViewModel = calibrationDetectActivity.mCalibrationDetectViewModel;
        if (calibrationDetectViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationDetectViewModel");
            calibrationDetectViewModel = null;
        }
        calibrationDetectViewModel.L();
    }

    public static final void Ca(CalibrationDetectActivity calibrationDetectActivity, Integer num) {
        int intExtra = calibrationDetectActivity.getIntent().getIntExtra("pageFrom", 1);
        Intent intent = new Intent(calibrationDetectActivity, (Class<?>) CalibrationResultActivity.class);
        intent.putExtra("isSuccess", num != null && num.intValue() == 1);
        intent.putExtra("calibration_voice", calibrationDetectActivity.mCalibrationVoice);
        intent.putExtra("pageFrom", intExtra);
        intent.putExtra("errCode", num);
        calibrationDetectActivity.startActivity(intent);
        calibrationDetectActivity.finish();
    }

    public static final hqo wa() {
        return new hqo();
    }

    public static final jqo xa(CalibrationDetectActivity calibrationDetectActivity) {
        return new jqo(calibrationDetectActivity);
    }

    public static final void ya(CalibrationDetectActivity calibrationDetectActivity, String str, LottieAnimationView lottieAnimationView) {
        calibrationDetectActivity.za(str);
        lottieAnimationView.v();
        calibrationDetectActivity.va().e(calibrationDetectActivity, R$raw.cervical_mute, 10);
    }

    public final void Ba(final Integer errCode) throws IllegalStateException {
        ua().m();
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ln2
            @Override // java.lang.Runnable
            public final void run() {
                CalibrationDetectActivity.Ca(this.i, errCode);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        final String strSubstring;
        CalibrationVoiceItem prepare;
        String url;
        CalibrationVoiceItem prepare2;
        String url2;
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_calibration_detect);
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.toolbar = cOUIToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar = null;
        }
        int i = R$string.health_cs_menu_angle_adjustment;
        cOUIToolbar.setTitle(getString(i));
        COUIToolbar cOUIToolbar3 = this.toolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar3 = null;
        }
        initToolbar(this, cOUIToolbar3, true);
        View viewFindViewById2 = findViewById(com.heytap.health.cervical_vertebra.R$id.calibration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setText(getString(i));
        View viewFindViewById3 = findViewById(com.heytap.health.cervical_vertebra.R$id.calibration_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        textView.setText(getString(R$string.calibrating_desc));
        textView.setGravity(1);
        CalibrationDetectViewModel calibrationDetectViewModel = (CalibrationDetectViewModel) ViewModelProviders.of(this).get(CalibrationDetectViewModel.class);
        this.mCalibrationDetectViewModel = calibrationDetectViewModel;
        if (calibrationDetectViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalibrationDetectViewModel");
            calibrationDetectViewModel = null;
        }
        calibrationDetectViewModel.K().observe(this, new a(this.mCalibrationDetectObserver));
        Serializable serializableExtra = getIntent().getSerializableExtra("calibration_voice");
        if (serializableExtra != null) {
            this.mCalibrationVoice = (CalibrationVoice) serializableExtra;
        }
        CalibrationVoice calibrationVoice = this.mCalibrationVoice;
        if (calibrationVoice == null || (prepare = calibrationVoice.getPrepare()) == null || (url = prepare.getUrl()) == null) {
            strSubstring = null;
        } else {
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) url, "/", 0, false, 6, (Object) null);
            CalibrationVoice calibrationVoice2 = this.mCalibrationVoice;
            if (calibrationVoice2 != null && (prepare2 = calibrationVoice2.getPrepare()) != null && (url2 = prepare2.getUrl()) != null) {
                strSubstring = url2.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
        }
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(com.heytap.health.cervical_vertebra.R$id.error_loading_progress);
        lottieAnimationView.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.hn2
            @Override // java.lang.Runnable
            public final void run() {
                CalibrationDetectActivity.ya(this.i, strSubstring, lottieAnimationView);
            }
        }, 700L);
        COUIToolbar cOUIToolbar4 = this.toolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar4;
        }
        cOUIToolbar2.postDelayed(this.startCalibrationRunnable, 4000L);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        ua().p();
        super.onDestroy();
        COUIToolbar cOUIToolbar = this.toolbar;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.removeCallbacks(this.startCalibrationRunnable);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        super.onPause();
        this.isPause = true;
        CalibrationDetectViewModel calibrationDetectViewModel = null;
        if (this.isStartCalibration) {
            CalibrationDetectViewModel calibrationDetectViewModel2 = this.mCalibrationDetectViewModel;
            if (calibrationDetectViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCalibrationDetectViewModel");
            } else {
                calibrationDetectViewModel = calibrationDetectViewModel2;
            }
            calibrationDetectViewModel.N();
            this.isStartCalibration = false;
        } else {
            COUIToolbar cOUIToolbar = this.toolbar;
            if (cOUIToolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                cOUIToolbar = null;
            }
            Handler handler = cOUIToolbar.getHandler();
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        }
        ua().m();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        super.onResume();
        pqc.d().c("moduleid", -1);
        if (this.isPause) {
            Ba(-2);
        }
    }

    public final hqo ua() {
        return (hqo) this.mVoicePlayer.getValue();
    }

    public final jqo va() {
        return (jqo) this.mutePlayer.getValue();
    }

    public final void za(String fileName) {
        d43 d43Var = d43.a;
        if (!new File(d43Var.e() + fileName).exists()) {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_download_fail_retry));
        }
        ua().n(d43Var.e(), fileName);
    }
}
