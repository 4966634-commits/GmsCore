package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.datasource.cache.ContentMetadata;
import com.heytap.health.watch.colorconnect.client.file.bean.FileListTaskProcess;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class f41 {
    public final Proto.DeviceInfo a;
    public final ufl b;
    public final ConfigHolder c;
    public final u51 d;

    public f41(Proto.DeviceInfo deviceInfo) {
        this.a = deviceInfo;
        u51 u51VarJ = onp.l().j(deviceInfo);
        this.d = u51VarJ;
        this.c = u51VarJ.e();
        this.b = u51VarJ.n();
    }

    public static /* synthetic */ void a(bed bedVar, FileListTaskProcess fileListTaskProcess) {
        if (fileListTaskProcess.i() != FileListTaskProcess.FileStatus.ONE_ERROR) {
            bedVar.onNext(fileListTaskProcess.h());
            return;
        }
        if (TextUtils.equals(fileListTaskProcess.g(), "ERROR_FT_USER_LOCKED")) {
            bedVar.onError(new Throwable("ERROR_FT_USER_LOCKED"));
            return;
        }
        bedVar.onError(new Throwable("send album failed filePath " + fileListTaskProcess.h()));
    }

    public void c(boolean z) {
        File[] fileArrListFiles;
        File file = new File(this.b.j());
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if ((z && name != null && name.startsWith(ContentMetadata.KEY_CUSTOM_PREFIX)) || (!z && name != null && name.startsWith("memory_"))) {
                    hnp.a("AlbumEventHelper", file2.getAbsolutePath() + " delete result = " + file2.delete());
                }
            }
        }
    }

    public abstract void d(List<String> list, boolean z, bed<String> bedVar, boolean z2);

    public abstract void e(eli<Boolean> eliVar);

    public io.reactivex.rxjava3.disposables.a f(List<String> list, String str, final bed<String> bedVar) {
        io.reactivex.rxjava3.disposables.a aVarT = rlp.l().A(this.d, list, str).y(mqh.d()).n(mqh.d()).t(new a04() { // from class: com.oplus.aiunit.vision.a41
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f41.a(bedVar, (FileListTaskProcess) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.c41
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                bedVar.onError((Throwable) obj);
            }
        });
        if (aVarT == null) {
            bedVar.onError(new Throwable("disposable == null"));
        }
        return aVarT;
    }
}
