package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.v11;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class d86 implements nr9 {
    public HashMap<String, nr9> a = new HashMap<>();

    public static class a {
        public static final d86 a = new d86();
    }

    public static nr9 f(String str) {
        return ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.c86
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).K7());
            }
        })).booleanValue() ? new ind() : new uld();
    }

    public static d86 h() {
        return a.a;
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void a(LifecycleOwner lifecycleOwner, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, u86 u86Var) {
        g().a(lifecycleOwner, dMProto$ConnectDeviceInfo, u86Var);
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void b(String str, b86 b86Var) {
        g().b(str, b86Var);
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void c() {
        g().c();
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void d(String str, String str2, Context context, v11.g gVar) {
        g().d(str, str2, context, gVar);
    }

    @Override // com.oplus.aiunit.vision.nr9
    @SuppressLint({"CheckResult"})
    public void e(String str, int i, int i2, LifecycleOwner lifecycleOwner, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, n86 n86Var) {
        g().e(str, i, i2, lifecycleOwner, dMProto$ConnectDeviceInfo, n86Var);
    }

    public final synchronized nr9 g() {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (this.a.containsKey(currActiveMac)) {
            return this.a.get(currActiveMac);
        }
        inp.a("DialFetchLocalImpl", "getDialFetchApi create new " + currActiveMac);
        nr9 nr9VarF = f(currActiveMac);
        this.a.put(currActiveMac, nr9VarF);
        return nr9VarF;
    }
}
