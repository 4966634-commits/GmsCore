package com.heytap.health.settings.watch.preferences;

import androidx.lifecycle.ViewModel;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yue;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class PreferenceViewModel extends ViewModel {
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    public yue p() {
        yue yueVar = new yue();
        yueVar.h(1);
        yueVar.k(ed7.c(R$string.settings_control_center));
        yueVar.g(ed7.c(R$string.settings_control_center_description));
        yueVar.j(false);
        return yueVar;
    }

    public yue r(String str) {
        return s(hnh.l().h("key_band_music_control/" + str, !((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.lve
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).I7());
            }
        })).booleanValue()));
    }

    public yue s(boolean z) {
        yue yueVar = new yue();
        yueVar.h(3);
        yueVar.k(ed7.c(com.heytap.health.band.R$string.band_settings_music_controller));
        yueVar.g(ed7.c(com.heytap.health.band.R$string.band_settings_music_controller_description));
        yueVar.j(true);
        yueVar.i(z);
        return yueVar;
    }

    public List<yue> t(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p());
        arrayList.add(u(str));
        arrayList.add(r(str));
        return arrayList;
    }

    public yue u(String str) {
        yue yueVar = new yue();
        yueVar.h(2);
        yueVar.k(ed7.c(R$string.settings_quick_center));
        yueVar.g(ed7.c(((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.kve
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).I7());
            }
        })).booleanValue() ? R$string.settings_quick_center_description1 : R$string.settings_quick_center_description));
        yueVar.j(false);
        return yueVar;
    }
}
