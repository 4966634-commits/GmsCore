package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.wallet.utils.WalletDevInfo;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public class hz5 {
    public static volatile hz5 e;
    public Context a;
    public ReentrantLock b;
    public Condition c;
    public WalletDevInfo d;

    public class a extends yv0<z2h<UserDeviceInfo>> {
        public final /* synthetic */ UserDeviceInfo[] i;
        public final /* synthetic */ CountDownLatch j;

        public a(UserDeviceInfo[] userDeviceInfoArr, CountDownLatch countDownLatch) {
            this.i = userDeviceInfoArr;
            this.j = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(z2h<UserDeviceInfo> z2hVar) {
            UserDeviceInfo userDeviceInfoB = z2hVar.b();
            if (userDeviceInfoB != null) {
                this.i[0] = userDeviceInfoB;
            }
            this.j.countDown();
        }
    }

    public hz5() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.b = reentrantLock;
        this.c = reentrantLock.newCondition();
        if (this.a == null) {
            this.a = jf8.a();
        }
    }

    public static hz5 b() {
        if (e == null) {
            synchronized (hz5.class) {
                try {
                    if (e == null) {
                        e = new hz5();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public synchronized WalletDevInfo a() {
        ip4 ip4Var = lo4.managerApi;
        String currActiveMac = ip4Var.getCurrActiveMac();
        WalletDevInfo walletDevInfo = this.d;
        if (walletDevInfo != null && !walletDevInfo.equals(new WalletDevInfo()) && Objects.equals(this.d.getMac(), currActiveMac)) {
            y1b.b("W-DEV-I", "getDeviceInfo deviceInfo cache hit:" + this.d);
            return this.d;
        }
        y1b.b("W-DEV-I", "getDeviceInfo currentMac:" + currActiveMac);
        new ArrayList().add(currActiveMac);
        UserDeviceInfo[] userDeviceInfoArr = new UserDeviceInfo[1];
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ip4Var.l(currActiveMac).n().subscribe(new a(userDeviceInfoArr, countDownLatch));
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            y1b.c("W-DEV-I", "getDeviceInfo, exception: " + e2.getMessage());
        }
        y1b.b("W-DEV-I", "getDeviceInfo deviceInfo from dev:" + userDeviceInfoArr[0]);
        UserDeviceInfo userDeviceInfo = userDeviceInfoArr[0];
        if (userDeviceInfo == null) {
            return new WalletDevInfo();
        }
        WalletDevInfo walletDevInfo2 = new WalletDevInfo(currActiveMac, userDeviceInfo.getModel(), userDeviceInfoArr[0].getFirmwareVersion(), userDeviceInfoArr[0].getDeviceSn(), userDeviceInfoArr[0].getDeviceMarketName(), userDeviceInfoArr[0].getDeviceName());
        this.d = walletDevInfo2;
        return walletDevInfo2;
    }
}
