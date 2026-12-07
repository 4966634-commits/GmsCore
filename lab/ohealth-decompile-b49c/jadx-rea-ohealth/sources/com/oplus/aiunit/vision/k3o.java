package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.ExoPlayer;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.google.gson.Gson;
import com.heytap.log.core.LoganModel;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.nx.obus.TaskStatisicsBean;
import com.oplus.aiunit.vision.mp7;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import l80.i;

/* loaded from: classes2.dex */
public class k3o {
    public l80.i c;
    public i e;
    public String f;
    public ss9 g;
    public lt9 h;
    public qm6 i;
    public kji j;
    public mw9 k;
    public com.heytap.log.a l;
    public String m;
    public pa6 s;
    public HandlerThread u;
    public boolean v;
    public final String a = "UpMgr";
    public long b = 0;
    public int d = 0;
    public Gson n = new Gson();
    public String o = "";
    public String p = "";
    public String q = "";
    public String r = "";
    public int t = 0;

    public class a implements mp7.c {
        public final /* synthetic */ j a;

        public a(j jVar) {
            this.a = jVar;
        }

        @Override // com.oplus.aiunit.vision.mp7.c
        public void a(int i, String str) {
            k3o.this.P(this.a, i, str);
        }

        @Override // com.oplus.aiunit.vision.mp7.c
        public void b(int i, File file) {
            if (k3o.this.l.C()) {
                k3o.this.l.g("UpMgr", "FileZipper file length : " + file.length());
            }
            k3o.this.r(this.a, i, file);
        }
    }

    public class b implements LoganModel.a {
        public final /* synthetic */ d a;

        public class a implements mp7.c {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.mp7.c
            public void a(int i, String str) throws NumberFormatException {
                long j = Long.parseLong(b.this.a.f);
                b bVar = b.this;
                k3o.this.l.D(k3o.this.l.m(), "sdk_report_task", new TaskStatisicsBean(1, j, bVar.a.a, k3o.this.l.p().A(), i, str, 0L));
                b bVar2 = b.this;
                k3o.this.C(bVar2.a, i, str);
            }

            @Override // com.oplus.aiunit.vision.mp7.c
            public void b(int i, File file) {
                b bVar = b.this;
                k3o.this.t(bVar.a, i, file);
            }
        }

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // com.heytap.log.core.LoganModel.a
        public void onComplete() throws InterruptedException, IOException {
            try {
                Thread.sleep(500L);
                d dVar = this.a;
                mp7.e(dVar.c, dVar.d, k3o.this.c.v(), k3o.this.c.c(), k3o.this.f, this.a.f, k3o.this.i.j(), new a());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
    }

    public static class c {
    }

    public static class d {
        public String a;
        public String b;
        public long c;
        public long d;
        public boolean e;
        public String f;
        public String g;
        public String h;
        public String i;
    }

    public static class e {
        public String a;
        public int b;
        public String c;
        public String d;

        public e(String str, int i, String str2, String str3) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = str3;
        }
    }

    public static class f {
    }

    public static class g {
        public String a;
        public String b;
        public long c;
        public long d;
        public boolean e;
        public String f;
        public String g;

        public g(String str, long j, long j2, boolean z, String str2, String str3) {
            this.a = str;
            this.c = j;
            this.d = j2;
            this.e = z;
            this.f = str2;
            this.b = str3;
        }
    }

    public interface h {
        void a(String str);

        void b(TraceConfigDto traceConfigDto);
    }

    public class i extends Handler {
        public l80.i a;

        public i(Looper looper, l80.i iVar) {
            super(looper);
            this.a = iVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws InterruptedException, NumberFormatException {
            super.handleMessage(message);
            if (message.obj == null || k3o.this.l == null) {
                return;
            }
            l80.i iVar = this.a;
            if (iVar == null || iVar.C() == null || this.a.C().a()) {
                Object obj = message.obj;
                if (obj instanceof d) {
                    k3o.this.D((d) obj);
                    return;
                }
                if (obj instanceof j) {
                    k3o.this.l.h("UpMgr", "本地的打捞任务和opush任务");
                    j jVar = (j) message.obj;
                    k3o.this.l.h("UpMgr", "UploadMultiBody:" + jVar + " MultiConfMgr:" + k3o.this.l.q());
                    if (jVar != null && !TextUtils.isEmpty(jVar.f) && k3o.this.l.q() != null) {
                        long j = Long.parseLong(jVar.f);
                        ckc ckcVarQ = k3o.this.l.q();
                        if (ckcVarQ != null) {
                            k3o.this.l.h("UpMgr", "isLocalTaskTraceId:" + ckcVarQ.m(j));
                            if (ckcVarQ.m(j)) {
                                k3o.this.Q(jVar);
                                return;
                            }
                        }
                    }
                } else if (obj instanceof c) {
                    k3o.this.l.g("UpMgr", "CheckWhetherUploadBody Mgr:" + k3o.this.l.q());
                    if (k3o.this.l.q() != null) {
                        k3o.this.l.q().b();
                    }
                }
                if (k3o.this.l.o() != null && k3o.this.l.o().z()) {
                    if (message.obj instanceof f) {
                        if (k3o.this.l.q() != null && k3o.this.l.n() != null) {
                            boolean zT = k3o.this.l.q().t();
                            k3o.this.l.h("UpMgr", "配置是否有变更 : " + zT);
                            k3o.this.l.q().h(0L);
                        }
                        k3o.this.l.h("UpMgr", "检查配置是否有更新 !");
                        k3o.this.K(60000L);
                        return;
                    }
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof j) {
                    k3o.this.Q((j) obj2);
                    return;
                }
                if (obj2 instanceof k) {
                    if (k3o.this.s != null) {
                        k3o.this.s.a();
                    }
                    if (k3o.this.l.n() != null && k3o.this.l.n().a()) {
                        k kVar = (k) message.obj;
                        k3o.this.s(kVar.a, kVar.b, ll0.b());
                        return;
                    }
                    k3o.this.l.g("UpMgr", "check times have already used , no time left !");
                    k3o.this.l.g("UpMgr", "start check all tasks directly !");
                    if (k3o.this.l.q() != null) {
                        k3o.this.l.q().b();
                        return;
                    }
                    return;
                }
                if (obj2 instanceof e) {
                    k3o.this.u((e) obj2);
                    return;
                }
                if (obj2 instanceof c) {
                    k3o.this.l.g("UpMgr", "CheckWhetherUploadBody mCheckUploadTime：" + k3o.this.t + " Mgr:" + k3o.this.l.q());
                    if (k3o.this.l.q() == null || k3o.h(k3o.this) <= 3) {
                        return;
                    }
                    k3o.this.t = 0;
                    k3o.this.l.q().t();
                    k3o.this.l.q().h(0L);
                }
            }
        }
    }

