package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.cloudconfig.CloudConfigCtrl;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/tn7;", "", "Lcom/oplus/nearx/cloudconfig/CloudConfigCtrl;", "cloudconfig", "Lcom/oplus/aiunit/vision/q2b;", "logger", "<init>", "(Lcom/oplus/nearx/cloudconfig/CloudConfigCtrl;Lcom/oplus/aiunit/vision/q2b;)V", "", "tag", "", "c", "(Ljava/lang/Object;Ljava/lang/String;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/ConcurrentHashMap;", "fileMap", "Lcom/oplus/aiunit/vision/kcd;", "b", "configObservableMap", "Lcom/oplus/nearx/cloudconfig/CloudConfigCtrl;", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class tn7 {

    /* renamed from: a, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, File> fileMap;

    /* renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, kcd<File>> configObservableMap;

    /* renamed from: c, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudconfig;

    public tn7(@NotNull CloudConfigCtrl cloudconfig, @NotNull q2b logger) {
        Intrinsics.checkParameterIsNotNull(cloudconfig, "cloudconfig");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.cloudconfig = cloudconfig;
        this.fileMap = new ConcurrentHashMap<>();
        this.configObservableMap = new ConcurrentHashMap<>();
    }

    public static /* synthetic */ void d(tn7 tn7Var, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "FileService";
        }
        tn7Var.c(obj, str);
    }

    public final void c(@NotNull Object obj, String str) {
        q2b.a(null, str, String.valueOf(obj), null, null, 12, null);
    }
}
