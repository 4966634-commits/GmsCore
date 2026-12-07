package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.oplus.aiunit.vision.btl;
import com.oplus.aiunit.vision.iy4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JW\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J3\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00122\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\"2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J/\u0010(\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/esl;", "", "<init>", "()V", "", "rootPath", "", "Lcom/oplus/aiunit/vision/ctl;", "styles", "Lcom/oplus/aiunit/vision/ud7;", "log", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/util/List;Lcom/oplus/aiunit/vision/ud7;)V", "", "styleIndex", "Lcom/oplus/aiunit/vision/btl;", "res", "Lcom/oplus/aiunit/vision/esl$a;", "b", "(Ljava/lang/String;ILcom/oplus/aiunit/vision/btl;)Ljava/util/List;", "kind", "frameFolder", "staticFrame", "Lcom/oplus/aiunit/vision/us8;", "health", "extensions", "d", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/us8;Ljava/util/List;)Ljava/util/List;", "c", "(Ljava/lang/String;ILjava/lang/String;Lcom/oplus/aiunit/vision/us8;Ljava/util/List;)Ljava/util/List;", "g", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/oplus/aiunit/vision/esl$a;", "entry", "", "probeCache", "e", "(Lcom/oplus/aiunit/vision/esl$a;Ljava/util/Map;Lcom/oplus/aiunit/vision/ud7;)V", "logicalPath", "absolutePath", "f", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/esl$a;", "logical", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/List;", "VJA_EXTENSIONS", "PDA_EXTENSIONS", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleColorSpaceInventory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleColorSpaceInventory.kt\ncom/heytap/facekit/api/logic/setstyles/StyleColorSpaceInventory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,230:1\n1864#2,2:231\n1855#2:233\n1855#2,2:234\n1856#2:236\n1866#2:237\n1549#2:238\n1620#2,3:239\n1549#2:243\n1620#2,3:244\n1603#2,9:247\n1855#2:256\n1856#2:258\n1612#2:259\n1603#2,9:260\n1855#2:269\n1856#2:271\n1612#2:272\n766#2:273\n857#2:274\n1747#2,3:275\n858#2:278\n1#3:242\n1#3:257\n1#3:270\n361#4,7:279\n*S KotlinDebug\n*F\n+ 1 StyleColorSpaceInventory.kt\ncom/heytap/facekit/api/logic/setstyles/StyleColorSpaceInventory\n*L\n31#1:231,2\n32#1:233\n33#1:234,2\n32#1:236\n31#1:237\n49#1:238\n49#1:239,3\n55#1:243\n55#1:244,3\n123#1:247,9\n123#1:256\n123#1:258\n123#1:259\n126#1:260,9\n126#1:269\n126#1:271\n126#1:272\n165#1:273\n165#1:274\n166#1:275,3\n165#1:278\n123#1:257\n126#1:270\n190#1:279,7\n*E\n"})
/* loaded from: classes8.dex */
public final class esl {

    @NotNull
    public static final esl a = new esl();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> VJA_EXTENSIONS = CollectionsKt.listOf((Object[]) new String[]{".jpg", ".jpeg"});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> PDA_EXTENSIONS = CollectionsKt.listOf(".png");

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/esl$a;", "", "", "styleIndex", "", "kind", "logicalPath", "absolutePath", "forcedColorSpace", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "e", "b", "Ljava/lang/String;", "c", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.esl$a, reason: from toString */
    public static final /* data */ class InventoryEntry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int styleIndex;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String kind;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String logicalPath;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String absolutePath;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String forcedColorSpace;

