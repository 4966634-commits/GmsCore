package com.heytap.health.devicelog.all;

import android.annotation.SuppressLint;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUICheckBoxPreference;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.all.DeviceLogsFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.UIState;
import com.oplus.aiunit.vision.w0h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0006*\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/devicelog/all/DeviceLogsFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/devicelog/all/LogsViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Landroid/widget/FrameLayout;", "p0", "(Landroid/widget/FrameLayout;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceLogsUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceLogsUI.kt\ncom/heytap/health/devicelog/all/DeviceLogsFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1878#2,3:56\n*S KotlinDebug\n*F\n+ 1 DeviceLogsUI.kt\ncom/heytap/health/devicelog/all/DeviceLogsFragment\n*L\n36#1:56,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceLogsFragment extends BasicPreferenceFragment<LogsViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    public static final Unit I0(DeviceLogsFragment deviceLogsFragment) {
        deviceLogsFragment.requireActivity().finish();
        return Unit.INSTANCE;
    }

    public static final Unit L0(final DeviceLogsFragment deviceLogsFragment, HCOUIPreferenceCategory category) {
        List<? extends String> listC;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(deviceLogsFragment.getString(R$string.device_settings_log_all_desc));
        UIState<List<? extends String>> value = deviceLogsFragment.q0().F().getValue();
        if (value != null && (listC = value.c()) != null) {
            int i = 0;
            for (Object obj : listC) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final String str = (String) obj;
                PrefDsl.R8(deviceLogsFragment, category, String.valueOf(i), false, new Function1() { // from class: com.oplus.aiunit.vision.dz5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DeviceLogsFragment.M0(str, deviceLogsFragment, (COUICheckBoxPreference) obj2);
                    }
                }, 2, null);
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit M0(final String str, final DeviceLogsFragment deviceLogsFragment, final COUICheckBoxPreference checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "$this$checkBox");
        checkBox.setPersistent(false);
        checkBox.setTitle(StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null));
        deviceLogsFragment.r0(deviceLogsFragment.q0().g0(), new Observer() { // from class: com.oplus.aiunit.vision.ez5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceLogsFragment.P0(checkBox, str, (List) obj);
            }
        });
        deviceLogsFragment.s4(checkBox, new Function1() { // from class: com.oplus.aiunit.vision.fz5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogsFragment.Q0(this.i, str, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void P0(COUICheckBoxPreference cOUICheckBoxPreference, String str, List list) {
        cOUICheckBoxPreference.setChecked(list.contains(str));
    }

    public static final Unit Q0(DeviceLogsFragment deviceLogsFragment, String str, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        deviceLogsFragment.q0().h0(str);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void p0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        ViewDsl.j2(this, frameLayout, new MutableLiveData(w0h.j(com.heytap.health.base.R$string.lib_base_dialog_confirm)), null, null, new Function0() { // from class: com.oplus.aiunit.vision.zy5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceLogsFragment.I0(this.i);
            }
        }, 6, null);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.bz5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogsFragment.L0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
