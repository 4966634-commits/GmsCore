package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class zd7 {
    public static final m4c[] a = {com.garmin.fit.c.h, yl7.h, cin.h, ksj.h, cri.h, mt2.h, wl7.h, n4c.h, cl7.h, a46.h, a8o.h, yh9.h, tth.h, sk1.h, xy3.h, b4p.h, qed.h, vdn.h, b2q.h, oek.h, xh9.h, suj.h, cl2.h, cse.h, o6c.h, fg6.h, cg6.h, dg6.h, eg6.h, ah8.h, ns.h, com.garmin.fit.e.h, era.h, dta.h, fmg.h, com.garmin.fit.a.h, mx5.h, sq5.h, osn.h, adp.h, fcp.h, ni8.h, wr2.h, zk8.h, ik.h, f7b.h, h31.h, ecn.h, ahd.h, mho.h, xbd.h, ktc.h, gy0.h, uho.h, gjo.h, xeo.h, rdo.h, u5i.h, cja.h, zuj.h, bvj.h, w93.h, gl7.h, mp5.h, v84.h, w84.h, qyh.h, tyh.h, uyh.h, syh.h, pyh.h, svp.h, wvp.h, xvp.h, p77.h, dqh.h, akn.h, lip.h, iu1.h, ldc.h, mdc.h, kdc.h, cwj.h, rh9.h, pnl.h, uib.h, pl9.h, rl9.h, ol9.h, sl9.h, wl9.h, vl9.h, xl9.h, ul9.h, tl9.h, ql9.h, yl9.h, otb.h, w6j.h, ff0.h, gf0.h, hf0.h, f27.h, e27.h, d27.h, gg6.h, w4.h, vj9.h, pj1.h, tk9.h, wk9.h, olf.h, e1h.h, t63.h, s63.h, gkm.h, fkm.h, pui.h, yqi.h, q4e.h};

    public static yk7 a(int i, int i2) {
        int i3 = 0;
        while (true) {
            m4c[] m4cVarArr = a;
            if (i3 >= m4cVarArr.length) {
                return new yk7("unknown", i2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ENUM);
            }
            if (m4cVarArr[i3].b == i) {
                return new yk7(m4cVarArr[i3].d(i2));
            }
            i3++;
        }
    }

    public static m4c b(int i) {
        int i2 = 0;
        while (true) {
            m4c[] m4cVarArr = a;
            if (i2 >= m4cVarArr.length) {
                return new m4c("unknown", i);
            }
            m4c m4cVar = m4cVarArr[i2];
            if (m4cVar.b == i) {
                return new m4c(m4cVar);
            }
            i2++;
        }
    }
}
