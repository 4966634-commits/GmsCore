package com.heytap.health.devicelog.nocloud;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.nocloud.DeviceLogsFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.UIState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicelog/nocloud/DeviceLogsFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/devicelog/nocloud/LogsGetViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceLogsGetUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceLogsGetUI.kt\ncom/heytap/health/devicelog/nocloud/DeviceLogsFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1878#2,3:67\n*S KotlinDebug\n*F\n+ 1 DeviceLogsGetUI.kt\ncom/heytap/health/devicelog/nocloud/DeviceLogsFragment\n*L\n54#1:67,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceLogsFragment extends BasicPreferenceFragment<LogsGetViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    public static final Unit G0(final DeviceLogsFragment deviceLogsFragment, HCOUIPreferenceCategory category) {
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
                PrefDsl.w6(deviceLogsFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.az5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DeviceLogsFragment.H0(str, deviceLogsFragment, (HCOUIPreference) obj2);
                    }
                }, 3, null);
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit H0(final String str, final DeviceLogsFragment deviceLogsFragment, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setPersistent(false);
        text.setTitle(StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null));
        deviceLogsFragment.m7(text, new Function1() { // from class: com.oplus.aiunit.vision.cz5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogsFragment.I0(this.i, str, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit I0(DeviceLogsFragment deviceLogsFragment, String str, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        deviceLogsFragment.q0().g0(str);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.yy5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogsFragment.G0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
