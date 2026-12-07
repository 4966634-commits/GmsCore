package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.accessory.BaseSocket;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.base.share.SportShareDataBean;

/* loaded from: classes7.dex */
public final class efk {
    public static void a(SportShareDataBean sportShareDataBean) {
        f2b.c("SportModeUtil", "buildShareSpace pageCode is " + sportShareDataBean.getImgPageCode() + ",CardCode is " + sportShareDataBean.getImgCardCode() + ",sportMode is " + sportShareDataBean.getSportMode());
        int sportMode = sportShareDataBean.getSportMode();
        String imgCardCode = sportShareDataBean.getImgCardCode();
        if (TextUtils.isEmpty(sportShareDataBean.getImgCardCode())) {
            imgCardCode = "00";
        }
        if (bfk.j(sportMode)) {
            imgCardCode = "01";
        } else if (bfk.m(sportMode)) {
            imgCardCode = "02";
        } else if (bfk.i(sportMode)) {
            imgCardCode = "03";
        } else if (bfk.l(sportMode)) {
            imgCardCode = "06";
        } else if (bfk.d(sportMode)) {
            imgCardCode = "04";
        } else if (bfk.o(sportMode)) {
            imgCardCode = "05";
        } else if (bfk.c(sportMode)) {
            imgCardCode = "13";
        } else if (bfk.h(sportMode)) {
            imgCardCode = "08";
        } else if (bfk.a(sportMode)) {
            imgCardCode = "07";
        } else if (bfk.k(sportMode)) {
            imgCardCode = "11";
        } else if (bfk.n(sportMode)) {
            imgCardCode = "10";
        } else if (bfk.g(sportMode)) {
            imgCardCode = UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT;
        } else if (bfk.b(sportMode)) {
            imgCardCode = "09";
        } else if (bfk.f(sportMode)) {
            imgCardCode = "14";
        }
        f2b.c("SportModeUtil", "cardCode: " + imgCardCode);
        sportShareDataBean.setChangePicBg(true);
        sportShareDataBean.setImgCardCode(imgCardCode);
        sportShareDataBean.setImgPageCode(TextUtils.isEmpty(sportShareDataBean.getImgPageCode()) ? "3006" : sportShareDataBean.getImgPageCode());
    }

    public static int b(int i, String str) {
        if (i == 7) {
            return BaseSocket.ERROR_INVALID_CHANNEL;
        }
        if (i == 12) {
            if ("Phone".equals(str)) {
                return 20052;
            }
            return BaseSocket.ERROR_CONNECTION_ALREADY_CLOSED;
        }
        if (i == 14 || i == 16 || i == 127) {
            return 20001;
        }
        if (i != 234) {
            if (i == 809) {
                return BaseSocket.ERROR_INVALID_CHANNEL;
            }
            if (i != 9) {
                if (i == 10 || i == 18) {
                    return 20001;
                }
                if (i == 19) {
                    return 20002;
                }
                switch (i) {
                    case 31:
                        return BaseSocket.ERROR_WRITE_TIMEDOUT;
                    case 32:
                    case 33:
                    case 35:
                        break;
                    case 34:
                        return 20003;
                    case 36:
                    case 37:
                        return BaseSocket.ERROR_CANCELLED;
                    default:
                        return 20028;
                }
            }
        }
        return "Phone".equals(str) ? 20051 : 20004;
    }

    public static int c(int i) {
        if (i == -2) {
            return 20027;
        }
        if (i == 7) {
            return 20019;
        }
        if (i == 12) {
            return 20018;
        }
        if (i == 14 || i == 16 || i == 127) {
            return 20014;
        }
        if (i == 234) {
            return 20017;
        }
        if (i == 809) {
            return 20019;
        }
        if (i == 9) {
            return 20017;
        }
        if (i == 10 || i == 18) {
            return 20014;
        }
        if (i == 19) {
            return 20015;
        }
        switch (i) {
            case 31:
                return 20020;
            case 32:
            case 33:
            case 35:
                return 20017;
            case 34:
                return 20016;
            case 36:
            case 37:
                return 20021;
            default:
                return 20028;
        }
    }
}
