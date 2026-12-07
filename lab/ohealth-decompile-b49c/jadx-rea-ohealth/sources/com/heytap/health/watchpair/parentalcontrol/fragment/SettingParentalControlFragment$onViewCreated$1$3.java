package com.heytap.health.watchpair.parentalcontrol.fragment;

import android.content.res.Resources;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$onViewCreated$1$3;
import com.oplus.aiunit.vision.ResultWrapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watchpair/parentalcontrol/fragment/SettingParentalControlFragment$onViewCreated$1$3", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SettingParentalControlFragment$onViewCreated$1$3 implements COUISwitch.d {
    public final /* synthetic */ COUISwitchLoadingPreference a;
    public final /* synthetic */ SettingParentalControlFragment b;
    public final /* synthetic */ ResultWrapper<Boolean> c;

    public SettingParentalControlFragment$onViewCreated$1$3(COUISwitchLoadingPreference cOUISwitchLoadingPreference, SettingParentalControlFragment settingParentalControlFragment, ResultWrapper<Boolean> resultWrapper) {
        this.a = cOUISwitchLoadingPreference;
        this.b = settingParentalControlFragment;
        this.c = resultWrapper;
    }

    public static final Unit d(COUISwitchLoadingPreference cOUISwitchLoadingPreference, boolean z, SettingParentalControlFragment settingParentalControlFragment, ResultWrapper resultWrapper, boolean z2) {
        if (z2) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(settingParentalControlFragment.n0()), Dispatchers.getIO(), null, new SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1(settingParentalControlFragment, z, cOUISwitchLoadingPreference, resultWrapper, null), 2, null);
        } else {
            cOUISwitchLoadingPreference.j();
            cOUISwitchLoadingPreference.setChecked(!z);
        }
        return Unit.INSTANCE;
    }

    @Override // com.coui.appcompat.couiswitch.COUISwitch.d
    public void a() throws Resources.NotFoundException {
        final boolean z = !this.a.isChecked();
        final SettingParentalControlFragment settingParentalControlFragment = this.b;
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.a;
        final ResultWrapper<Boolean> resultWrapper = this.c;
        settingParentalControlFragment.y0(z, new Function1() { // from class: com.oplus.aiunit.vision.o7i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingParentalControlFragment$onViewCreated$1$3.d(cOUISwitchLoadingPreference, z, settingParentalControlFragment, resultWrapper, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.coui.appcompat.couiswitch.COUISwitch.d
    public void b() {
    }
}
