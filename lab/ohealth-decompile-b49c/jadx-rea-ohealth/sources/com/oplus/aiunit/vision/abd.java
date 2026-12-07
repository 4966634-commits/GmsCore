package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class abd extends f6 {
    public static final int[] b = {com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_clock_style_up, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_clock_style_down, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_clock_style_mid};
    public static final int[] c = {com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_album_default_bg_up, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_album_default_bg_down, com.heytap.health.watch.watchface.R$drawable.watch_face_watchfree_album_default_bg_mid};

    public class a implements mq9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int a() {
            return 10;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public Map<String, int[]> b() {
            HashMap map = new HashMap();
            int[] iArr = abd.b;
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
            return abd.c;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean h() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int i() {
            return 3;
        }

        @NotNull
        public final List<w51> j() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new btd("ob2DefaultOutfitsStyle0", "bandv2_ai_style_one.png", "imgs/qita/qita_A_05.png", "", "#FFF5814E", "#FFAFDEF6", "#FF000000", "times/watchFace_config_mode1.json"));
            arrayList.add(new btd("ob2DefaultOutfitsStyle1", "bandv2_ai_style_one.png", "imgs/qita/qita_A_05.png", "", "#FFF5814E", "#FFAFDEF6", "#FF000000", "times/watchFace_config_mode5.json"));
            arrayList.add(new btd("ob2DefaultOutfitsStyle2", "bandv2_ai_style_one.png", "imgs/qita/qita_A_05.png", "", "#FFF5814E", "#FFAFDEF6", "#FF000000", "times/watchFace_config_mode3.json"));
            return arrayList;
        }

        @NotNull
        public final List<w51> k() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new m5e("ob2DefaultPaintStyle0", 0, 7));
            arrayList.add(new m5e("ob2DefaultPaintStyle1", 0, 7));
            arrayList.add(new m5e("ob2DefaultPaintStyle2", 0, 7));
            return arrayList;
        }
    }

    @Override // com.oplus.aiunit.vision.f6
    public mq9 b() {
        return new a();
    }
}
