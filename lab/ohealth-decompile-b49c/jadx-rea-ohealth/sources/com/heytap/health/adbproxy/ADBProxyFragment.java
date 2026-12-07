package com.heytap.health.adbproxy;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.preference.PreferenceScreen;
import com.heytap.health.adbproxy.ADBProxyFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/adbproxy/ADBProxyFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/adbproxy/ADBProxyViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ADBProxyFragment extends BasicPreferenceFragment<ADBProxyViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    public static final Unit P0(final ADBProxyFragment aDBProxyFragment, final HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.r3(aDBProxyFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ADBProxyFragment.Q0(this.i, (HCOUISwitchPreference) obj);
            }
        }, 3, null);
        PrefDsl.N6(aDBProxyFragment, category, 0, false, new Function1() { // from class: com.oplus.aiunit.vision.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ADBProxyFragment.T0(category, aDBProxyFragment, (ViewGroup) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q0(final ADBProxyFragment aDBProxyFragment, final HCOUISwitchPreference hCOUISwitchPreference) {
        Intrinsics.checkNotNullParameter(hCOUISwitchPreference, "$this$switch");
        hCOUISwitchPreference.setPersistent(false);
        hCOUISwitchPreference.setTitle("ADB代理服务");
        aDBProxyFragment.r0(ADBProxyService.INSTANCE.a(), new Observer() { // from class: com.oplus.aiunit.vision.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ADBProxyFragment.R0(hCOUISwitchPreference, ((Boolean) obj).booleanValue());
            }
        });
        aDBProxyFragment.s4(hCOUISwitchPreference, new Function1() { // from class: com.oplus.aiunit.vision.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ADBProxyFragment.S0(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void R0(HCOUISwitchPreference hCOUISwitchPreference, boolean z) {
        hCOUISwitchPreference.setChecked(z);
    }

    public static final Unit S0(ADBProxyFragment aDBProxyFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Boolean.parseBoolean(it.toString())) {
            aDBProxyFragment.q0().c0();
        } else {
            aDBProxyFragment.q0().d0();
        }
        return Unit.INSTANCE;
    }

    public static final Unit T0(HCOUIPreferenceCategory hCOUIPreferenceCategory, final ADBProxyFragment aDBProxyFragment, ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        hCOUIPreferenceCategory.setKey("adb_proxy_status");
        hCOUIPreferenceCategory.setVisible(true);
        aDBProxyFragment.textView(layout, new Function1() { // from class: com.oplus.aiunit.vision.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ADBProxyFragment.U0((TextView) obj);
            }
        });
        aDBProxyFragment.textView(layout, new Function1() { // from class: com.oplus.aiunit.vision.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ADBProxyFragment.V0(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit U0(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText("ADB代理服务已开启，代理端口为：8765");
        return Unit.INSTANCE;
    }

    public static final Unit V0(ADBProxyFragment aDBProxyFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        aDBProxyFragment.r0(ADBProxyService.INSTANCE.b(), new Observer() { // from class: com.oplus.aiunit.vision.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ADBProxyFragment.W0(textView, (String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void W0(TextView textView, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        textView.setText(it);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ADBProxyFragment.P0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
