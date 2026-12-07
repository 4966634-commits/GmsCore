package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.colorconnect.transfer.bean.FileListTaskProcess;
import java.io.File;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class ulp {
    public to7 a;

    public static class a {
        public static final ulp a = new ulp();
    }

    public static /* synthetic */ boolean b(FileListTaskProcess fileListTaskProcess) {
        return fileListTaskProcess.i() != FileListTaskProcess.FileStatus.ONE_START;
    }

    public static /* synthetic */ void e(Throwable th) {
        hnp.g("WfFileTransfer", "sendFileWithTaskId " + th);
        if (TextUtils.equals(th.getMessage(), "ERROR_FT_USER_CANCEL")) {
            return;
        }
        frf.a(9);
    }

    public static ulp g() {
        return a.a;
    }

    public ocd<String> f(String str) {
        return this.a.g(str);
    }

    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final pn7 m(@NonNull List<String> list, t51 t51Var, pn7 pn7Var) throws Throwable {
        String strB = pn7Var.b();
        String strC = pn7Var.c();
        if ("WF://memory".equals(strC) && list.indexOf(strB) == 0) {
            strC = "WF://memory/start";
        }
        boolean zEquals = "WF://custom".equals(strC);
        Proto.DeviceInfo deviceInfoD = t51Var.d();
        String str = t51Var.i().j(zEquals) + q6b.a(strB);
        String str2 = str + ".bmp";
        String str3 = str + ".jpg";
        String strO = t51Var.i().o(zEquals, q6b.a(strB) + ".jpg");
        Bitmap bitmapDecodeFile = (zEquals && new File(strO).exists()) ? BitmapFactory.decodeFile(strO) : jn1.c(strB, deviceInfoD.getScreenWidth(), deviceInfoD.getScreenHeight());
        jn1.q(bitmapDecodeFile, str2);
        jn1.r(bitmapDecodeFile, str3);
        jp7.g(strO);
        return new pn7(strB, str2, strC);
    }

    public boolean i() {
        return this.a.j("WF://custom");
    }

    public boolean j() {
        return this.a.j("WF://memory");
    }

    public boolean k() {
        return this.a.j("WF://custom") || this.a.j("WF://memory");
    }

    public boolean l() {
        return this.a.j("WF://outfit/addStyle");
    }

    public final /* synthetic */ void n(String str, vfl vflVar, FileListTaskProcess fileListTaskProcess) throws Throwable {
        if (fileListTaskProcess.i() == FileListTaskProcess.FileStatus.ONE_FINISH) {
            o(str, vflVar, fileListTaskProcess);
        }
    }

    public final void o(@NonNull String str, vfl vflVar, FileListTaskProcess fileListTaskProcess) throws Throwable {
        String str2 = q6b.a(fileListTaskProcess.h()) + ".jpg";
        boolean zEquals = "WF://custom".equals(str);
        String strI = vflVar.i(zEquals);
        String str3 = vflVar.j(zEquals) + str2;
        jp7.c(strI, new File(str3), true);
        jp7.g(str3.replace(".jpg", ".bmp"));
    }

    public f28<FileListTaskProcess> p(final t51 t51Var, @NonNull final List<String> list, @NonNull final String str) {
        final vfl vflVarI = t51Var.i();
        return this.a.q(str, list, new g98() { // from class: com.oplus.aiunit.vision.flp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.m(list, t51Var, (pn7) obj);
            }
        }).f(new vse() { // from class: com.oplus.aiunit.vision.hlp
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ulp.b((FileListTaskProcess) obj);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.jlp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.n(str, vflVarI, (FileListTaskProcess) obj);
            }
        });
    }

    public ocd<Integer> q(String str, String str2) {
        return r(str, str2).e0(new g98() { // from class: com.oplus.aiunit.vision.dlp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Integer.valueOf(((zn7) obj).b());
            }
        });
    }

    public ocd<zn7> r(String str, String str2) {
        return this.a.o(str, str2).C(new a04() { // from class: com.oplus.aiunit.vision.llp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ulp.e((Throwable) obj);
            }
        });
    }

    public ulp() {
        this.a = to7.i();
    }
}
