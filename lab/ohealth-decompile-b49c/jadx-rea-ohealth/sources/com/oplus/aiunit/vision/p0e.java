package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class p0e extends f6 {
    public static final int[] b = {com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_clock_style_up, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_clock_style_down, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_clock_style_mid};
    public static final int[] c = {com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_album_default_bg_up, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_album_default_bg_down, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_album_default_bg_mid};

    public class a implements mq9 {
        public a() {
        }

        @NotNull
        private List<w51> j() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new btd("4db4f6f853dbab3749527f038b384781", "bandv2_ai_style_one.png", "imgs/tiaowen/tiaowen_C_05.png", "", "#FFF7E516", "#FFBDBDBD", "#FFFFFFFF", "times/watchFace_config_mode5.json"));
            arrayList.add(new btd("e3d4a04829a94851b0f01e01b8271fd2", "bandv2_ai_style_two.png", "imgs/tiaowen/tiaowen_04.png", "", "#FFF5814E", "#FFFBFFE4", "#FF000000", "times/watchFace_config_mode3.json"));
            arrayList.add(new btd("f5154348c2418f457095e96c5a96aeb3", "bandv2_ai_style_three.png", "imgs/qita/qita_A_05.png", "", "#FFF5814E", "#FFAFDEF6", "#FF000000", "times/watchFace_config_mode4.json"));
            return arrayList;
        }

        @NotNull
        private List<w51> k() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new m5e("defaultStyleZero", 0, 6));
            arrayList.add(new m5e("defaultStyleOne", 0, 7));
            arrayList.add(new m5e("defaultStyleFive", 1, 0));
            return arrayList;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int a() {
            return 3;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public Map<String, int[]> b() {
            HashMap map = new HashMap();
            int[] iArr = p0e.b;
            map.put("album", iArr);
            map.put("paint", iArr);
            return map;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public Map<String, List<w51>> c() {
            HashMap map = new HashMap();
            map.put("paint", k());
            map.put("outfits", j());
            return map;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int d() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean e(String str) {
            return !clp.c(str);
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean f() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int[] g() {
            return p0e.c;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean h() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int i() {
            return 1;
        }
    }

    @Override // com.oplus.aiunit.vision.f6
    public mq9 b() {
        return new a();
    }
}
