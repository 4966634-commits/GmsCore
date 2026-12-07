package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class iz6 {
    public static int a(boolean z, int i) {
        if (!z) {
            return i;
        }
        if (i == 0) {
            return 0;
        }
        switch (i) {
            case SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE:
                return 2;
            case SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE:
                return 3;
            case SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE:
                return 4;
            case 100005:
                return 5;
            case SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE:
                return 10;
            case SCREEN_MIRROR_RESULT_BUSY_VALUE:
                return 12;
            case SCREEN_MIRROR_RESULT_SPORT_RUNNING_VALUE:
                return 13;
            case SCREEN_MIRROR_RESULT_START_FAILED_VALUE:
                return 14;
            default:
                switch (i) {
                    case 101001:
                        return 6;
                    case 101002:
                        return 7;
                    case 101003:
                        return 8;
                    case 101004:
                        return 9;
                    case 101005:
                        return 11;
                    default:
                        return 1;
                }
        }
    }
}
