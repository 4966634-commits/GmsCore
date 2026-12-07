package com.oplus.aiunit.vision;

import androidx.media3.common.MimeTypes;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean.VideoConfigBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class o4p extends f6 {
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;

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
            map.put("album", o4p.b);
            map.put(MimeTypes.BASE_TYPE_VIDEO, o4p.c);
            return map;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public Map<String, List<w51>> c() {
            HashMap map = new HashMap();
            map.put(MimeTypes.BASE_TYPE_VIDEO, j());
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
            return true;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int[] g() {
            return o4p.d;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean h() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int i() {
            return 8;
        }

        public final List<w51> j() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new weo("ow3DefaultVideoStyle0", new VideoConfigBean()));
            return arrayList;
        }
    }

    static {
        int i = com.heytap.health.watch.watchface.R$drawable.watch_face_wo2_clock_style_down;
        b = new int[]{i, i, i};
        c = new int[]{com.heytap.health.watch.watchface.R$drawable.watch_face_round_clock_style_up};
        int i2 = com.heytap.health.watch.watchface.R$drawable.watch_face_wo2_album_default_bg;
        d = new int[]{i2, i2, i2};
    }

    @Override // com.oplus.aiunit.vision.f6
    public mq9 b() {
        return new a();
    }
}
