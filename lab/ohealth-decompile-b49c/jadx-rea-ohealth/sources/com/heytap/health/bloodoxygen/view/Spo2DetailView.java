package com.heytap.health.bloodoxygen.view;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.R$string;
import com.heytap.health.bloodoxygen.view.Spo2DetailView;
import com.oplus.aiunit.vision.c3d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%Ri\u00104\u001aI\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\t¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110,¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u000e\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00109\u001a\n 6*\u0004\u0018\u000105058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/heytap/health/bloodoxygen/view/Spo2DetailView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "detailData", "", "setDeatilData", "(Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;)V", "e", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/LinearLayout;", "rootView", "Landroid/widget/TextView;", "j", "Lkotlin/Lazy;", "getTvLabel", "()Landroid/widget/TextView;", "tvLabel", "k", "getTvValue", "tvValue", "Landroid/widget/ImageView;", CmcdData.STREAM_TYPE_LIVE, "getIvIconGo", "()Landroid/widget/ImageView;", "ivIconGo", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "Lkotlin/Function3;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "v", "value", "", "time", "n", "Lkotlin/jvm/functions/Function3;", "getClickCallBack", "()Lkotlin/jvm/functions/Function3;", "setClickCallBack", "(Lkotlin/jvm/functions/Function3;)V", "clickCallBack", "", "kotlin.jvm.PlatformType", "getTimeStr", "()Ljava/lang/CharSequence;", "timeStr", "getSp2Value", "()Ljava/lang/String;", "sp2Value", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Spo2DetailView extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public LinearLayout rootView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvLabel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvValue;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivIconGo;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public BloodOxygenSaturation detailData;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function3<? super View, ? super Integer, ? super String, Unit> clickCallBack;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2DetailView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tvLabel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.h(this.i);
            }
        });
        this.tvValue = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.i(this.i);
            }
        });
        this.ivIconGo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.iwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.g(this.i);
            }
        });
        e(context, null);
    }

    public static final void f(Spo2DetailView spo2DetailView, View view) {
        Function3<? super View, ? super Integer, ? super String, Unit> function3;
        if (spo2DetailView.detailData == null || (function3 = spo2DetailView.clickCallBack) == null) {
            return;
        }
        Intrinsics.checkNotNull(view);
        BloodOxygenSaturation bloodOxygenSaturation = spo2DetailView.detailData;
        function3.invoke(view, Integer.valueOf(bloodOxygenSaturation != null ? bloodOxygenSaturation.getBloodOxygenSaturationValue() : 0), spo2DetailView.getTimeStr().toString());
    }

    public static final ImageView g(Spo2DetailView spo2DetailView) {
        return (ImageView) spo2DetailView.findViewById(R$id.iv_go);
    }

    private final ImageView getIvIconGo() {
        Object value = this.ivIconGo.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final String getSp2Value() {
        BloodOxygenSaturation bloodOxygenSaturation = this.detailData;
        String strF = bloodOxygenSaturation != null ? c3d.f(bloodOxygenSaturation.getBloodOxygenSaturationValue()) : null;
        return strF == null ? "" : strF;
    }

    private final CharSequence getTimeStr() {
        BloodOxygenSaturation bloodOxygenSaturation = this.detailData;
        return DateFormat.format("HH:mm", bloodOxygenSaturation != null ? bloodOxygenSaturation.getDataCreatedTimestamp() : 0L);
    }

    private final TextView getTvLabel() {
        Object value = this.tvLabel.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvValue() {
        Object value = this.tvValue.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public static final TextView h(Spo2DetailView spo2DetailView) {
        return (TextView) spo2DetailView.findViewById(R$id.tv_time_range);
    }

    public static final TextView i(Spo2DetailView spo2DetailView) {
        return (TextView) spo2DetailView.findViewById(R$id.tv_warning_value);
    }

    public final void e(Context context, AttributeSet attrs) {
        View.inflate(context, R$layout.health_spo2_detail_view, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.rootView);
        this.rootView = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jwj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Spo2DetailView.f(this.i, view);
                }
            });
        }
    }

    @Nullable
    public final Function3<View, Integer, String, Unit> getClickCallBack() {
        return this.clickCallBack;
    }

    public final void setClickCallBack(@Nullable Function3<? super View, ? super Integer, ? super String, Unit> function3) {
        this.clickCallBack = function3;
    }

    public final void setDeatilData(@Nullable BloodOxygenSaturation detailData) {
        this.detailData = detailData;
        if (detailData == null) {
            getTvLabel().setText(R$string.health_blood_oxygen_no_record);
            getTvValue().setText("");
            getIvIconGo().setVisibility(8);
            return;
        }
        getTvLabel().setText(R$string.health_blood_oxygen_detail_last);
        TextView tvValue = getTvValue();
        CharSequence timeStr = getTimeStr();
        tvValue.setText(((Object) timeStr) + " | " + getSp2Value());
        getIvIconGo().setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2DetailView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tvLabel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.h(this.i);
            }
        });
        this.tvValue = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.i(this.i);
            }
        });
        this.ivIconGo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.iwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.g(this.i);
            }
        });
        e(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2DetailView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tvLabel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.h(this.i);
            }
        });
        this.tvValue = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.i(this.i);
            }
        });
        this.ivIconGo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.iwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2DetailView.g(this.i);
            }
        });
        e(context, attributeSet);
    }
}
