package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.device.protocol.bean.SportRecordData;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import com.heytap.health.protocol.file.FileProto$FileRequest;
import com.heytap.health.protocol.fitness.FitnessProto$StringRequest;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.un4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class lkk extends gy4 {
    public static int v = 1;
    public static int w = 2;
    public static int x = 3;
    public static int y = 4;
    public static int z = 5;
    public Handler m;
    public final b n;
    public SportRecordData o;
    public SportRecordV2 p;
    public un4.a r;
    public final String t;
    public final int u;
    public final String l = "Data-Sync";
    public final LinkedList<String> q = new LinkedList<>();
    public final ConcurrentHashMap<String, String> s = new ConcurrentHashMap<>();

    public class a implements un4.a {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(String str, yn7 yn7Var) {
            lkk.this.K(str, yn7Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(String str, yn7 yn7Var) {
            lkk.this.J(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void a(@NonNull String str, @NonNull yn7 yn7Var) {
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void b(@NonNull final String str, @NonNull final yn7 yn7Var) {
            gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.kkk
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.f(str, yn7Var);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void c(@NonNull final String str, @NonNull final yn7 yn7Var) {
            gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.jkk
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.g(str, yn7Var);
                }
            });
        }

        public a() {
        }
    }

    public interface b {
        void b(String str, SportRecordData sportRecordData, SportRecordV2 sportRecordV2);
    }

    public lkk(String str, int i, b bVar) {
        this.t = str;
        this.u = i;
        this.n = bVar;
    }

    private String C(String str) {
        String str2;
        if (ml0.p()) {
            str2 = q25.a + str;
        } else {
            String strF = F();
            if (TextUtils.isEmpty(strF)) {
                strF = q25.a;
            }
            f2b.c("Data-Sync", "createFilePath fileSaveDir = " + strF);
            str2 = strF + str;
        }
        File file = new File(str2);
        int i = 1;
        while (file.isFile() && file.exists()) {
            file = new File(str2 + "_" + i);
            i++;
        }
        return file.getAbsolutePath();
    }

    public static String F() {
        File externalFilesDir = jf8.a().getExternalFilesDir("");
        if (externalFilesDir == null) {
            return null;
        }
        return externalFilesDir.getAbsolutePath() + "/sport_record/";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(String str, yn7 yn7Var) {
        String strRemove = this.s.remove(yn7Var.h());
        if (strRemove == null) {
            f2b.g("Data-Sync", "File save path is null, is not my file transfer task, taskId=" + yn7Var.h());
            return;
        }
        M();
        if (yn7Var.a() != 0) {
            f2b.g("Data-Sync", "On FileTransferCompleted error, code=" + yn7Var.a());
            q(2);
            O();
            this.s.remove(yn7Var.h());
            return;
        }
        String strB = yn7Var.b();
        int i = this.u;
        int i2 = v;
        if (i == i2 || i == x || i == y || i == z) {
            if (i == i2) {
                this.o = lnk.n(new File(strRemove));
            } else if (i == x) {
                this.o = lnk.o(new File(strRemove));
            } else if (i == y) {
                this.p = lnk.l(strRemove);
            } else {
                this.p = lnk.m(strRemove);
            }
            D(strRemove);
            SportRecordData sportRecordData = this.o;
            if (sportRecordData != null || this.p != null) {
                L(str, sportRecordData, this.p);
                return;
            } else {
                O();
                q(3);
                return;
            }
        }
        if (!strB.endsWith(".rpt")) {
            if (this.o == null) {
                q(3);
                O();
                D(strRemove);
                return;
            }
            if (strB.endsWith(".gps")) {
                this.o.gpsData = lnk.k(new File(strRemove));
            } else if (strB.endsWith(".dts")) {
                this.o.detailData = lnk.j(new File(strRemove));
            }
            D(strRemove);
            if (this.q.isEmpty()) {
                L(str, this.o, this.p);
                return;
            } else {
                E();
                return;
            }
        }
        f2b.o("Data-Sync", "Receive rpt file success:" + strB);
        this.o = lnk.n(new File(strRemove));
        D(strRemove);
        if (this.o == null) {
            f2b.g("Data-Sync", "Parse sport rpt file fail:" + strB);
            O();
            q(3);
            return;
        }
        f2b.o("Data-Sync", "On Get Sport Report:" + this.o.toString());
        this.q.clear();
        if (!TextUtils.isEmpty(this.o.detailDataFilePath)) {
            this.q.add(this.o.detailDataFilePath);
        }
        if (!TextUtils.isEmpty(this.o.gpsDataFilePath)) {
            this.q.add(this.o.gpsDataFilePath);
        }
        f2b.o("Data-Sync", "Sub file list:" + this.q.toString());
        if (!this.q.isEmpty()) {
            E();
            return;
        }
        f2b.g("Data-Sync", "Sub file is zero, on get record success:" + strB);
        L(str, this.o, this.p);
    }

    public final void B(int i, final String str) {
        if (this.m == null) {
            this.m = new Handler(Looper.getMainLooper());
        }
        this.m.removeCallbacksAndMessages(null);
        this.m.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ikk
            @Override // java.lang.Runnable
            public final void run() {
                this.i.H(str);
            }
        }, i);
    }

    public final void D(String str) {
        if (ml0.n()) {
            return;
        }
        hp7.h(str);
    }

    public final void E() {
        if (this.q.isEmpty()) {
            return;
        }
        String strRemoveFirst = this.q.removeFirst();
        this.c.M(new MessageEvent(26, 1, FileProto$FileRequest.newBuilder().setName(strRemoveFirst).setUri(G()).setServiceId(4).build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.gkk
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                this.i.I(aVar);
            }
        });
        B(60000, "Fetch sub file request:" + strRemoveFirst);
        f2b.o("Data-Sync", "Send fetch sub file request:" + strRemoveFirst);
    }

    public final String G() {
        return ((Boolean) ur5.d(this.e).a(new Function1() { // from class: com.oplus.aiunit.vision.hkk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                uv5 uv5Var = (uv5) obj;
                return Boolean.valueOf(uv5Var.F7() || uv5Var.J7());
            }
        })).booleanValue() ? "sport_record_LS" : "health_sport_record";
    }

    public final /* synthetic */ void H(String str) {
        f2b.g("Data-Sync", "On request file timeout, when:" + str);
        O();
        q(5);
    }

    public final /* synthetic */ void I(jjc.a aVar) {
        f2b.o("Data-Sync", "On request sub file result=" + aVar.a());
    }

    public void J(String str, yn7 yn7Var) {
        f2b.o("Data-Sync", "On file transfer request, fileName:" + yn7Var.b());
        String strC = C(yn7Var.b());
        this.s.put(yn7Var.h(), strC);
        if (!this.c.C(yn7Var.h(), strC)) {
            f2b.g("Data-Sync", "Accept file fail,  file_name:" + yn7Var.b());
            O();
            q(2);
            return;
        }
        f2b.o("Data-Sync", "Accept file success, file_name:" + yn7Var.b());
        M();
        int iC = yn7Var.c();
        B(j(iC, this.e), "Waiting receive file" + yn7Var.b() + ", file size:" + iC);
    }

    public final void L(String str, SportRecordData sportRecordData, SportRecordV2 sportRecordV2) {
        t(true);
        if (this.n != null) {
            try {
                f2b.c("Data-Sync", " data = " + sportRecordData + " dataV2 = " + sportRecordV2);
                if (sportRecordV2 != null) {
                    f2b.c("Data-Sync", " dataV2.strengthCourseData = " + sportRecordV2.getStrengthCourseData());
                }
                this.n.b(str, sportRecordData, sportRecordV2);
            } catch (Throwable th) {
                f2b.o("Data-Sync", "On save sport record error=" + th);
            }
        }
        O();
        q(1);
    }

    public final void M() {
        Handler handler = this.m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final void N() {
        f2b.o("Data-Sync", "Register file listener, uri=" + G());
        u6k.g().e(G(), this.r);
        f2b.o("Data-Sync", "Send request sport record rpt file msg, file_name:" + this.t);
        this.c.K(new MessageEvent(4, 2, FitnessProto$StringRequest.newBuilder().setValue(this.t).build().toByteArray()));
        B(60000, "Request rpt file=" + this.t);
    }

    public final void O() {
        f2b.o("Data-Sync", "Unregister file listener, uri=" + G());
        u6k.g().m(G(), this.r);
    }

    @Override // com.oplus.aiunit.vision.gy4
    public synchronized void w() {
        try {
            if (this.d) {
                return;
            }
            this.d = true;
            if (k()) {
                this.r = new a();
                N();
            } else {
                q(2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