    public static class j extends g {
        public j(String str, long j, long j2, boolean z, String str2, String str3) {
            super(str, j, j2, z, str2, str3);
        }

        public String toString() {
            return "UploadMultiBody{business='" + this.a + "', subType='" + this.b + "', startTime=" + this.c + ", endTime=" + this.d + ", useWifi=" + this.e + ", traceId='" + this.f + "', tracePkg='" + this.g + "', uploadCheckerListener=" + ((Object) null) + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public class k {
        public String a;
        public h b;

        public k(String str) {
            this.a = str;
        }

        public void a(h hVar) {
            this.b = hVar;
        }
    }

    public interface l {
    }

    public k3o(l80.i iVar, qm6 qm6Var, kji kjiVar, com.heytap.log.a aVar) {
        this.f = null;
        this.i = new qm6();
        if (iVar == null) {
            aVar.j("UpMgr", "init UploadManager fail, logConfig is null");
            return;
        }
        this.c = iVar;
        this.l = aVar;
        this.f = this.c.B() + File.separator + ".zip";
        this.h = iVar.t();
        this.i = qm6Var;
        this.j = kjiVar;
        if (kjiVar == null) {
            this.j = new kji(null);
        }
        this.k = this.j;
        this.s = new pa6(aVar);
        x(iVar);
        this.m = "/data" + Environment.getDataDirectory().getAbsolutePath() + "/" + this.c.f().getPackageName() + "/databases";
    }

    public static /* synthetic */ int h(k3o k3oVar) {
        int i2 = k3oVar.t;
        k3oVar.t = i2 + 1;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0 A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010e A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012c A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b A[Catch: all -> 0x0059, Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:8:0x0019, B:10:0x0036, B:12:0x0051, B:17:0x005f, B:19:0x0067, B:21:0x0071, B:63:0x0145, B:65:0x014b, B:22:0x007c, B:23:0x007f, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009d, B:31:0x00a5, B:32:0x00ac, B:34:0x00b4, B:35:0x00bb, B:37:0x00c3, B:38:0x00ca, B:40:0x00d2, B:41:0x00d9, B:43:0x00e1, B:44:0x00e8, B:46:0x00f0, B:47:0x00f7, B:49:0x00ff, B:50:0x0106, B:52:0x010e, B:53:0x0115, B:55:0x011d, B:56:0x0124, B:58:0x012c, B:59:0x0133, B:61:0x013b, B:62:0x0142), top: B:80:0x0019, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TraceConfigDto> A(Context context, l3d l3dVar) {
        int columnIndex;
        int columnIndex2;
        int columnIndex3;
        int columnIndex4;
        int columnIndex5;
        int columnIndex6;
        int columnIndex7;
        int columnIndex8;
        int columnIndex9;
        int columnIndex10;
        int columnIndex11;
        int columnIndex12;
        int columnIndex13;
        Cursor cursorRawQuery = null;
        if (l3dVar.a() != 200) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File fileB = l3dVar.b();
        if (fileB == null) {
            return arrayList;
        }
        try {
            try {
                cl8.b(cl8.c(cl8.a(fileB)), this.m, "usetrace.db");
                cursorRawQuery = cn4.b(this.m).rawQuery("select * from usertrace_config", null);
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        TraceConfigDto traceConfigDto = new TraceConfigDto();
                        traceConfigDto.setBusiness(this.l.p().c());
                        int columnIndex14 = cursorRawQuery.getColumnIndex("data1");
                        if (columnIndex14 != -1) {
                            traceConfigDto.setTraceId(cursorRawQuery.getLong(columnIndex14));
                        }
                        int columnIndex15 = cursorRawQuery.getColumnIndex("data2");
                        if (columnIndex15 != -1) {
                            String string = cursorRawQuery.getString(columnIndex15);
                            if (TextUtils.isEmpty(string)) {
                                this.l.j("UpMgr", "warning , platform download empty id");
                            } else {
                                traceConfigDto.setEncryClientId(string);
                                columnIndex = cursorRawQuery.getColumnIndex("data3");
                                if (columnIndex != -1) {
                                    traceConfigDto.setForce(cursorRawQuery.getInt(columnIndex));
                                }
                                columnIndex2 = cursorRawQuery.getColumnIndex("data4");
                                if (columnIndex2 != -1) {
                                    traceConfigDto.setTracePkg(cursorRawQuery.getString(columnIndex2));
                                }
                                columnIndex3 = cursorRawQuery.getColumnIndex("data5");
                                if (columnIndex3 != -1) {
                                    traceConfigDto.setBeginTime(cursorRawQuery.getLong(columnIndex3));
                                }
                                columnIndex4 = cursorRawQuery.getColumnIndex("data6");
                                if (columnIndex4 != -1) {
                                    traceConfigDto.setEndTime(cursorRawQuery.getLong(columnIndex4));
                                }
                                columnIndex5 = cursorRawQuery.getColumnIndex("data7");
                                if (columnIndex5 != -1) {
                                    traceConfigDto.setExactMatchTracePkg(cursorRawQuery.getInt(columnIndex5));
                                }
                                columnIndex6 = cursorRawQuery.getColumnIndex("data8");
                                if (columnIndex6 != -1) {
                                    traceConfigDto.setLevel(cursorRawQuery.getInt(columnIndex6));
                                }
                                columnIndex7 = cursorRawQuery.getColumnIndex("data9");
                                if (columnIndex7 != -1) {
                                    traceConfigDto.setConsole(cursorRawQuery.getInt(columnIndex7));
                                }
                                columnIndex8 = cursorRawQuery.getColumnIndex("data10");
                                if (columnIndex8 != -1) {
                                    traceConfigDto.setMaxLogSize(cursorRawQuery.getInt(columnIndex8));
                                }
                                columnIndex9 = cursorRawQuery.getColumnIndex("data11");
                                if (columnIndex9 != -1) {
                                    traceConfigDto.setTimesPerDay(cursorRawQuery.getInt(columnIndex9));
                                }
                                columnIndex10 = cursorRawQuery.getColumnIndex("data12");
                                if (columnIndex10 != -1) {
                                    traceConfigDto.setQueueSize(cursorRawQuery.getInt(columnIndex10));
                                }
                                columnIndex11 = cursorRawQuery.getColumnIndex("data13");
                                if (columnIndex11 != -1) {
                                    traceConfigDto.setSample(cursorRawQuery.getInt(columnIndex11));
                                }
                                columnIndex12 = cursorRawQuery.getColumnIndex("data14");
                                if (columnIndex12 != -1) {
                                    traceConfigDto.setKeyWords(cursorRawQuery.getString(columnIndex12));
                                }
                                columnIndex13 = cursorRawQuery.getColumnIndex("data15");
                                if (columnIndex13 != -1) {
                                    traceConfigDto.setCommons(cursorRawQuery.getString(columnIndex13));
                                }
                                arrayList.add(traceConfigDto);
                            }
                        } else {
                            columnIndex = cursorRawQuery.getColumnIndex("data3");
                            if (columnIndex != -1) {
                            }
                            columnIndex2 = cursorRawQuery.getColumnIndex("data4");
                            if (columnIndex2 != -1) {
                            }
                            columnIndex3 = cursorRawQuery.getColumnIndex("data5");
                            if (columnIndex3 != -1) {
                            }
                            columnIndex4 = cursorRawQuery.getColumnIndex("data6");
                            if (columnIndex4 != -1) {
                            }
                            columnIndex5 = cursorRawQuery.getColumnIndex("data7");
                            if (columnIndex5 != -1) {
                            }
                            columnIndex6 = cursorRawQuery.getColumnIndex("data8");
                            if (columnIndex6 != -1) {
                            }
                            columnIndex7 = cursorRawQuery.getColumnIndex("data9");
                            if (columnIndex7 != -1) {
                            }
                            columnIndex8 = cursorRawQuery.getColumnIndex("data10");
                            if (columnIndex8 != -1) {
                            }
                            columnIndex9 = cursorRawQuery.getColumnIndex("data11");
                            if (columnIndex9 != -1) {
                            }
                            columnIndex10 = cursorRawQuery.getColumnIndex("data12");
                            if (columnIndex10 != -1) {
                            }
                            columnIndex11 = cursorRawQuery.getColumnIndex("data13");
                            if (columnIndex11 != -1) {
                            }
                            columnIndex12 = cursorRawQuery.getColumnIndex("data14");
                            if (columnIndex12 != -1) {
                            }
                            columnIndex13 = cursorRawQuery.getColumnIndex("data15");
                            if (columnIndex13 != -1) {
                            }
                            arrayList.add(traceConfigDto);
                        }
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                }
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
                cn4.a();
                return arrayList;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            cn4.a();
            throw th;
        }
    }

    public final void B(d dVar, int i2, String str) {
        if (this.h == null) {
            this.l.j("report_log_info", "upload code error : HttpDelegate is null");
            return;
        }
        if (dVar == null) {
            this.l.j("report_log_info", "upload code error : UploadBody is null");
            return;
        }
        try {
            String strK = TextUtils.isEmpty(this.c.A()) ? ll0.k(ll0.b()) : this.c.A();
            if (S(this.c)) {
                this.o = v(y(this.c));
                String strW = w(z(this.c.u()));
                this.p = strW;
                String strF = com.heytap.log.b.f(dVar.a, dVar.f, "", i2, str, dVar.b, strK, dVar.g, dVar.h, dVar.d, this.f, dVar.i, this.j, this.c, this.o, strW);
                if (this.l.C()) {
                    this.l.g("UpMgr", "reportUpload Error Code: " + strF);
                }
                k3d k3dVar = new k3d();
                k3dVar.l(strF);
                this.h.a(k3dVar);
            }
        } catch (Exception e2) {
            this.l.j("report_log_info", "upload code error:" + e2);
        }
    }

    public final void C(d dVar, int i2, String str) {
        mp7.c(this.f);
        if (this.d >= 3) {
            this.j.r("report_log_info", "report upload failed");
            this.d = 0;
            B(dVar, i2, str);
            return;
        }
        bin binVarZ = this.c.z();
        if (binVarZ == null || !binVarZ.c()) {
            int i3 = this.d + 1;
            this.d = i3;
            H(dVar, i3 * 2000);
        } else {
            long jA = binVarZ.a() * 1000;
            int i4 = this.d + 1;
            this.d = i4;
            H(dVar, ((int) jA) * i4);
        }
    }

    public final void D(d dVar) {
        if (dVar.e && !fa1.e()) {
            this.j.r("report_log_info", "upload task need wifi connect");
            C(dVar, -121, "upload task need wifi connect");
            return;
        }
        try {
            ss9 ss9Var = this.g;
            if (ss9Var != null) {
                ss9Var.flush(new b(dVar));
            }
        } catch (Exception e2) {
            C(dVar, -1, e2.toString());
        }
    }

    public final void E(i2h i2hVar) {
        this.d = 0;
        mp7.c(this.f);
    }

    public void F(j jVar, long j2) {
        this.l.g("UpMgr", "sendMessageForMultiUpload:" + this.v);
        if (this.v) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = jVar;
            this.e.sendMessageDelayed(messageObtain, j2);
        }
    }

    public void G(String str, h hVar) {
        if (this.v) {
            if (this.l.o() != null && this.l.o().z()) {
                this.l.g("UpMgr", "kit 模式不发起cdn请求");
                return;
            }
            Message messageObtain = Message.obtain();
            k kVar = new k(str);
            kVar.a(hVar);
            messageObtain.obj = kVar;
            pa6 pa6Var = this.s;
            if (pa6Var == null || !pa6Var.d(this.e, messageObtain)) {
                this.l.g("UpMgr", "不需要离散，走原有默认逻辑");
                if (TextUtils.isEmpty(this.o) && TextUtils.isEmpty(this.p)) {
                    this.e.sendMessageDelayed(messageObtain, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                } else {
                    this.e.sendMessage(messageObtain);
                }
            }
        }
    }

    public void H(d dVar, int i2) {
        if (this.v) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = dVar;
            this.e.sendMessageDelayed(messageObtain, i2);
        }
    }

    public void I() {
        if (this.v) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > this.b + 15000) {
                this.b = jCurrentTimeMillis;
                Message messageObtain = Message.obtain();
                messageObtain.obj = new c();
                this.e.sendMessageDelayed(messageObtain, 0L);
            }
        }
    }

