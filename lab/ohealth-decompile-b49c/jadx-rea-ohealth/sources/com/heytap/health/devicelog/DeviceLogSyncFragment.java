package com.heytap.health.devicelog;

import android.annotation.SuppressLint;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceLogSyncFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicViewToolbarFragment;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.w0h;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicelog/DeviceLogSyncFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicViewToolbarFragment;", "Lcom/heytap/health/devicelog/LogSyncViewModel;", "<init>", "()V", "Landroid/widget/LinearLayout;", "", "k0", "(Landroid/widget/LinearLayout;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceLogSyncFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceLogSyncFragment.kt\ncom/heytap/health/devicelog/DeviceLogSyncFragment\n+ 2 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,105:1\n41#2,3:106\n41#2,3:109\n*S KotlinDebug\n*F\n+ 1 DeviceLogSyncFragment.kt\ncom/heytap/health/devicelog/DeviceLogSyncFragment\n*L\n72#1:106,3\n79#1:109,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceLogSyncFragment extends BasicViewToolbarFragment<LogSyncViewModel> {
    public static final int k = BasicViewToolbarFragment.j;

    public static final Unit A0(DeviceLogSyncFragment deviceLogSyncFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(textView.getContext().getString(R$string.device_settings_log_uplod_desc));
        ViewDsl.M4(deviceLogSyncFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit B0(DeviceLogSyncFragment deviceLogSyncFragment, final COUIHorizontalProgressBar horizontalProgressBar) {
        Intrinsics.checkNotNullParameter(horizontalProgressBar, "$this$horizontalProgressBar");
        deviceLogSyncFragment.i0(deviceLogSyncFragment.h0().f0().e(), new Observer() { // from class: com.oplus.aiunit.vision.uy5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceLogSyncFragment.D0(horizontalProgressBar, ((Float) obj).floatValue());
            }
        });
        deviceLogSyncFragment.i0(deviceLogSyncFragment.h0().f0().c(), new Observer() { // from class: com.oplus.aiunit.vision.vy5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceLogSyncFragment.F0(horizontalProgressBar, ((Float) obj).floatValue());
            }
        });
        horizontalProgressBar.setMax(100);
        return Unit.INSTANCE;
    }

    public static final void D0(COUIHorizontalProgressBar cOUIHorizontalProgressBar, float f) {
        cOUIHorizontalProgressBar.setProgress((int) (f * 80));
    }

    public static final void F0(COUIHorizontalProgressBar cOUIHorizontalProgressBar, float f) {
        if (f > 0.0f) {
            cOUIHorizontalProgressBar.setProgress(((int) (f * 20)) + 80);
        }
    }

    public static final Unit u0(DeviceLogSyncFragment deviceLogSyncFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(textView.getContext().getString(R$string.device_settings_log_uploading));
        ViewDsl.F4(deviceLogSyncFragment, textView, null, 1, null);
        textView.setTextSize(20.0f);
        return Unit.INSTANCE;
    }

    public static final Unit w0(DeviceLogSyncFragment deviceLogSyncFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        ViewDsl.F4(deviceLogSyncFragment, textView, null, 1, null);
        textView.setTextSize(40.0f);
        textView.setIncludeFontPadding(false);
        deviceLogSyncFragment.i0(deviceLogSyncFragment.h0().f0().e(), new Observer() { // from class: com.oplus.aiunit.vision.wy5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceLogSyncFragment.x0(textView, ((Float) obj).floatValue());
            }
        });
        deviceLogSyncFragment.i0(deviceLogSyncFragment.h0().f0().c(), new Observer() { // from class: com.oplus.aiunit.vision.xy5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceLogSyncFragment.y0(textView, ((Float) obj).floatValue());
            }
        });
        return Unit.INSTANCE;
    }

    public static final void x0(TextView textView, float f) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f * 80)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        spannableStringBuilder.append((CharSequence) str);
        puj.c(spannableStringBuilder, 14, " %");
        textView.setText(new SpannedString(spannableStringBuilder));
    }

    public static final void y0(TextView textView, float f) {
        if (f > 0.0f) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(80 + (f * 20))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            spannableStringBuilder.append((CharSequence) str);
            puj.c(spannableStringBuilder, 14, " %");
            textView.setText(new SpannedString(spannableStringBuilder));
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicViewToolbarFragment
    @SuppressLint({"SetTextI18n"})
    public void k0(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        ViewDsl.o3(this, linearLayout, w0h.b(28.0f), 0, 2, null);
        textView(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.qy5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogSyncFragment.u0(this.i, (TextView) obj);
            }
        });
        textView(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.ry5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogSyncFragment.w0(this.i, (TextView) obj);
            }
        });
        textView(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.sy5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogSyncFragment.A0(this.i, (TextView) obj);
            }
        });
        ViewDsl.S8(this, linearLayout, 0, w0h.b(14.0f), 0, null, 13, null);
        horizontalProgressBar(linearLayout, -1, w0h.b(8.0f), new Function1() { // from class: com.oplus.aiunit.vision.ty5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogSyncFragment.B0(this.i, (COUIHorizontalProgressBar) obj);
            }
        });
    }
}