        public InventoryEntry(int i, @NotNull String kind, @NotNull String logicalPath, @NotNull String absolutePath, @Nullable String str) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(logicalPath, "logicalPath");
            Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
            this.styleIndex = i;
            this.kind = kind;
            this.logicalPath = logicalPath;
            this.absolutePath = absolutePath;
            this.forcedColorSpace = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getForcedColorSpace() {
            return this.forcedColorSpace;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getLogicalPath() {
            return this.logicalPath;
        }

        /* renamed from: e, reason: from getter */
        public final int getStyleIndex() {
            return this.styleIndex;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InventoryEntry)) {
                return false;
            }
            InventoryEntry inventoryEntry = (InventoryEntry) other;
            return this.styleIndex == inventoryEntry.styleIndex && Intrinsics.areEqual(this.kind, inventoryEntry.kind) && Intrinsics.areEqual(this.logicalPath, inventoryEntry.logicalPath) && Intrinsics.areEqual(this.absolutePath, inventoryEntry.absolutePath) && Intrinsics.areEqual(this.forcedColorSpace, inventoryEntry.forcedColorSpace);
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.styleIndex) * 31) + this.kind.hashCode()) * 31) + this.logicalPath.hashCode()) * 31) + this.absolutePath.hashCode()) * 31;
            String str = this.forcedColorSpace;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "InventoryEntry(styleIndex=" + this.styleIndex + ", kind=" + this.kind + ", logicalPath=" + this.logicalPath + ", absolutePath=" + this.absolutePath + ", forcedColorSpace=" + this.forcedColorSpace + ")";
        }
    }

    public final String a(String rootPath, String logical) {
        return r0h.a.e(rootPath, logical);
    }

    public final List<InventoryEntry> b(String rootPath, int styleIndex, btl res) {
        Object objM4889constructorimpl;
        if (res instanceof btl.ImageRes) {
            btl.ImageRes imageRes = (btl.ImageRes) res;
            return CollectionsKt.listOf(f(styleIndex, "ImageRes", imageRes.getSrc(), a(rootPath, imageRes.getSrc())));
        }
        if (res instanceof btl.MultiImageRes) {
            List<String> listD = ((btl.MultiImageRes) res).d();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            for (String str : listD) {
                esl eslVar = a;
                arrayList.add(eslVar.f(styleIndex, "MultiImageRes", str, eslVar.a(rootPath, str)));
            }
            return arrayList;
        }
        if (!(res instanceof btl.DataLinkageImageRes)) {
            if (res instanceof btl.SequenceFrameRes) {
                return CollectionsKt.listOfNotNull(g(rootPath, styleIndex, "SequenceFrameRes", ((btl.SequenceFrameRes) res).getFrameFolder(), null));
            }
            if (res instanceof btl.VjaRes) {
                btl.VjaRes vjaRes = (btl.VjaRes) res;
                return d(rootPath, styleIndex, "VjaRes", vjaRes.getFrameFolder(), vjaRes.getStaticFrame(), vjaRes.getHealth(), VJA_EXTENSIONS);
            }
            if (res instanceof btl.PdaRes) {
                btl.PdaRes pdaRes = (btl.PdaRes) res;
                return d(rootPath, styleIndex, "PdaRes", pdaRes.getFrameFolder(), pdaRes.getStaticFrame(), pdaRes.getHealth(), PDA_EXTENSIONS);
            }
            if (res instanceof btl.DataLinkageSequenceFrameRes) {
                return c(rootPath, styleIndex, "DataLinkageSequenceFrameRes", ((btl.DataLinkageSequenceFrameRes) res).getHealth(), PDA_EXTENSIONS);
            }
            if (res instanceof btl.FsRes) {
                return CollectionsKt.emptyList();
            }
            throw new NoWhenBranchMatchedException();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(atl.i(rootPath, ((btl.DataLinkageImageRes) res).getHealth()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            objM4889constructorimpl = CollectionsKt.emptyList();
        }
        Iterable<iy4.LinkageSegment> iterable = (Iterable) objM4889constructorimpl;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (iy4.LinkageSegment linkageSegment : iterable) {
            esl eslVar2 = a;
            arrayList2.add(eslVar2.f(styleIndex, "DataLinkageImageRes", linkageSegment.getPic(), eslVar2.a(rootPath, linkageSegment.getPic())));
        }
        return arrayList2;
    }

    public final List<InventoryEntry> c(String rootPath, int styleIndex, String kind, HealthBindingSpec health, List<String> extensions) {
        IntRange indices = CollectionsKt.getIndices(health.c());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            esl eslVar = a;
            String str = health.getRoot() + "/" + iNextInt;
            String str2 = rootPath;
            int i = styleIndex;
            String str3 = kind;
            List<String> list = extensions;
            InventoryEntry inventoryEntryG = eslVar.g(str2, i, str3, str, list);
            if (inventoryEntryG != null) {
                arrayList.add(inventoryEntryG);
            }
            rootPath = str2;
            styleIndex = i;
            kind = str3;
            extensions = list;
        }
        String str4 = rootPath;
        int i2 = styleIndex;
        String str5 = kind;
        List<String> listF = health.f();
        ArrayList arrayList2 = new ArrayList();
        for (String str6 : listF) {
            InventoryEntry inventoryEntryF = null;
            if (str6 != null) {
                if (str6.length() <= 0) {
                    str6 = null;
                }
                if (str6 != null) {
                    esl eslVar2 = a;
                    inventoryEntryF = eslVar2.f(i2, str5, str6, eslVar2.a(str4, str6));
                }
            }
            if (inventoryEntryF != null) {
                arrayList2.add(inventoryEntryF);
            }
        }
        return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
    }

    public final List<InventoryEntry> d(String rootPath, int styleIndex, String kind, String frameFolder, String staticFrame, HealthBindingSpec health, List<String> extensions) {
        InventoryEntry inventoryEntryF = null;
        if (health != null) {
            List<InventoryEntry> listC = c(rootPath, styleIndex, kind, health, extensions);
            if (staticFrame != null) {
                if (staticFrame.length() <= 0) {
                    staticFrame = null;
                }
                if (staticFrame != null) {
                    esl eslVar = a;
                    inventoryEntryF = eslVar.f(styleIndex, kind, staticFrame, eslVar.a(rootPath, staticFrame));
                }
            }
            return inventoryEntryF != null ? CollectionsKt.plus((Collection<? extends InventoryEntry>) listC, inventoryEntryF) : listC;
        }
        InventoryEntry inventoryEntryG = g(rootPath, styleIndex, kind, frameFolder, extensions);
        if (staticFrame != null) {
            if (staticFrame.length() <= 0) {
                staticFrame = null;
            }
            if (staticFrame != null) {
                esl eslVar2 = a;
                inventoryEntryF = eslVar2.f(styleIndex, kind, staticFrame, eslVar2.a(rootPath, staticFrame));
            }
        }
        return CollectionsKt.listOfNotNull((Object[]) new InventoryEntry[]{inventoryEntryG, inventoryEntryF});
    }

    public final void e(InventoryEntry entry, Map<String, String> probeCache, ud7 log) {
        String forcedColorSpace = entry.getForcedColorSpace();
        if (forcedColorSpace == null) {
            String absolutePath = entry.getAbsolutePath();
            if (absolutePath.length() == 0) {
                forcedColorSpace = "unavailable";
            } else {
                String str = probeCache.get(absolutePath);
                if (str == null) {
                    String strA = h1a.a.a(absolutePath);
                    String str2 = strA != null ? strA : "unavailable";
                    probeCache.put(absolutePath, str2);
                    str = str2;
                }
                forcedColorSpace = str;
            }
        }
        log.b("style[" + entry.getStyleIndex() + "] " + entry.getKind() + " " + entry.getLogicalPath() + " colorSpace=" + forcedColorSpace);
    }

    public final InventoryEntry f(int styleIndex, String kind, String logicalPath, String absolutePath) {
        return new InventoryEntry(styleIndex, kind, logicalPath, absolutePath, null);
    }

    public final InventoryEntry g(String rootPath, int styleIndex, String kind, String frameFolder, List<String> extensions) {
        List<String> listB;
        r0h r0hVar = r0h.a;
        String strB = r0hVar.b(frameFolder);
        if (strB.length() == 0) {
            return new InventoryEntry(styleIndex, kind, frameFolder, "", "empty");
        }
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(r0hVar.d(rootPath, frameFolder));
        if (listResultC.getErrorMessage() != null || listResultC.b().isEmpty()) {
            return new InventoryEntry(styleIndex, kind, strB, "", "empty");
        }
        if (extensions == null) {
            listB = listResultC.b();
        } else {
            List<String> listB2 = listResultC.b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB2) {
                String str = (String) obj;
                List<String> list = extensions;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt.endsWith(str, (String) it.next(), true)) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            listB = arrayList;
        }
        String str2 = (String) CollectionsKt.firstOrNull((List) listB);
        if (str2 == null) {
            return new InventoryEntry(styleIndex, kind, strB, "", "empty");
        }
        return f(styleIndex, kind, strB + "/" + StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(str2, '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null), str2);
    }

    public final void h(@NotNull String rootPath, @NotNull List<StyleSpec> styles, @NotNull ud7 log) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(log, "log");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        for (Object obj : styles) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterator<T> it = ((StyleSpec) obj).b().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = a.b(rootPath, i, (btl) it.next()).iterator();
                while (it2.hasNext()) {
                    a.e((InventoryEntry) it2.next(), linkedHashMap, log);
                }
            }
            i = i2;
        }
    }
}
