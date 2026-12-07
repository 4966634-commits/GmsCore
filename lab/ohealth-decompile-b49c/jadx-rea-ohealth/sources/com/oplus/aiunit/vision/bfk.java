package com.oplus.aiunit.vision;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class bfk {
    public static final List<Integer> a = Arrays.asList(2, 10, 16, 15, 18, 17, 14, 13, 22, 127, 21, 40, 43, 44, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE));
    public static final List<Integer> b = Arrays.asList(10, 16, 18, 14, 127, 21, 43);
    public static final List<Integer> c = Arrays.asList(1, 19, 41);
    public static final List<Integer> d = Arrays.asList(19);
    public static final List<Integer> e = Arrays.asList(3, 34);
    public static final List<Integer> f = Arrays.asList(7, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE));
    public static final List<Integer> g = Arrays.asList(9, 35, 33, 32, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE), 230, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE), 5, 42, 290);
    public static final List<Integer> h = Arrays.asList(12, 301, 302, 303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313);
    public static final List<Integer> i = Arrays.asList(401, 402, 403, 404, 405, 406, 407, 408, 409, 410);
    public static final List<Integer> j = Arrays.asList(36, 37, 501, 502, 503, 504, 505, 506);
    public static final List<Integer> k = Arrays.asList(31, 8, 601, 602, 603, 604, 605, 606, 607, 608, 609, 610, 611, 612, 613);
    public static final List<Integer> l = Arrays.asList(701, 702, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.BIATHLON_VALUE), 704, 705, 706, 707);
    public static final List<Integer> m = Arrays.asList(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SAILBOAT_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DRIFTING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.ROWING_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WATER_POLO_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DIVING_VALUE));
    public static final List<Integer> n = Arrays.asList(901, 902, 903, 904, 905, 906, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SHUTTLECOCK_KICKING_VALUE), 908);
    public static final List<Integer> o = Arrays.asList(1, 2, 3, 7, 10, 13, 14, 16, 15, 18, 17, 19, 21, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE), 22, 36, 37, 127, 505, 506, 905, 1002, 1001, 1003, 40, 41, 43, 44, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE), Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE));
    public static final List<Integer> p = Arrays.asList(1001, 1002, 1003);

    public static boolean a(int i2) {
        return i2 == 105 || k.contains(Integer.valueOf(i2));
    }

    public static boolean b(int i2) {
        return p.contains(Integer.valueOf(i2));
    }

    public static boolean c(int i2) {
        return i2 == 108 || i.contains(Integer.valueOf(i2));
    }

    public static boolean d(int i2) {
        return i2 == 103 || g.contains(Integer.valueOf(i2));
    }

    public static boolean e(int i2) {
        return !o.contains(Integer.valueOf(i2));
    }

    public static boolean f(int i2) {
        return i2 == 112 || i2 == 38;
    }

    public static boolean g(int i2) {
        return i2 == 111 || n.contains(Integer.valueOf(i2));
    }

    public static boolean h(int i2) {
        return i2 == 106 || j.contains(Integer.valueOf(i2));
    }

    public static boolean i(int i2) {
        return i2 == 102 || e.contains(Integer.valueOf(i2));
    }

    public static boolean j(int i2) {
        return i2 == 100 || a.contains(Integer.valueOf(i2));
    }

    public static boolean k(int i2) {
        return i2 == 109 || l.contains(Integer.valueOf(i2));
    }

    public static boolean l(int i2) {
        return i2 == 104 || f.contains(Integer.valueOf(i2));
    }

    public static boolean m(int i2) {
        return i2 == 101 || c.contains(Integer.valueOf(i2));
    }

    public static boolean n(int i2) {
        return i2 == 110 || m.contains(Integer.valueOf(i2));
    }

    public static boolean o(int i2) {
        return i2 == 107 || h.contains(Integer.valueOf(i2));
    }
}
