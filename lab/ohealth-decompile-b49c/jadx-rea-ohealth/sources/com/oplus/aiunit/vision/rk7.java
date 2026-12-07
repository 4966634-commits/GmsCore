package com.oplus.aiunit.vision;

import com.heytap.device.data.sporthealth.pull.fetcher.FitnessDataFetcher;

/* loaded from: classes8.dex */
public class rk7 {
    public static gy4 a(nk7 nk7Var) {
        oen ir4Var;
        switch (nk7Var.a) {
            case 1:
                ir4Var = new ir4();
                break;
            case 2:
                ir4Var = rm8.INSTANCE.a();
                break;
            case 3:
                ir4Var = new rxi();
                break;
            case 4:
                if (!e()) {
                    ir4Var = new bwj();
                    break;
                } else {
                    ir4Var = kxj.INSTANCE.a();
                    break;
                }
            case 5:
                ir4Var = new imk();
                break;
            case 6:
                ir4Var = rm8.INSTANCE.b();
                break;
            case 7:
                ir4Var = new wpk(true);
                break;
            case 8:
                ir4Var = new hjl();
                break;
            case 9:
                ir4Var = new FitnessDataFetcher();
                break;
            case 10:
                if (!d()) {
                    ir4Var = rsg.INSTANCE.a();
                    break;
                } else if (!y9k.a(lo4.managerApi.getCurrentConnectId()).I0()) {
                    ir4Var = rsg.INSTANCE.b();
                    break;
                } else {
                    ir4Var = rsg.INSTANCE.c();
                    break;
                }
            case 11:
                ir4Var = new wpk(false);
                break;
            case 12:
                if (!d()) {
                    ir4Var = com.heytap.device.data.sporthealth.pull.fetcher.a.K();
                    break;
                } else if (!b()) {
                    ir4Var = com.heytap.device.data.sporthealth.pull.fetcher.a.L();
                    break;
                } else {
                    ir4Var = com.heytap.device.data.sporthealth.pull.fetcher.a.M();
                    break;
                }
            case 13:
                ir4Var = new tm8();
                break;
            case 14:
                ir4Var = new wm8();
                break;
            case 15:
                ir4Var = new cn8();
                break;
            case 16:
                ir4Var = new b0();
                break;
            case 17:
                ir4Var = jwn.INSTANCE.a(c());
                break;
            case 18:
                ir4Var = new j2l();
                break;
            case 19:
                ir4Var = new owj();
                break;
            case 20:
                ir4Var = new t12();
                break;
            case 21:
                ir4Var = new ifj();
                break;
            case 22:
                ir4Var = new p1i();
                break;
            case 23:
                ir4Var = kxj.INSTANCE.b();
                break;
            case 24:
                ir4Var = new io0();
                break;
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            default:
                f2b.g("Data-Sync", "DataType not support, type=" + nk7Var.a);
                ir4Var = null;
                break;
            case 28:
                ir4Var = new exp();
                break;
            case 29:
                ir4Var = new qyp();
                break;
            case 32:
                ir4Var = new hle();
                break;
            case 33:
                ir4Var = new jle();
                break;
            case 34:
                ir4Var = new mt4();
                break;
            case 35:
                ir4Var = new ptl();
                break;
            case 36:
                ir4Var = new rtl();
                break;
        }
        if (ir4Var != null) {
            ir4Var.z(nk7Var.d());
            ir4Var.y(nk7Var.c());
        }
        return ir4Var;
    }

    public static boolean b() {
        return y9k.a(lo4.managerApi.getCurrentConnectId()).e0();
    }

    public static boolean c() {
        return y9k.a(lo4.managerApi.getCurrentConnectId()).I();
    }

    public static boolean d() {
        return y9k.a(lo4.managerApi.getCurrentConnectId()).f5();
    }

    public static boolean e() {
        return y9k.a(lo4.managerApi.getCurrentConnectId()).G1();
    }
}
