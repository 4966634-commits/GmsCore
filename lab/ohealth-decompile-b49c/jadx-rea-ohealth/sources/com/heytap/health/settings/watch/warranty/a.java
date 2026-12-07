package com.heytap.health.settings.watch.warranty;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.watch.warranty.WarrantyCardRepository;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e00;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kk3;
import com.oplus.aiunit.vision.ur5;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class a implements Runnable {
    public static a o;
    public final String i = "pair_success_action";
    public final e00 j;
    public final Set<String> k;
    public final WarrantyCardRepository l;
    public final hnh m;
    public final BroadcastReceiver n;

    /* renamed from: com.heytap.health.settings.watch.warranty.a$a, reason: collision with other inner class name */
    public class C0384a extends BroadcastReceiver {
        public C0384a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"pair_success_action".equals(intent.getAction())) {
                return;
            }
            f2b.c("WarrantyCardManager", "On device pair success");
            a.this.l();
        }
    }

    public a() {
        HashSet hashSet = new HashSet();
        this.k = hashSet;
        this.l = new WarrantyCardRepository();
        hnh hnhVarM = hnh.m("warranty_card");
        this.m = hnhVarM;
        C0384a c0384a = new C0384a();
        this.n = c0384a;
        e00 e00Var = new e00(jf8.a(), 10800000L);
        this.j = e00Var;
        e00Var.j(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("pair_success_action");
        LocalBroadcastManager.getInstance(jf8.a()).registerReceiver(c0384a, intentFilter);
        String strT = hnhVarM.t("key_registered_device");
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        hashSet.addAll(Arrays.asList(strT.split(Consistents.CONTACT_DOS)));
    }

    public static a e() {
        if (o == null) {
            o = new a();
        }
        return o;
    }

    public final void d(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2 + ":" + str;
        }
        this.k.add(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : this.k) {
            if (!TextUtils.isEmpty(str3)) {
                if (sb.length() > 0) {
                    sb.append(Consistents.CONTACT_DOS);
                }
                sb.append(str3);
            }
        }
        this.m.B("key_registered_device", sb.toString());
    }

    public final boolean f(String str, String str2) {
        if (this.k.size() == 0) {
            return false;
        }
        for (String str3 : this.k) {
            if (!TextUtils.isEmpty(str2)) {
                if (str3.equals(str2 + ":" + str)) {
                    return true;
                }
            } else if (str3.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void g(UserDeviceInfo userDeviceInfo, String str, Boolean bool) {
        f2b.c("WarrantyCardManager", "register result:" + bool + " model:" + userDeviceInfo.getModel() + " mac:" + d7b.a(userDeviceInfo.getMac()));
        if (bool.booleanValue()) {
            d(userDeviceInfo.getDeviceSn(), str);
        } else {
            m();
        }
    }

    public final /* synthetic */ void h(UserDeviceInfo userDeviceInfo, int i, String str, Integer num) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("WarrantyCardManager", "registerIfNeed result:" + num + " model:" + userDeviceInfo.getModel() + " mac:" + d7b.a(userDeviceInfo.getMac()));
        if (num.intValue() == 0) {
            j(userDeviceInfo, i, str);
            return;
        }
        if (num.intValue() != 1) {
            if (num.intValue() == -1) {
                f2b.c("WarrantyCardManager", "Query warranty card error");
                m();
                return;
            }
            return;
        }
        d(userDeviceInfo.getDeviceSn(), str);
        f2b.c("WarrantyCardManager", "Device is registered, sn=" + userDeviceInfo.getDeviceSn());
    }

    public final void i() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("WarrantyCardManager", "Start query user bound device");
        int i = 0;
        for (UserDeviceInfo userDeviceInfo : this.l.d()) {
            String model = userDeviceInfo.getModel();
            String str = "model:" + model + " mac:" + d7b.a(userDeviceInfo.getMac());
            String region = userDeviceInfo.getRegion();
            f2b.o("WarrantyCardManager", "start check warranty " + str);
            f2b.c("WarrantyCardManager", "start check warranty,region=" + region);
            kk3 kk3VarE = ur5.e(model);
            if (((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.jso
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((DeviceModel) obj).N8());
                }
            })).booleanValue()) {
                if (TextUtils.isEmpty(userDeviceInfo.getDeviceSn())) {
                    f2b.g("WarrantyCardManager", "Device sn = null");
                    i++;
                } else if (f(userDeviceInfo.getDeviceSn(), region)) {
                    f2b.o("WarrantyCardManager", "is registered " + str);
                    f2b.c("WarrantyCardManager", "Device is registered, imei=" + userDeviceInfo.getRm() + ", sn=" + userDeviceInfo.getDeviceSn());
                } else if (((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.kso
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((DeviceModel) obj).G7());
                    }
                })).booleanValue()) {
                    k(userDeviceInfo, 101);
                } else {
                    k(userDeviceInfo, 100);
                }
            }
        }
        if (i == 0) {
            n();
        }
    }

    public final void j(final UserDeviceInfo userDeviceInfo, int i, final String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        WarrantyCardRepository.a aVar = new WarrantyCardRepository.a();
        aVar.b = userDeviceInfo.getDeviceSn();
        aVar.c = userDeviceInfo.getModel();
        aVar.d = userDeviceInfo.getFirmwareVersion();
        this.l.f(aVar, i, str, new ci3() { // from class: com.oplus.aiunit.vision.mso
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                this.a.g(userDeviceInfo, str, (Boolean) obj);
            }
        });
    }

    public final void k(final UserDeviceInfo userDeviceInfo, final int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("WarrantyCardManager", "Start query warranty card info, deviceModel=" + userDeviceInfo.getModel() + " sn=" + userDeviceInfo.getDeviceSn());
        final String region = userDeviceInfo.getRegion();
        this.l.e(userDeviceInfo.getDeviceSn(), i, region, new ci3() { // from class: com.oplus.aiunit.vision.lso
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                this.a.h(userDeviceInfo, i, region, (Integer) obj);
            }
        });
    }

    public void l() {
        if (!this.j.h()) {
            f2b.c("WarrantyCardManager", "Start card alarm");
            this.j.l();
        }
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.iso
            @Override // java.lang.Runnable
            public final void run() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                this.i.i();
            }
        }, 5000L);
    }

    public final synchronized void m() {
        f2b.c("WarrantyCardManager", "Start card alarm");
        this.j.l();
    }

    public final synchronized void n() {
        f2b.c("WarrantyCardManager", "Stop card alarm");
        this.j.m();
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        i();
    }
}
