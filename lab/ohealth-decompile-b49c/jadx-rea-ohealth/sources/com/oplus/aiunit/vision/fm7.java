package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.protocol.file.FileProto$FileListRequest;
import com.heytap.health.protocol.file.FileProto$FileListResponse;
import com.heytap.health.protocol.file.FileProto$FileRequest;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.un4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.List;

/* loaded from: classes8.dex */
public class fm7 extends gy4 {
    public final int l;
    public final String m;
    public final String o;
    public List<String> p;
    public b q;
    public Handler r;
    public String u;
    public int n = -1;
    public boolean s = true;
    public final Runnable t = new Runnable() { // from class: com.oplus.aiunit.vision.am7
        @Override // java.lang.Runnable
        public final void run() {
            this.i.L();
        }
    };
    public un4.a v = new a();

    public class a implements un4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void a(String str, yn7 yn7Var) {
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void b(final String str, final yn7 yn7Var) {
            gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.dm7
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.f(str, yn7Var);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void c(final String str, final yn7 yn7Var) {
            gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.em7
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.g(str, yn7Var);
                }
            });
        }

        public final /* synthetic */ void f(String str, yn7 yn7Var) {
            fm7.this.O(str, yn7Var);
        }

        public final /* synthetic */ void g(String str, yn7 yn7Var) {
            fm7.this.M(str, yn7Var);
        }
    }

    public interface b {
        void a(String str, String str2);
    }

    public fm7(int i, String str, String str2) {
        this.l = i;
        this.m = str;
        this.o = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str, yn7 yn7Var) {
        R();
        if (yn7Var.a() != 0) {
            f2b.o("Data-Sync", "FileDataFetcher fetch fail, fileName=" + yn7Var.b());
            P(2);
            return;
        }
        this.u = E(yn7Var.b());
        if (this.c.C(yn7Var.h(), this.u)) {
            f2b.o("Data-Sync", "FileDataFetcher Accept file success, fileName=" + yn7Var.b());
            D(j(yn7Var.c(), this.e));
            return;
        }
        P(2);
        f2b.o("Data-Sync", "FileDataFetcher Accept file fail, fileName=" + yn7Var.b());
    }

    public final void D(int i) {
        if (this.r == null) {
            this.r = new Handler(Looper.getMainLooper());
        }
        this.r.removeCallbacksAndMessages(null);
        this.r.postDelayed(this.t, i);
    }

    public final String E(String str) {
        String str2 = this.o + str;
        File file = new File(str2);
        int i = 1;
        while (file.isFile() && file.exists()) {
            file = new File(str2 + "_" + i);
            i++;
        }
        return file.getAbsolutePath();
    }

    public final void F(String str) {
        this.c.M(new MessageEvent(26, 1, FileProto$FileRequest.newBuilder().setName(str).setUri(this.m).setServiceId(26).build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.cm7
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                f2b.o("Data-Sync", "FileDataFetcher send fetch file msg result=" + aVar.a());
            }
        });
        this.c.D(this.m, this.v);
        D(60000);
    }

    public final void G() {
        this.c.M(new MessageEvent(26, 2, FileProto$FileListRequest.newBuilder().setFileType(this.l).build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.zl7
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                this.i.K(aVar);
            }
        });
    }

    public final void H() {
        int i = this.n + 1;
        this.n = i;
        if (i < this.p.size()) {
            F(this.p.get(this.n));
        } else {
            q(1);
            this.c.O(this.m, this.v);
        }
    }

    public final boolean I() {
        int i;
        List<String> list = this.p;
        return list != null && list.size() > 0 && (i = this.n) >= 0 && i < this.p.size();
    }

    public final /* synthetic */ void K(final jjc.a aVar) {
        gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.bm7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.J(aVar);
            }
        });
    }

    public final /* synthetic */ void L() {
        P(5);
    }

    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void J(jjc.a aVar) {
        if (!aVar.e()) {
            f2b.o("Data-Sync", "FileDataFetcher load file list fail, fileType=" + this.l);
            q(aVar.f() ? 5 : 2);
            return;
        }
        FileProto$FileListResponse fileProto$FileListResponseQ = Q(aVar.d().getData());
        if (fileProto$FileListResponseQ == null || fileProto$FileListResponseQ.getFileNameCount() <= 0) {
            f2b.o("Data-Sync", "FileDataFetcher file list is empty");
            q(1);
            return;
        }
        this.p = fileProto$FileListResponseQ.getFileNameList();
        f2b.o("Data-Sync", "FileDataFetcher file list=" + this.p);
        H();
    }

    public final void O(String str, yn7 yn7Var) {
        R();
        if (yn7Var.a() != 0) {
            P(2);
            f2b.g("Data-Sync", "FileDataFetcher onFileTransferCompleted error, code=" + yn7Var.a() + ", fileName=" + yn7Var.b());
            return;
        }
        f2b.o("Data-Sync", "FileDataFetcher receive file success, fileName=" + yn7Var.b() + ", fileSize=" + yn7Var.c());
        t(true);
        b bVar = this.q;
        if (bVar != null) {
            bVar.a(this.u, str);
        }
        this.c.O(this.m, this.v);
        H();
    }

    public final void P(int i) {
        if (this.s || !I()) {
            q(i);
            this.c.O(this.m, this.v);
            return;
        }
        f2b.o("Data-Sync", "On Receive File Error, code=" + i + ", fetch next file");
        H();
    }

    public final FileProto$FileListResponse Q(byte[] bArr) {
        try {
            return FileProto$FileListResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("Data-Sync", "parseFileList: ex " + e);
            return null;
        }
    }

    public final void R() {
        Handler handler = this.r;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void S(b bVar) {
        this.q = bVar;
    }

    @Override // com.oplus.aiunit.vision.gy4
    public void w() {
        if (this.d) {
            return;
        }
        if (!k()) {
            q(2);
        } else {
            this.d = true;
            G();
        }
    }
}
