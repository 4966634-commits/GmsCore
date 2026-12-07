package com.heytap.health.cervical_vertebra.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$drawable;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoice;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoiceItem;
import com.heytap.health.cervical_vertebra.bean.SettingsRequest;
import com.heytap.health.cervical_vertebra.ui.CalibrationResultActivity;
import com.heytap.health.cervical_vertebra.viewmodel.CervicalVertebraViewModel;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.c43;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.jqo;
import com.oplus.aiunit.vision.l33;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalibrationResultActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "fileName", "", "Ea", "(Ljava/lang/String;)V", "", "Ca", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "ta", "ya", "va", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "Aa", "()Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "mResultTitle", "j", "mResultDesc", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "mResultImg", "Landroid/widget/Button;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/Button;", "mResultConfirm", "Lcom/oplus/aiunit/vision/jqo;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "Ba", "()Lcom/oplus/aiunit/vision/jqo;", "mVoicePlayer", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalibrationResultActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalibrationResultActivity.kt\ncom/heytap/health/cervical_vertebra/ui/CalibrationResultActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
/* loaded from: classes8.dex */
public final class CalibrationResultActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public TextView mResultTitle;

    /* renamed from: j, reason: from kotlin metadata */
    public TextView mResultDesc;

    /* renamed from: k, reason: from kotlin metadata */
    public ImageView mResultImg;

    /* renamed from: l, reason: from kotlin metadata */
    public Button mResultConfirm;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mVoicePlayer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.on2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalibrationResultActivity.Da(this.i);
        }
    });

    private final int Ca() {
        return getIntent().getIntExtra("pageFrom", 1);
    }

    public static final jqo Da(CalibrationResultActivity calibrationResultActivity) {
        return new jqo(calibrationResultActivity);
    }

    private final void Ea(String fileName) {
        Ba().c(d43.a.e(), fileName);
    }

    public static final void ua(boolean z, CalibrationResultActivity calibrationResultActivity, View view) {
        if (z) {
            bt.j().g(CalibrationPrepareActivity.class);
        } else {
            Intent intent = new Intent(calibrationResultActivity, (Class<?>) CalibrationDetectActivity.class);
            intent.putExtra("calibration_voice", calibrationResultActivity.Aa());
            calibrationResultActivity.startActivity(intent);
        }
        calibrationResultActivity.finish();
    }

    public static final void wa(CalibrationResultActivity calibrationResultActivity) {
        calibrationResultActivity.finish();
    }

    public static final void xa(CalibrationResultActivity calibrationResultActivity, View view) {
        Intent intent = new Intent(calibrationResultActivity, (Class<?>) CalibrationDetectActivity.class);
        intent.putExtra("pageFrom", 3);
        intent.putExtra("calibration_voice", calibrationResultActivity.Aa());
        calibrationResultActivity.startActivity(intent);
        calibrationResultActivity.finish();
    }

    public static final void za(CalibrationResultActivity calibrationResultActivity, View view) {
        calibrationResultActivity.finish();
    }

    public final CalibrationVoice Aa() {
        Serializable serializableExtra = getIntent().getSerializableExtra("calibration_voice");
        if (serializableExtra != null) {
            return (CalibrationVoice) serializableExtra;
        }
        return null;
    }

    public final jqo Ba() {
        return (jqo) this.mVoicePlayer.getValue();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_calibration_result);
        View viewFindViewById = findViewById(R$id.calibration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mResultTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.calibration_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.mResultDesc = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
            textView = null;
        }
        textView.setGravity(17);
        View viewFindViewById3 = findViewById(R$id.calibration_result);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mResultImg = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.calibration_result_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mResultConfirm = (Button) viewFindViewById4;
        View viewFindViewById5 = findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById5;
        int iCa = Ca();
        if (iCa == 1) {
            cOUIToolbar.setTitle(getString(R$string.health_cs_menu_angle_adjustment));
            ta();
        } else if (iCa == 2) {
            cOUIToolbar.setTitle("");
            ya();
        } else if (iCa != 3) {
            l33.INSTANCE.b("undefine page from " + Ca());
            finish();
        } else {
            cOUIToolbar.setTitle(getString(R$string.health_cs_menu_angle_adjustment));
            va();
        }
        initToolbar(cOUIToolbar, true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Ba().f();
        super.onDestroy();
    }

    public final void ta() {
        CalibrationVoiceItem fail;
        CalibrationVoiceItem success;
        final boolean booleanExtra = getIntent().getBooleanExtra("isSuccess", false);
        Button button = null;
        if (booleanExtra) {
            TextView textView = this.mResultTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultTitle");
                textView = null;
            }
            textView.setText(getString(R$string.calibration_success));
            TextView textView2 = this.mResultDesc;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
                textView2 = null;
            }
            textView2.setVisibility(8);
            ImageView imageView = this.mResultImg;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultImg");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_calibration_success);
            Button button2 = this.mResultConfirm;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
                button2 = null;
            }
            button2.setText(getString(R$string.calibration_success_confirm));
            c43 c43Var = c43.a;
            CalibrationVoice calibrationVoiceAa = Aa();
            String strB = c43Var.b((calibrationVoiceAa == null || (success = calibrationVoiceAa.getSuccess()) == null) ? null : success.getUrl());
            if (strB != null) {
                Ea(strB);
            }
        } else {
            TextView textView3 = this.mResultTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultTitle");
                textView3 = null;
            }
            textView3.setText(getString(R$string.calibration_fail));
            int intExtra = getIntent().getIntExtra("errCode", -1);
            ImageView imageView2 = this.mResultImg;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultImg");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_calibration_fail);
            l33.INSTANCE.b("calibration fail,error code: " + intExtra);
            if (intExtra == 8 || intExtra == 9) {
                TextView textView4 = this.mResultDesc;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
                    textView4 = null;
                }
                textView4.setText(getString(R$string.calibration_fail_tip1));
            } else {
                TextView textView5 = this.mResultDesc;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
                    textView5 = null;
                }
                textView5.setText(getString(R$string.calibration_fail_tip));
            }
            Button button3 = this.mResultConfirm;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
                button3 = null;
            }
            button3.setText(getString(R$string.calibration_fail_retry));
            c43 c43Var2 = c43.a;
            CalibrationVoice calibrationVoiceAa2 = Aa();
            String strB2 = c43Var2.b((calibrationVoiceAa2 == null || (fail = calibrationVoiceAa2.getFail()) == null) ? null : fail.getUrl());
            if (strB2 != null) {
                Ea(strB2);
            }
        }
        Button button4 = this.mResultConfirm;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
        } else {
            button = button4;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalibrationResultActivity.ua(booleanExtra, this, view);
            }
        });
    }

    public final void va() {
        CalibrationVoiceItem fail;
        CalibrationVoiceItem success;
        String url = null;
        ImageView imageView = null;
        url = null;
        if (getIntent().getBooleanExtra("isSuccess", false)) {
            TextView textView = this.mResultTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultTitle");
                textView = null;
            }
            textView.setText(getString(R$string.calibration_success));
            TextView textView2 = this.mResultDesc;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
                textView2 = null;
            }
            textView2.setVisibility(8);
            ImageView imageView2 = this.mResultImg;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultImg");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_calibration_success);
            Button button = this.mResultConfirm;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
                button = null;
            }
            button.setVisibility(8);
            ((CervicalVertebraViewModel) ViewModelProviders.of(this).get(CervicalVertebraViewModel.class)).O(new SettingsRequest(1, true));
            c43 c43Var = c43.a;
            CalibrationVoice calibrationVoiceAa = Aa();
            String strB = c43Var.b((calibrationVoiceAa == null || (success = calibrationVoiceAa.getSuccess()) == null) ? null : success.getUrl());
            if (strB != null) {
                Ea(strB);
            }
            ImageView imageView3 = this.mResultImg;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultImg");
            } else {
                imageView = imageView3;
            }
            imageView.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.qn2
                @Override // java.lang.Runnable
                public final void run() {
                    CalibrationResultActivity.wa(this.i);
                }
            }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            return;
        }
        TextView textView3 = this.mResultTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultTitle");
            textView3 = null;
        }
        textView3.setText(getString(R$string.calibration_fail));
        int intExtra = getIntent().getIntExtra("errCode", -1);
        ImageView imageView4 = this.mResultImg;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultImg");
            imageView4 = null;
        }
        imageView4.setImageResource(R$drawable.ic_calibration_fail);
        l33.INSTANCE.b("calibration fail,error code: " + intExtra);
        if (intExtra == 8 || intExtra == 9) {
            TextView textView4 = this.mResultDesc;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
                textView4 = null;
            }
            textView4.setText(getString(R$string.calibration_fail_tip1));
        } else {
            TextView textView5 = this.mResultDesc;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
                textView5 = null;
            }
            textView5.setText(getString(R$string.calibration_fail_tip));
        }
        Button button2 = this.mResultConfirm;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
            button2 = null;
        }
        button2.setText(getString(R$string.calibration_fail_retry));
        Button button3 = this.mResultConfirm;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalibrationResultActivity.xa(this.i, view);
            }
        });
        c43 c43Var2 = c43.a;
        CalibrationVoice calibrationVoiceAa2 = Aa();
        if (calibrationVoiceAa2 != null && (fail = calibrationVoiceAa2.getFail()) != null) {
            url = fail.getUrl();
        }
        String strB2 = c43Var2.b(url);
        if (strB2 != null) {
            Ea(strB2);
        }
    }

    public final void ya() {
        TextView textView = this.mResultTitle;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultTitle");
            textView = null;
        }
        textView.setText(getString(R$string.cervical_spine_result_title));
        ImageView imageView = this.mResultImg;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultImg");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_calibration_success);
        TextView textView2 = this.mResultDesc;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultDesc");
            textView2 = null;
        }
        textView2.setVisibility(8);
        Button button2 = this.mResultConfirm;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
            button2 = null;
        }
        button2.setText(getString(R$string.calibration_success_confirm));
        Button button3 = this.mResultConfirm;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mResultConfirm");
        } else {
            button = button3;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalibrationResultActivity.za(this.i, view);
            }
        });
    }
}
