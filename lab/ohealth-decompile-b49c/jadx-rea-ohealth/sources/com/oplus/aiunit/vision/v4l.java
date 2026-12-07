package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R>\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR>\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/v4l;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "Lcom/oplus/aiunit/vision/un7;", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "setFileStats", "(Ljava/util/HashMap;)V", "FileStats", "", "b", "getEngineStats", "setEngineStats", "EngineStats", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Stat.kt\ncom/oplus/vfxsdk/common/perf/Stat\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,178:1\n125#2:179\n152#2,3:180\n125#2:183\n152#2,3:184\n*S KotlinDebug\n*F\n+ 1 Stat.kt\ncom/oplus/vfxsdk/common/perf/Stat\n*L\n129#1:179\n129#1:180,3\n130#1:183\n130#1:184,3\n*E\n"})
/* loaded from: classes12.dex */
public final class v4l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public HashMap<String, un7> FileStats = new HashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public HashMap<Long, Object> EngineStats = new HashMap<>();

    @NotNull
    public final HashMap<String, un7> a() {
        return this.FileStats;
    }
}