    public final void J(String str) {
        if (this.v) {
            e eVar = new e(str, 1, "new config save to database", "");
            Message messageObtain = Message.obtain();
            messageObtain.obj = eVar;
            this.e.sendMessage(messageObtain);
        }
    }

    public void K(long j2) {
        if (this.v) {
            f fVar = new f();
            Message messageObtain = Message.obtain();
            messageObtain.obj = fVar;
            this.e.sendMessageDelayed(messageObtain, j2);
        }
    }

    public void L(ss9 ss9Var) {
        if (ss9Var != null) {
            this.g = ss9Var;
        }
    }

    public void M(l lVar) {
    }

    public final void N() {
        mp7.c(this.f);
        String strG = this.i.g(this.c);
        if (TextUtils.isEmpty(strG) || !strG.contains("kws")) {
            return;
        }
        mp7.c(strG);
    }

    public final void O(g gVar, int i2, String str) {
        if (this.h == null) {
            this.l.j("upload_log_info", "upload code error : HttpDelegate is null");
            return;
        }
        if (gVar == null) {
            this.l.j("upload_log_info", "upload code error : UploadBody is null");
            return;
        }
        try {
            String strK = TextUtils.isEmpty(this.c.A()) ? ll0.k(ll0.b()) : this.c.A();
            if (S(this.c)) {
                this.o = v(y(this.c));
                String strW = w(z(this.c.u()));
                this.p = strW;
                String strH = com.heytap.log.b.h(gVar.a, gVar.f, "", i2, str, gVar.b, strK, this.c, this.o, strW);
                if (this.l.C()) {
                    this.l.g("NearX-Log", "upload Error Code: " + strH);
                }
                k3d k3dVar = new k3d();
                k3dVar.l(strH);
                l3d l3dVarA = this.h.a(k3dVar);
                if (!this.l.C() || l3dVarA == null) {
                    return;
                }
                this.l.g("NearX-Log", "upload Error resp Code: " + l3dVarA.a());
            }
        } catch (Exception e2) {
            this.l.j("upload_log_info", "upload code error:" + e2.toString());
        }
    }

