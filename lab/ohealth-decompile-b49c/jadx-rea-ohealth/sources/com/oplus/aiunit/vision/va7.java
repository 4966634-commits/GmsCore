package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001e¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/va7;", "", "", "tag", "", "sampleEveryFrames", "<init>", "(Ljava/lang/String;I)V", TypedValues.CycleType.S_WAVE_PHASE, "", "nanos", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;J)V", "d", "()V", "totalWallMs", "exportedFrames", "c", "(JI)V", "prefix", "b", "(Ljava/lang/String;)V", "Ljava/lang/String;", "I", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/ConcurrentHashMap;", "totalsNs", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "frameCount", "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportPhaseTiming.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n72#2,2:95\n1#3:97\n1#3:108\n1#3:124\n1617#4,9:98\n1869#4:107\n1870#4:109\n1626#4:110\n774#4:111\n865#4,2:112\n1617#4,9:114\n1869#4:123\n1870#4:125\n1626#4:126\n*S KotlinDebug\n*F\n+ 1 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n30#1:95,2\n30#1:97\n52#1:108\n60#1:124\n52#1:98,9\n52#1:107\n52#1:109\n52#1:110\n58#1:111\n58#1:112,2\n60#1:114,9\n60#1:123\n60#1:125\n60#1:126\n*E\n"})
/* loaded from: classes10.dex */
public final class va7 {

    @NotNull
    public static final List<String> f = CollectionsKt.listOf((Object[]) new String[]{"await", "compose", "downsample", "shape", "readback", "encoderPresent", "encoderDrain", "writeSubmit", "writeDisk", "awaitWrites"});

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: b, reason: from kotlin metadata */
    public final int sampleEveryFrames;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, AtomicLong> totalsNs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger frameCount;

    public va7(@NotNull String tag, int i) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.sampleEveryFrames = i;
        this.totalsNs = new ConcurrentHashMap<>();
        this.frameCount = new AtomicInteger(0);
    }

    public final void a(@NotNull String phase, long nanos) {
        AtomicLong atomicLongPutIfAbsent;
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (nanos < 0) {
            return;
        }
        ConcurrentHashMap<String, AtomicLong> concurrentHashMap = this.totalsNs;
        AtomicLong atomicLong = concurrentHashMap.get(phase);
        if (atomicLong == null && (atomicLongPutIfAbsent = concurrentHashMap.putIfAbsent(phase, (atomicLong = new AtomicLong(0L)))) != null) {
            atomicLong = atomicLongPutIfAbsent;
        }
        atomicLong.addAndGet(nanos);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String prefix) {
        String str;
        if (tho.a.booleanValue()) {
            List<String> list = f;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                String str2 = null;
                if (!it.hasNext()) {
                    break;
                }
                String str3 = (String) it.next();
                AtomicLong atomicLong = this.totalsNs.get(str3);
                if (atomicLong != null) {
                    long j = atomicLong.get();
                    if (j > 0) {
                        str2 = str3 + zzfjs.zzaO + (j / 1000000.0d) + "ms";
                    }
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            Set<String> setKeySet = this.totalsNs.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setKeySet) {
                if (!f.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            List<String> listSorted = CollectionsKt.sorted(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (String str4 : listSorted) {
                AtomicLong atomicLong2 = this.totalsNs.get(str4);
                if (atomicLong2 != null) {
                    long j2 = atomicLong2.get();
                    str = j2 <= 0 ? null : str4 + zzfjs.zzaO + (j2 / 1000000.0d) + "ms";
                }
                if (str != null) {
                    arrayList3.add(str);
                }
            }
            tho.a(this.tag, "fact exportTiming " + prefix + " " + CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3), " ", null, null, 0, null, null, 62, null));
        }
    }

    public final void c(long totalWallMs, int exportedFrames) {
        b("summary wallMs=" + totalWallMs + " exportedFrames=" + exportedFrames + " timedFrames=" + this.frameCount.get() + " note=writeDisk_overlaps_gl");
    }

    public final void d() {
        int iIncrementAndGet = this.frameCount.incrementAndGet();
        int i = this.sampleEveryFrames;
        if (i <= 0 || iIncrementAndGet % i != 0) {
            return;
        }
        b("sample frames=" + iIncrementAndGet);
    }

    public /* synthetic */ va7(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 30 : i);
    }
}
