package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.colorconnect.client.file.bean.FileListTaskProcess;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class rlp {
    public uo7 a;

    public class a implements egd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.egd
        public void a(String str, yn7 yn7Var) {
            hnp.a("WfFileTransfer", "[onProgressChanged] --> fileTaskInfo =  " + yn7Var);
        }

        @Override // com.oplus.aiunit.vision.egd
        public void b(String str, yn7 yn7Var) {
            hnp.a("WfFileTransfer", "[onComplete] --> fileTaskInfo =  " + yn7Var);
            yxo.e().b(yn7Var.b());
        }

        @Override // com.oplus.aiunit.vision.egd
        public String c(String str, yn7 yn7Var) {
            return rlp.this.x(str, yn7Var);
        }
    }

    public class b implements egd {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.egd
        public void a(String str, yn7 yn7Var) {
            hnp.a("WfFileTransfer", "[onProgressChanged] --> fileTaskInfo =  " + yn7Var);
        }

        @Override // com.oplus.aiunit.vision.egd
        public void b(String str, yn7 yn7Var) {
            hnp.a("WfFileTransfer", "[onComplete] --> fileTaskInfo =  " + yn7Var);
        }

        @Override // com.oplus.aiunit.vision.egd
        public String c(String str, yn7 yn7Var) {
            return rlp.this.x(str, yn7Var);
        }
    }

    public static class c {
        public static final rlp a = new rlp();
    }

    public static /* synthetic */ boolean a(FileListTaskProcess fileListTaskProcess) {
        return fileListTaskProcess.i() != FileListTaskProcess.FileStatus.ONE_START;
    }

    public static /* synthetic */ boolean d(FileListTaskProcess fileListTaskProcess) {
        return fileListTaskProcess.i() != FileListTaskProcess.FileStatus.ONE_START;
    }

    public static /* synthetic */ void i(Throwable th) {
        if (TextUtils.equals(th.getMessage(), "ERROR_FT_USER_LOCKED")) {
            iin.e(jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_disconnect_error_fbe));
        } else {
            grf.a(9);
        }
    }

    public static rlp l() {
        return c.a;
    }

    public f28<FileListTaskProcess> A(final u51 u51Var, @NonNull final List<String> list, @NonNull final String str) {
        final ufl uflVarN = u51Var.n();
        return this.a.r(str, list, new g98() { // from class: com.oplus.aiunit.vision.elp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.u(list, u51Var, (qn7) obj);
            }
        }).f(new vse() { // from class: com.oplus.aiunit.vision.glp
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return rlp.d((FileListTaskProcess) obj);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.ilp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.v(str, uflVarN, (FileListTaskProcess) obj);
            }
        });
    }

    public f28<FileListTaskProcess> B(@NonNull final List<String> list, @NonNull String str) {
        return this.a.r(str, list, new g98() { // from class: com.oplus.aiunit.vision.mlp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.t(list, (qn7) obj);
            }
        }).f(new vse() { // from class: com.oplus.aiunit.vision.nlp
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return rlp.a((FileListTaskProcess) obj);
            }
        });
    }

    public ocd<Integer> C(String str, String str2) {
        return D(str, str2).e0(new g98() { // from class: com.oplus.aiunit.vision.klp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Integer.valueOf(((ao7) obj).b());
            }
        });
    }

    public ocd<ao7> D(String str, String str2) {
        return this.a.p(str, str2).C(new a04() { // from class: com.oplus.aiunit.vision.qlp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                rlp.i((Throwable) obj);
            }
        });
    }

    public ocd<String> k(String str) {
        return this.a.g(str);
    }

    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final qn7 u(@NonNull List<String> list, u51 u51Var, qn7 qn7Var) throws Throwable {
        String strB = qn7Var.b();
        String strC = qn7Var.c();
        if ("WF://memory".equals(strC) && list.indexOf(strB) == 0) {
            strC = "WF://memory/start";
        }
        boolean zEquals = "WF://custom".equals(strC);
        boolean zP = u51Var.p();
        Proto.DeviceInfo deviceInfoH = u51Var.h();
        String str = u51Var.n().g(zEquals) + p6b.b(strB);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(zP ? ".bmp" : ".jpg");
        String string = sb.toString();
        String str2 = str + ".jpg";
        String strL = u51Var.n().l(zEquals, p6b.b(strB) + ".jpg");
        Bitmap bitmapDecodeFile = (zEquals && new File(strL).exists()) ? BitmapFactory.decodeFile(strL) : in1.a(strB, deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight());
        if (((Boolean) ur5.e(deviceInfoH.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.olp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).J7());
            }
        })).booleanValue()) {
            in1.H(bitmapDecodeFile, string);
        } else if (((Boolean) ur5.e(deviceInfoH.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.plp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DeviceModel deviceModel = (DeviceModel) obj;
                return Boolean.valueOf(deviceModel.j8() || deviceModel.I7());
            }
        })).booleanValue()) {
            in1.M(bitmapDecodeFile, string);
        }
        in1.I(bitmapDecodeFile, str2);
        lp7.j(strL);
        return new qn7(strB, string, strC);
    }

    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final qn7 t(List<String> list, qn7 qn7Var) throws Exception {
        String strL;
        String strB = qn7Var.b();
        String strC = qn7Var.c();
        String strB2 = p6b.b(strB);
        if ("WF://custom".equals(strC)) {
            strL = hto.k().j();
        } else {
            if (list.indexOf(strB) == 0) {
                strC = "WF://memory/start";
            }
            strL = hto.k().l();
        }
        Bitmap bitmapH = in1.h(strB, 5120);
        if (bitmapH == null) {
            throw new Exception("bitmap invalid");
        }
        int iB = in1.B(strB);
        f2b.c("WfFileTransfer", "[addImageToWatch] degree " + iB);
        Bitmap bitmapD = in1.D(bitmapH, iB);
        String str = strL + "/" + strB2 + ".jpg";
        File file = new File(strL);
        if (!file.exists()) {
            f2b.c("WfFileTransfer", "[addImageToWatch] mkdir " + file.mkdir());
        }
        int iW = hto.k().w();
        int iV = hto.k().v();
        Bitmap bitmapO = in1.o(bitmapD, iW, iV);
        Bitmap bitmapU = in1.U(bitmapO, iW, iV);
        lp7.i(strL);
        in1.I(bitmapU, str);
        in1.C(bitmapH);
        in1.C(bitmapD);
        in1.C(bitmapO);
        in1.C(bitmapU);
        return new qn7(strB, str, strC);
    }

    public boolean o() {
        return this.a.j("WF://custom");
    }

    public boolean p() {
        return this.a.j("WF://memory");
    }

    public boolean q() {
        return this.a.j("WF://custom") || this.a.j("WF://memory");
    }

    public boolean r() {
        return this.a.j("WF://outfit/addStyle");
    }

    public boolean s(String str) {
        return this.a.j(str);
    }

    public final /* synthetic */ void v(String str, ufl uflVar, FileListTaskProcess fileListTaskProcess) throws Throwable {
        if (fileListTaskProcess.i() == FileListTaskProcess.FileStatus.ONE_FINISH) {
            w(str, uflVar, fileListTaskProcess);
        }
    }

    public final void w(@NonNull String str, ufl uflVar, FileListTaskProcess fileListTaskProcess) throws Throwable {
        String str2 = p6b.b(fileListTaskProcess.h()) + ".jpg";
        boolean zEquals = "WF://custom".equals(str);
        String strE = uflVar.e(zEquals);
        String str3 = uflVar.g(zEquals) + str2;
        lp7.d(strE, new File(str3), true);
        lp7.j(str3.replace(".jpg", ".bmp"));
    }

    public final String x(String str, yn7 yn7Var) {
        String strN;
        if ("WF://outfit".equals(yn7Var.i())) {
            strN = hto.k().c(str);
        } else {
            strN = hto.k().n();
            String str2 = strN + "/" + yn7Var.b();
            if (new File(str2).exists()) {
                hnp.b("WfFileTransfer", "[onTransferRequested] --> had exist file, file =  " + str2);
                return null;
            }
        }
        File file = new File(strN);
        if (!file.exists()) {
            hnp.g("WfFileTransfer", "[onTransferRequested] --> mkdirs " + file.mkdirs());
        }
        return strN + "/" + yn7Var.b();
    }

    public void y() {
        this.a.o("WF://outfit", new b());
    }

    public void z() {
        this.a.o("WF://preview", new a());
    }

    public rlp() {
        this.a = uo7.i();
    }
}