    public final void P(j jVar, int i2, String str) {
        mp7.c(this.f);
        if (i2 == -101) {
            this.l.q().o(Long.parseLong(jVar.f));
        }
        if (this.d >= 3 || i2 == -101) {
            this.l.H("upload_log_info", "upload failed");
            this.d = 0;
            O(jVar, i2, str);
            TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(Long.parseLong(jVar.f), jVar.a, jVar.g, i2, str, 0L, i2);
            com.heytap.log.a aVar = this.l;
            aVar.D(aVar.m(), "sdk_report_task", taskStatisicsBean);
            if (-110 == i2) {
                this.l.q().o(Long.parseLong(jVar.f));
                return;
            }
            return;
        }
        bin binVarZ = this.c.z();
        if (binVarZ == null || !binVarZ.c()) {
            int i3 = this.d + 1;
            this.d = i3;
            F(jVar, i3 * ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            return;
        }
        long jA = binVarZ.a();
        long j2 = 1000 * jA;
        int i4 = this.d + 1;
        this.d = i4;
        if (-110 == i2) {
            j2 = 5000 * jA;
        }
        F(jVar, j2 * i4);
    }

    public final void Q(j jVar) throws InterruptedException {
        this.l.h("UpMgr", "uploadMultiFile body:" + jVar);
        this.l.h("UpMgr", "isWifiStatusConnect:" + fa1.e());
        if (jVar.e && !fa1.e()) {
            this.l.H("upload_log_info", "upload task need wifi connect");
            P(jVar, -121, "upload task need wifi connect");
            return;
        }
        try {
            ss9 ss9Var = this.g;
            if (ss9Var != null) {
                ss9Var.b();
            }
            this.c.l();
            Thread.sleep(500L);
            boolean zN = this.l.q().n(Long.parseLong(jVar.f));
            this.l.h("UpMgr", "isValid:" + zN);
            if (zN) {
                if (this.l.C()) {
                    this.l.g("UpMgr", "makeUploadFiles body.startTime : " + jVar.c);
                    this.l.g("UpMgr", "makeUploadFiles body.endTime : " + jVar.d);
                }
                TraceConfigDto traceConfigDtoI = this.l.q().i(Long.parseLong(jVar.f));
                if (traceConfigDtoI == null) {
                    this.l.g("UpMgr", "makeUploadFiles bodyDto is null ");
                    return;
                }
                jVar.g = jVar.g;
                long maxLogSize = traceConfigDtoI.getMaxLogSize() * 1048576;
                if (maxLogSize < 1048576) {
                    maxLogSize = 10485760;
                }
                if (this.l.C()) {
                    this.l.g("UpMgr", "makeUploadFiles zipMax : " + maxLogSize);
                    this.l.g("UpMgr", "makeUploadFiles log file direction : " + this.i.h(this.c, traceConfigDtoI));
                    this.l.g("UpMgr", "makeUploadFiles zipLogPath file direction : " + this.f);
                }
                mp7.f(this.c.c(), jVar.c, jVar.d, this.i.h(this.c, traceConfigDtoI), this.f, jVar.f, maxLogSize, new a(jVar));
            }
        } catch (Exception e2) {
            this.l.j("UpMgr", e2.toString());
            P(jVar, -1, e2.toString());
        }
    }

    public final void R() {
        this.d = 0;
        mp7.c(this.f);
        String strG = this.i.g(this.c);
        if (TextUtils.isEmpty(strG) || !strG.contains("kws")) {
            return;
        }
        mp7.c(strG);
    }

    public final boolean S(l80.i iVar) {
        if (iVar.g() != null && !TextUtils.isEmpty(iVar.g().a())) {
            return true;
        }
        iVar.m();
        if (iVar.u() == null) {
            return false;
        }
        i.e eVarU = iVar.u();
        return (TextUtils.isEmpty(eVarU.a()) && TextUtils.isEmpty(eVarU.getGuid()) && TextUtils.isEmpty(eVarU.b())) ? false : true;
    }

    public final List<TraceConfigDto> q(List<TraceConfigDto> list) {
        String strB;
        if (list == null || list.size() == 0) {
            if (this.l.q() != null) {
                this.l.q().e();
            }
            return null;
        }
        String strK = TextUtils.isEmpty(this.c.A()) ? ll0.k(ll0.b()) : this.c.A();
        ArrayList arrayList = new ArrayList();
        try {
            String strB2 = "";
            if (this.c.g() != null) {
                strB = z.b(com.heytap.log.b.b, this.c.g().a() == null ? "" : this.c.g().a());
            } else {
                this.c.m();
                this.l.H("UpMgr", "ImeiProvider is null");
                strB = z.b(com.heytap.log.b.b, "");
            }
            if (this.c.u() == null) {
                this.l.H("UpMgr", "OpenIdProvider is null, can not match task");
                return null;
            }
            String strB3 = z.b(com.heytap.log.b.b, this.c.u().a() == null ? "" : this.c.u().a());
            String strB4 = z.b(com.heytap.log.b.b, this.c.u().getGuid() == null ? "" : this.c.u().getGuid());
            int[] iArr = com.heytap.log.b.b;
            if (this.c.u().b() != null) {
                strB2 = this.c.u().b();
            }
            String strB5 = z.b(iArr, strB2);
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB3) && TextUtils.isEmpty(strB4) && TextUtils.isEmpty(strB5)) {
                if (this.l.C()) {
                    this.l.j("UpMgr", "duid guid ouid can not empty");
                }
                return null;
            }
            for (TraceConfigDto traceConfigDto : list) {
                if (!traceConfigDto.getEncryClientId().contains(strB) && !traceConfigDto.getEncryClientId().contains(strB3) && !traceConfigDto.getEncryClientId().contains(strB4) && !traceConfigDto.getEncryClientId().contains(strB5)) {
                    this.l.H("UpMgr", "打捞任务ID: " + traceConfigDto.getTraceId() + " 设备ID不匹配");
                } else if (traceConfigDto.getExactMatchTracePkg() == 1 && !TextUtils.isEmpty(traceConfigDto.getTracePkg()) && !TextUtils.equals(traceConfigDto.getTracePkg(), strK)) {
                    this.l.H("UpMgr", "打捞任务ID: " + traceConfigDto.getTraceId() + traceConfigDto.getTracePkg() + " 包名不匹配");
                } else if (traceConfigDto.getExactMatchTracePkg() == 1 || TextUtils.isEmpty(traceConfigDto.getTracePkg()) || strK.contains(traceConfigDto.getTracePkg())) {
                    if (traceConfigDto.getTraceId() > -1) {
                        arrayList.add(traceConfigDto);
                    }
                }
            }
            if (arrayList.size() > 0) {
                TraceConfigDto traceConfigDto2 = (TraceConfigDto) arrayList.get(0);
                TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(traceConfigDto2.getTraceId(), this.l.p().c(), traceConfigDto2.getTracePkg(), 200, "", 0L);
                com.heytap.log.a aVar = this.l;
                aVar.D(aVar.m(), "sdk_rev_task", taskStatisicsBean);
            } else {
                this.l.H("UpMgr", "没有符合匹配的打捞任务!");
            }
            this.l.q().q(arrayList);
            if (this.l.C()) {
                this.l.g("UpMgr", "valid lastedConfigList info : " + arrayList.toString());
            }
            if (arrayList.size() == 0) {
                this.l.q().e();
            }
            return arrayList;
        } catch (Exception e2) {
            this.l.H("UpMgr", "getLastestConfig error:" + e2.getMessage());
            return null;
        }
    }

