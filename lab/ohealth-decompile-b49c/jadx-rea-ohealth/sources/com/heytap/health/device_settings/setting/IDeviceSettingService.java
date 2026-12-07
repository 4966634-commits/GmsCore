package com.heytap.health.device_settings.setting;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.oplus.aiunit.vision.ci3;
import kotlin.Pair;

/* loaded from: classes10.dex */
public interface IDeviceSettingService extends IProvider {
    void A2();

    void B2(ci3<Boolean> ci3Var);

    void C(String str, ci3<Integer> ci3Var);

    void L(Boolean bool, ci3<Boolean> ci3Var);

    void N3(int i, int i2, int i3, ci3<Pair<Integer, String>> ci3Var);

    void O(String str, Boolean bool, ci3<Boolean> ci3Var);

    void Q3(String str, boolean z, ci3<Boolean> ci3Var);

    void R2(int i, int i2, ci3<Boolean> ci3Var);

    void W1(ci3<EcgActiveStateBean> ci3Var);

    void Y();

    void Z(String str, ci3<Boolean> ci3Var);

    boolean b();

    boolean c();

    void d0();

    void f3(String str, ci3<Boolean> ci3Var);

    void g2(Context context);

    void j3(int i, int i2);

    void k(int i, ci3<Boolean> ci3Var);

    void k2(Context context, String str);

    void t1(Context context, String str);

    void u2(ci3<Boolean> ci3Var);

    void x(String str, ci3<Boolean> ci3Var);

    void y2();

    void z(Context context);
}
