package com.heytap.nearx.cloudconfig.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.oplus.aiunit.vision.cy6;
import com.oplus.aiunit.vision.dy6;
import com.oplus.aiunit.vision.ey6;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.rn7;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n*\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00170\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "Lcom/oplus/aiunit/vision/rn7;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudconfig", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Lcom/oplus/aiunit/vision/n2b;)V", "Lcom/oplus/aiunit/vision/ey6;", "provider", "", "e", "(Lcom/oplus/aiunit/vision/ey6;)V", "", "", "tag", "c", "(Ljava/lang/Object;Ljava/lang/String;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/ConcurrentHashMap;", "fileMap", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "b", "configObservableMap", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "d", "Lcom/oplus/aiunit/vision/n2b;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class FileServiceImpl implements rn7 {

    /* renamed from: a, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, File> fileMap;

    /* renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, Observable<File>> configObservableMap;

    /* renamed from: c, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudconfig;

    /* renamed from: d, reason: from kotlin metadata */
    public final n2b logger;

    public FileServiceImpl(@NotNull CloudConfigCtrl cloudconfig, @NotNull n2b logger) {
        Intrinsics.checkParameterIsNotNull(cloudconfig, "cloudconfig");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.cloudconfig = cloudconfig;
        this.logger = logger;
        this.fileMap = new ConcurrentHashMap<>();
        this.configObservableMap = new ConcurrentHashMap<>();
    }

    public static /* synthetic */ void d(FileServiceImpl fileServiceImpl, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "FileService";
        }
        fileServiceImpl.c(obj, str);
    }

    public final void c(@NotNull Object obj, String str) {
        n2b.b(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public final void e(@NotNull ey6<?> provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        if (provider instanceof cy6) {
            ((cy6) provider).c(new Function2<String, File, Unit>() { // from class: com.heytap.nearx.cloudconfig.impl.FileServiceImpl$watch$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, File file) {
                    invoke2(str, file);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String configId, @NotNull File file) {
                    Intrinsics.checkParameterIsNotNull(configId, "configId");
                    Intrinsics.checkParameterIsNotNull(file, "file");
                    if (Intrinsics.areEqual((File) this.this$0.fileMap.get(configId), file)) {
                        return;
                    }
                    this.this$0.fileMap.put(configId, file);
                    ConcurrentHashMap concurrentHashMap = this.this$0.configObservableMap;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (Intrinsics.areEqual((String) entry.getKey(), configId)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        ((Observable) ((Map.Entry) it.next()).getValue()).e(file);
                    }
                    FileServiceImpl.d(this.this$0, "on File configChanged: " + configId + " -> " + file + " ..", null, 1, null);
                }
            });
        }
        if (provider instanceof dy6) {
            ((dy6) provider).d(new Function2<String, File, Unit>() { // from class: com.heytap.nearx.cloudconfig.impl.FileServiceImpl$watch$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, File file) {
                    invoke2(str, file);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String configId, @NotNull File file) {
                    Intrinsics.checkParameterIsNotNull(configId, "configId");
                    Intrinsics.checkParameterIsNotNull(file, "file");
                    if (Intrinsics.areEqual((File) this.this$0.fileMap.get(configId), file)) {
                        return;
                    }
                    this.this$0.fileMap.put(configId, file);
                    ConcurrentHashMap concurrentHashMap = this.this$0.configObservableMap;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (Intrinsics.areEqual((String) entry.getKey(), configId)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        ((Observable) ((Map.Entry) it.next()).getValue()).e(file);
                    }
                    FileServiceImpl.d(this.this$0, "on File configChanged: " + configId + " -> " + file + " ..", null, 1, null);
                }
            });
        }
    }
}