    public final synchronized void r(j jVar, int i2, File file) {
        String strK;
        try {
            this.l.j("UpMgr", "doMultiUpload body:" + jVar);
            this.l.j("UpMgr", "doMultiUpload file:" + file);
            if (this.h == null || jVar == null || file == null) {
                this.l.j("upload_log_info", "upload fail : HttpDelegate is null");
                return;
            }
            try {
                strK = TextUtils.isEmpty(this.c.A()) ? ll0.k(ll0.b()) : this.c.A();
                this.l.j("UpMgr", "verifyId:" + S(this.c));
            } catch (Exception e2) {
                P(jVar, ErrorInfo.OC_OPTION_ERROR_REQUEST_HOST, e2.toString());
                this.l.j("upload_log_info", "upload network exception:" + e2.toString());
            }
            if (S(this.c)) {
                this.o = v(y(this.c));
                String strW = w(z(this.c.u()));
                this.p = strW;
                if (TextUtils.isEmpty(strW) && TextUtils.isEmpty(this.o)) {
                    this.l.j("UpMgr", "业务提供非法ID信息，无法发起上传日志");
                    return;
                }
                String strH = com.heytap.log.b.h(jVar.a, jVar.f, file.getName(), i2, "", jVar.b, strK, this.c, this.o, this.p);
                if (this.l.C()) {
                    this.l.g("UpMgr", "+doUpload Code: " + strH);
                }
                k3d k3dVar = new k3d();
                k3dVar.l(strH);
                k3dVar.i(file);
                l3d l3dVarA = this.h.a(k3dVar);
                Log.d("UpMgr", "nxResponse.getCode() = " + l3dVarA.a() + "\n nxResponse.getMessage() = " + l3dVarA.d() + "\n nxResponse.getFile() = " + l3dVarA.b() + "\n nxResponse.getHeader() = " + l3dVarA.c());
                if (ll0.i()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("");
                    sb.append(ipl.a("uhttp:" + jVar.a + "-" + jVar.f));
                    Log.i("UpMgr", sb.toString());
                }
                if (this.l.C()) {
                    this.l.g("UpMgr", "+nxResponse Code: " + l3dVarA.a());
                }
                if (l3dVarA.a() == 200) {
                    m3d m3dVar = (m3d) this.n.fromJson(l3dVarA.d(), m3d.class);
                    this.l.g("UpMgr", "+nxResponse Status: " + m3dVar.b());
                    TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(Long.parseLong(jVar.f), jVar.a, jVar.g, m3dVar.b(), m3dVar.a(), file.length(), i2);
                    com.heytap.log.a aVar = this.l;
                    aVar.D(aVar.m(), "sdk_report_task", taskStatisicsBean);
                    switch (m3dVar.b()) {
                        case 2000:
                            this.l.q().o(Long.parseLong(jVar.f));
                            R();
                            if (this.l.C()) {
                                this.l.g("upload_log_info", "日志上传成功,具体信息 : " + m3dVar.a());
                                break;
                            }
                            break;
                        case 2001:
                        case 2002:
                        case 2003:
                            if (this.l.C()) {
                                this.l.j("upload_log_info", "traceId : " + jVar.f + " Upload failed : " + m3dVar.a());
                            }
                            this.l.q().o(Long.parseLong(jVar.f));
                            break;
                        case 2004:
                            this.l.q().o(Long.parseLong(jVar.f));
                            break;
                        case 2005:
                            P(jVar, m3dVar.b(), m3dVar.a());
                            if (this.l.C()) {
                                this.l.j("upload_log_info", "traceId : " + jVar.f + " Upload failed : " + m3dVar.a());
                                break;
                            }
                            break;
                        default:
                            this.l.q().o(Long.parseLong(jVar.f));
                            break;
                    }
                } else {
                    String str = "upload error:response code is " + l3dVarA.a() + ", msg is " + l3dVarA.d();
                    P(jVar, -110, str);
                    this.l.j("upload_log_info", "traceId : " + jVar.f + " Upload failed:" + str);
                    if (l3dVarA.a() == -1) {
                        this.l.q().o(Long.parseLong(jVar.f));
                    }
                }
                N();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void s(String str, h hVar, Context context) {
        if (this.h == null) {
            this.l.j("upload_log_info", "check upload failed : HttpDelegate is null");
            return;
        }
        try {
            this.l.q().c();
            k3d k3dVar = new k3d();
            String str2 = com.heytap.log.b.c(this.c.h(), this.c.w()) + "/usertrace/log/cdn/config/" + str;
            k3dVar.l(str2);
            k3dVar.k(new j3d().d(this.m).c("cdn.gz"));
            l3d l3dVarB = this.h.b(k3dVar);
            if (l3dVarB.c() == null || !l3dVarB.c().containsKey("hlogcfg")) {
                pa6 pa6Var = this.s;
                if (pa6Var != null) {
                    pa6Var.e(this.l, "");
                }
            } else {
                String str3 = (String) l3dVarB.c().get("hlogcfg");
                if (this.l.C()) {
                    this.l.g("UpMgr", "doMultiUploadCheckerForCdn discreate : " + str3);
                }
                pa6 pa6Var2 = this.s;
                if (pa6Var2 != null) {
                    pa6Var2.e(this.l, str3);
                }
            }
            if (ll0.i()) {
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(ipl.a("chttp:" + this.c.c()));
                Log.i("UpMgr", sb.toString());
            }
            List<TraceConfigDto> listA = A(context, l3dVarB);
            if (this.l.C()) {
                this.l.g("UpMgr", "doMultiUploadCheckerForCdn: " + str2 + " code : " + l3dVarB.a());
                com.heytap.log.a aVar = this.l;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("doMultiUploadCheckerForCdn cdnConfigDtos : ");
                sb2.append(listA);
                aVar.g("UpMgr", sb2.toString());
            }
            List<TraceConfigDto> listQ = q(listA);
            if (this.i != null && l3dVarB.a() == 200) {
                this.i.r(true);
            }
            if (listQ == null || listQ.size() <= 0) {
                if (hVar != null) {
                    hVar.a("userTraceConfigDto or device id is empty");
                    return;
                }
                return;
            }
            TraceConfigDto traceConfigDto = listQ.get(0);
            if (this.l.C()) {
                this.l.g("UpMgr", "doMultiUploadCheckerForCdn configDto : " + traceConfigDto);
            }
            qm6 qm6Var = this.i;
            if (qm6Var != null) {
                qm6Var.s(traceConfigDto);
                if (this.l.C()) {
                    this.l.g("UpMgr", "doMultiUploadCheckerForCdn effort configDto : " + traceConfigDto);
                }
            }
            if (hVar != null && traceConfigDto.getBeginTime() != 1000) {
                if (this.l.C()) {
                    this.l.v("upload_log_info", "+need upload log");
                }
                this.l.q().w(listQ);
                hVar.b(traceConfigDto);
                return;
            }
            J(traceConfigDto.getTraceId() + "");
            if (hVar != null) {
                hVar.a("userTraceConfigDto is not upload log config");
            }
        } catch (Exception e2) {
            if (hVar != null) {
                hVar.a(e2.toString());
            }
        }
    }

    public final void t(d dVar, int i2, File file) {
        int iA;
        String str;
        String str2 = this.h == null ? "report upload fail : HttpDelegate is null" : "";
        if (dVar == null) {
            str2 = "report upload fail : reportBody is null";
        }
        if (file == null) {
            str2 = "report upload fail : file is null";
        }
        if (TextUtils.isEmpty(str2)) {
            try {
                String strK = TextUtils.isEmpty(this.c.A()) ? ll0.k(ll0.b()) : this.c.A();
                if (TextUtils.isEmpty(dVar.f)) {
                    dVar.f = "0";
                }
                if (S(this.c)) {
                    this.o = v(y(this.c));
                    this.p = w(z(this.c.u()));
                    String strF = com.heytap.log.b.f(dVar.a, dVar.f, file.getName(), i2, "", dVar.b, strK, dVar.g, dVar.h, dVar.d, this.f, dVar.i, this.k, this.c, this.o, this.p);
                    if (this.l.C()) {
                        this.l.g("UpMgr", "doReportUpload Code: " + strF);
                    }
                    k3d k3dVar = new k3d();
                    k3dVar.l(strF);
                    k3dVar.i(file);
                    l3d l3dVarA = this.h.a(k3dVar);
                    if (ll0.i()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("");
                        sb.append(ipl.a("rhttp:" + this.c.c()));
                        Log.i("UpMgr", sb.toString());
                    }
                    if (l3dVarA != null && l3dVarA.a() == 200) {
                        TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(1, Long.parseLong(dVar.f), dVar.a, this.l.p().A(), l3dVarA.a(), l3dVarA.d(), file.length());
                        com.heytap.log.a aVar = this.l;
                        aVar.D(aVar.m(), "sdk_report_task", taskStatisicsBean);
                        E(new i2h(l3dVarA.a(), l3dVarA.d()));
                        return;
                    }
                    if (l3dVarA == null) {
                        str = "report upload error:response is null";
                        iA = 0;
                    } else {
                        String str3 = "report upload error:response code is " + l3dVarA.a() + ", msg is " + l3dVarA.d();
                        iA = l3dVarA.a();
                        str = str3;
                    }
                    TaskStatisicsBean taskStatisicsBean2 = new TaskStatisicsBean(1, Long.parseLong(dVar.f), dVar.a, this.l.p().A(), iA, str, file.length());
                    com.heytap.log.a aVar2 = this.l;
                    aVar2.D(aVar2.m(), "sdk_report_task", taskStatisicsBean2);
                    C(dVar, -110, str);
                }
            } catch (Exception e2) {
                TaskStatisicsBean taskStatisicsBean3 = new TaskStatisicsBean(1, Long.parseLong(dVar.f), dVar.a, this.l.p().A(), ErrorInfo.OC_OPTION_ERROR_REQUEST_HOST, e2.toString(), file.length());
                com.heytap.log.a aVar3 = this.l;
                aVar3.D(aVar3.m(), "sdk_report_task", taskStatisicsBean3);
                C(dVar, ErrorInfo.OC_OPTION_ERROR_REQUEST_HOST, e2.toString());
                this.l.j("report_log_info", "report upload network exception:" + e2.toString());
            }
        }
    }

    public final void u(e eVar) {
        if (this.h == null) {
            this.l.j("report_log_info", "upload code error : HttpDelegate is null");
            return;
        }
        if (eVar == null) {
            this.l.j("report_log_info", "upload code error : UploadBody is null");
            return;
        }
        try {
            String strG = com.heytap.log.b.g(eVar.a, eVar.b, eVar.c, this.c);
            if (this.l.C()) {
                this.l.g("report_log_info", "doStatusReportForCdn finalUrl : " + strG);
            }
            if (ll0.i()) {
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(ipl.a("shttp:" + this.c.c()));
                Log.i("UpMgr", sb.toString());
            }
            k3d k3dVar = new k3d();
            k3dVar.l(strG);
            k3dVar.j(ShareTarget.METHOD_GET);
            l3d l3dVarA = this.h.a(k3dVar);
            if (ll0.i()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(ipl.a("shttp:" + this.c.c()));
                Log.i("UpMgr", sb2.toString());
            }
            if (l3dVarA == null || l3dVarA.a() != 200) {
                this.l.j("report_log_info", "report config status failure .");
            } else {
                this.l.g("report_log_info", "report config status successfully .");
            }
        } catch (Exception e2) {
            this.l.j("report_log_info", "report upload network exception:" + e2.toString());
        }
    }

    public final String v(String str) {
        try {
            if (TextUtils.isEmpty(this.q) || !this.o.equalsIgnoreCase(str)) {
                this.q = com.heytap.log.b.d + z.b(com.heytap.log.b.b, str);
                this.o = str;
            }
            if (!TextUtils.isEmpty(this.q) && !com.heytap.log.b.d.equals(this.q)) {
                return this.q;
            }
        } catch (Exception e2) {
            this.l.j("UpMgr", "getEncryptedImei : " + e2.toString());
        }
        return str;
    }

    public final String w(String str) {
        try {
            if (TextUtils.isEmpty(this.r) || !str.equalsIgnoreCase(this.p)) {
                this.r = com.heytap.log.b.d + z.b(com.heytap.log.b.b, str);
                this.p = str;
            }
            if (!TextUtils.isEmpty(this.r) && !com.heytap.log.b.d.equals(this.r)) {
                return this.r;
            }
        } catch (Exception e2) {
            this.l.j("UpMgr", "getEncryptedOpenId : " + e2.toString());
        }
        return str;
    }

    public final void x(l80.i iVar) {
        if (this.u == null) {
            HandlerThread handlerThread = new HandlerThread("hlog_uploadthread");
            this.u = handlerThread;
            handlerThread.start();
        }
        this.e = new i(this.u.getLooper(), iVar);
        this.v = true;
    }

    public final String y(l80.i iVar) {
        if (iVar == null) {
            return "";
        }
        if (iVar.g() != null) {
            String strA = iVar.g().a();
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        iVar.m();
        return "";
    }

    public final String z(i.e eVar) {
        if (eVar == null) {
            return "";
        }
        String guid = eVar.getGuid() == null ? "" : eVar.getGuid();
        String strB = eVar.b() == null ? "" : eVar.b();
        String strA = eVar.a() != null ? eVar.a() : "";
        this.l.g("UpMgr", guid + "/" + strB + "/" + strA);
        return guid + "/" + strB + "/" + strA;
    }
}
