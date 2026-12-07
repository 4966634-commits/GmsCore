package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\f\u0010\u0010R\"\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0012\u0010\u0010R2\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0015j\b\u0012\u0004\u0012\u00020\u0001`\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0015j\b\u0012\u0004\u0012\u00020\u0001`\u00168\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/un7;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getFileName", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "fileName", "", "b", "I", "getFileSize", "()I", "(I)V", Constant.FILE_SIZE, "c", "getLoadProtocolTime", "loadProtocolTime", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "getLoadImgTime", "()Ljava/util/ArrayList;", "setLoadImgTime", "(Ljava/util/ArrayList;)V", "loadImgTime", "e", "getPlayAnim", "playAnim", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Stat.kt\ncom/oplus/vfxsdk/common/perf/FileStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1549#2:179\n1620#2,3:180\n1549#2:183\n1620#2,3:184\n*S KotlinDebug\n*F\n+ 1 Stat.kt\ncom/oplus/vfxsdk/common/perf/FileStat\n*L\n77#1:179\n77#1:180,3\n79#1:183\n79#1:184,3\n*E\n"})
/* loaded from: classes12.dex */
public final class un7 {

    /* renamed from: b, reason: from kotlin metadata */
    public int fileSize;

    /* renamed from: c, reason: from kotlin metadata */
    public int loadProtocolTime;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String fileName = "";

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ArrayList<Object> loadImgTime = new ArrayList<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Object> playAnim = new ArrayList<>();

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileName = str;
    }

    public final void b(int i) {
        this.fileSize = i;
    }

    public final void c(int i) {
        this.loadProtocolTime = i;
    }
}
