package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.datasource.cache.ContentMetadata;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.colorconnect.transfer.bean.FileListTaskProcess;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import java.io.File;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public abstract class e41 {
    public final t51 a;
    public final Proto.DeviceInfo b;
    public final bzg c;
    public final vfl d;
    public final ConfigHolder e;

    public e41(Proto.DeviceInfo deviceInfo) {
        this.b = deviceInfo;
        t51 t51VarG = rnp.j().g(deviceInfo);
        this.a = t51VarG;
        this.e = t51VarG.c();
        this.d = t51VarG.i();
        this.c = t51VarG.h().v();
    }

    public static /* synthetic */ void b(bed bedVar, FileListTaskProcess fileListTaskProcess) {
        if (fileListTaskProcess.i() != FileListTaskProcess.FileStatus.ONE_ERROR) {
            bedVar.onNext(new Pair(fileListTaskProcess.h(), fileListTaskProcess.h()));
            return;
        }
        if (TextUtils.equals(fileListTaskProcess.g(), "ERROR_FT_USER_LOCKED")) {
            bedVar.onError(new Throwable("ERROR_FT_USER_LOCKED"));
            return;
        }
        bedVar.onError(new Throwable("send album failed filePath " + fileListTaskProcess.h()));
    }

    public static /* synthetic */ String c(Pair pair) {
        return (String) pair.second;
    }

    public abstract void d(int i, eli<Boolean> eliVar, boolean z);

    public void e(boolean z) {
        File[] fileArrListFiles;
        File file = new File(this.d.n());
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if ((z && name != null && name.startsWith(ContentMetadata.KEY_CUSTOM_PREFIX)) || (!z && name != null && name.startsWith("memory_"))) {
                    hnp.a("AlbumEventHelper", file2.getAbsolutePath() + " delete result = " + file2.delete());
                }
            }
        }
    }

    public abstract void f(List<String> list, boolean z, bed<String> bedVar, boolean z2);

    public abstract void g(eli<Boolean> eliVar);

    public abstract void h(boolean z, eli<Boolean> eliVar);

    public io.reactivex.rxjava3.disposables.a i(List<Pair<String, String>> list, String str, final bed<Pair<String, String>> bedVar) {
        io.reactivex.rxjava3.disposables.a aVarT = ulp.g().p(this.a, (List) list.stream().map(new Function() { // from class: com.oplus.aiunit.vision.z31
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return e41.c((Pair) obj);
            }
        }).collect(Collectors.toList()), str).y(mqh.d()).n(mqh.d()).t(new a04() { // from class: com.oplus.aiunit.vision.b41
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                e41.b(bedVar, (FileListTaskProcess) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.d41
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
