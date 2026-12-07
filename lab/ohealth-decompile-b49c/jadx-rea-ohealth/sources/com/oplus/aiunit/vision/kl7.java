package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.zxing.NotFoundException;
import com.heytap.databaseengine.model.UserGoalInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class kl7 {
    public static final Map<String, a> a;
    public static final Map<String, a> b;
    public static final Map<String, a> c;
    public static final Map<String, a> d;

    public static final class a {
        public final boolean a;
        public final int b;

        public a(boolean z, int i) {
            this.a = z;
            this.b = i;
        }

        public static a a(int i) {
            return new a(false, i);
        }

        public static a b(int i) {
            return new a(true, i);
        }
    }

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("00", a.a(18));
        map.put("01", a.a(14));
        map.put("02", a.a(14));
        map.put("10", a.b(20));
        map.put("11", a.a(6));
        map.put(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT, a.a(6));
        map.put("13", a.a(6));
        map.put("15", a.a(6));
        map.put("16", a.a(6));
        map.put("17", a.a(6));
        map.put("20", a.a(2));
        map.put("21", a.b(20));
        map.put("22", a.b(29));
        map.put(UserGoalInfo.WORKOUT_GOAL_DEFAULT, a.b(8));
        map.put("37", a.b(8));
        for (int i = 90; i <= 99; i++) {
            a.put(String.valueOf(i), a.b(30));
        }
        HashMap map2 = new HashMap();
        b = map2;
        map2.put("235", a.b(28));
        map2.put("240", a.b(30));
        map2.put("241", a.b(30));
        map2.put("242", a.b(6));
        map2.put("243", a.b(20));
        map2.put("250", a.b(30));
        map2.put("251", a.b(30));
        map2.put("253", a.b(30));
        map2.put("254", a.b(20));
        map2.put("255", a.b(25));
        map2.put("400", a.b(30));
        map2.put("401", a.b(30));
        map2.put("402", a.a(17));
        map2.put("403", a.b(30));
        map2.put("410", a.a(13));
        map2.put("411", a.a(13));
        map2.put("412", a.a(13));
        map2.put("413", a.a(13));
        map2.put("414", a.a(13));
        map2.put("415", a.a(13));
        map2.put("416", a.a(13));
        map2.put("417", a.a(13));
        map2.put("420", a.b(20));
        map2.put("421", a.b(15));
        map2.put("422", a.a(3));
        map2.put("423", a.b(15));
        map2.put("424", a.a(3));
        map2.put("425", a.b(15));
        map2.put("426", a.a(3));
        map2.put("427", a.b(3));
        map2.put("710", a.b(20));
        map2.put("711", a.b(20));
        map2.put("712", a.b(20));
        map2.put("713", a.b(20));
        map2.put("714", a.b(20));
        map2.put("715", a.b(20));
        c = new HashMap();
        for (int i2 = 310; i2 <= 316; i2++) {
            c.put(String.valueOf(i2), a.a(6));
        }
        for (int i3 = y6a.PRIORITY_HIGH_20; i3 <= 337; i3++) {
            c.put(String.valueOf(i3), a.a(6));
        }
        for (int i4 = 340; i4 <= 357; i4++) {
            c.put(String.valueOf(i4), a.a(6));
        }
        for (int i5 = LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE; i5 <= 369; i5++) {
            c.put(String.valueOf(i5), a.a(6));
        }
        Map<String, a> map3 = c;
        map3.put("390", a.b(15));
        map3.put("391", a.b(18));
        map3.put("392", a.b(15));
        map3.put("393", a.b(18));
        map3.put("394", a.a(4));
        map3.put("395", a.a(6));
        map3.put("703", a.b(30));
        map3.put("723", a.b(30));
        HashMap map4 = new HashMap();
        d = map4;
        map4.put("4300", a.b(35));
        map4.put("4301", a.b(35));
        map4.put("4302", a.b(70));
        map4.put("4303", a.b(70));
        map4.put("4304", a.b(70));
        map4.put("4305", a.b(70));
        map4.put("4306", a.b(70));
        map4.put("4307", a.a(2));
        map4.put("4308", a.b(30));
        map4.put("4309", a.a(20));
        map4.put("4310", a.b(35));
        map4.put("4311", a.b(35));
        map4.put("4312", a.b(70));
        map4.put("4313", a.b(70));
        map4.put("4314", a.b(70));
        map4.put("4315", a.b(70));
        map4.put("4316", a.b(70));
        map4.put("4317", a.a(2));
        map4.put("4318", a.b(20));
        map4.put("4319", a.b(30));
        map4.put("4320", a.b(35));
        map4.put("4321", a.a(1));
        map4.put("4322", a.a(1));
        map4.put("4323", a.a(1));
        map4.put("4324", a.a(10));
        map4.put("4325", a.a(10));
        map4.put("4326", a.a(6));
        map4.put("7001", a.a(13));
        map4.put("7002", a.b(30));
        map4.put("7003", a.a(10));
        map4.put("7004", a.b(4));
        map4.put("7005", a.b(12));
        map4.put("7006", a.a(6));
        map4.put("7007", a.b(12));
        map4.put("7008", a.b(3));
        map4.put("7009", a.b(10));
        map4.put("7010", a.b(2));
        map4.put("7011", a.b(10));
        map4.put("7020", a.b(20));
        map4.put("7021", a.b(20));
        map4.put("7022", a.b(20));
        map4.put("7023", a.b(30));
        map4.put("7040", a.a(4));
        map4.put("7240", a.b(20));
        map4.put("8001", a.a(14));
        map4.put("8002", a.b(20));
        map4.put("8003", a.b(30));
        map4.put("8004", a.b(30));
        map4.put("8005", a.a(6));
        map4.put("8006", a.a(18));
        map4.put("8007", a.b(34));
        map4.put("8008", a.b(12));
        map4.put("8009", a.b(50));
        map4.put("8010", a.b(30));
        map4.put("8011", a.b(12));
        map4.put("8012", a.b(20));
        map4.put("8013", a.b(25));
        map4.put("8017", a.a(18));
        map4.put("8018", a.a(18));
        map4.put("8019", a.b(10));
        map4.put("8020", a.b(25));
        map4.put("8026", a.a(18));
        map4.put("8100", a.a(6));
        map4.put("8101", a.a(10));
        map4.put("8102", a.a(2));
        map4.put("8110", a.b(70));
        map4.put("8111", a.a(4));
        map4.put("8112", a.b(70));
        map4.put("8200", a.b(70));
    }

    public static String a(String str) throws NotFoundException {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() < 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        a aVar = a.get(str.substring(0, 2));
        if (aVar != null) {
            return aVar.a ? c(2, aVar.b, str) : b(2, aVar.b, str);
        }
        if (str.length() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, 3);
        a aVar2 = b.get(strSubstring);
        if (aVar2 != null) {
            return aVar2.a ? c(3, aVar2.b, str) : b(3, aVar2.b, str);
        }
        if (str.length() < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        a aVar3 = c.get(strSubstring);
        if (aVar3 != null) {
            return aVar3.a ? c(4, aVar3.b, str) : b(4, aVar3.b, str);
        }
        a aVar4 = d.get(str.substring(0, 4));
        if (aVar4 != null) {
            return aVar4.a ? c(4, aVar4.b, str) : b(4, aVar4.b, str);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static String b(int i, int i2, String str) throws NotFoundException {
        if (str.length() < i) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, i);
        int i3 = i2 + i;
        if (str.length() < i3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring2 = str.substring(i, i3);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strA = a(str.substring(i3));
        if (strA == null) {
            return str2;
        }
        return str2 + strA;
    }

    public static String c(int i, int i2, String str) throws NotFoundException {
        String strSubstring = str.substring(0, i);
        int iMin = Math.min(str.length(), i2 + i);
        String strSubstring2 = str.substring(i, iMin);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strA = a(str.substring(iMin));
        if (strA == null) {
            return str2;
        }
        return str2 + strA;
    }
}
