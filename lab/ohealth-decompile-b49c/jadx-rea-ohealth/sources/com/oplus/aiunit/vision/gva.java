package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0014\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/gva;", "", "<init>", "()V", "", "slotIndex", "", "dofEnabled", "stripWidth", "stripHeight", "Ljava/io/File;", "exportRoot", "bgDir", "portraitDir", "", "packRoot", "", "f", "(IZLjava/lang/Integer;Ljava/lang/Integer;Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V", "", "bgFileNames", "fgFileNames", "fgConfigRel", CmcdData.STREAMING_FORMAT_HLS, "(IZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "vjaFile", "pdaFile", "g", "(ILjava/lang/String;Ljava/io/File;Ljava/io/File;)V", "label", "rel", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "file", "b", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "dir", "d", "(Ljava/io/File;)Ljava/io/File;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkageFrameSplitPackLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageFrameSplitPackLog.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/LinkageFrameSplitPackLog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,97:1\n1869#2,2:98\n1869#2,2:100\n1#3:102\n608#4:103\n*S KotlinDebug\n*F\n+ 1 LinkageFrameSplitPackLog.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/LinkageFrameSplitPackLog\n*L\n50#1:98,2\n53#1:100,2\n94#1:103\n*E\n"})
/* loaded from: classes2.dex */
public final class gva {

    @NotNull
    public static final gva a = new gva();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LinkageFrameSplitPackLog.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/LinkageFrameSplitPackLog\n*L\n1#1,328:1\n94#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    public static final boolean e(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith(name, ".png", true);
    }

    public final String b(String label, File file, String packRoot) {
        Object objM4889constructorimpl;
        if (file == null || !file.isFile()) {
            return label + "Rel=missing " + label + "Abs=missing " + label + "Size=0 " + label + "Dim=0x0";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String path = FilesKt.relativeTo(file, new File(packRoot)).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            objM4889constructorimpl = Result.m4889constructorimpl(StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            objM4889constructorimpl = file.getAbsolutePath();
        }
        return label + "Rel=" + ((String) objM4889constructorimpl) + " " + label + "Abs=" + file.getAbsolutePath() + " ";
    }

    public final String c(String label, String rel, String packRoot) {
        return label + "Rel=" + rel + " " + label + "Abs=" + new File(packRoot, rel).getAbsolutePath();
    }

    public final File d(File dir) {
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        Sequence sequenceSortedWith;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null || (sequenceAsSequence = ArraysKt.asSequence(fileArrListFiles)) == null || (sequenceFilter = SequencesKt.filter(sequenceAsSequence, new Function1() { // from class: com.oplus.aiunit.vision.fva
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(gva.e((File) obj));
            }
        })) == null || (sequenceSortedWith = SequencesKt.sortedWith(sequenceFilter, new a())) == null) {
            return null;
        }
        return (File) SequencesKt.firstOrNull(sequenceSortedWith);
    }

    public final void f(int slotIndex, boolean dofEnabled, @Nullable Integer stripWidth, @Nullable Integer stripHeight, @NotNull File exportRoot, @NotNull File bgDir, @NotNull File portraitDir, @NotNull String packRoot) {
        Intrinsics.checkNotNullParameter(exportRoot, "exportRoot");
        Intrinsics.checkNotNullParameter(bgDir, "bgDir");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        File fileD = d(bgDir);
        File fileD2 = d(portraitDir);
        String str = dofEnabled ? DebugKt.DEBUG_PROPERTY_VALUE_ON : DebugKt.DEBUG_PROPERTY_VALUE_OFF;
        int iIntValue = stripWidth != null ? stripWidth.intValue() : -1;
        int iIntValue2 = stripHeight != null ? stripHeight.intValue() : -1;
        hnp.d("linkageFrameSplitExport", "slot=" + slotIndex + " dof=" + str + " stripSize=" + iIntValue + "x" + iIntValue2 + " exportRoot=" + exportRoot.getAbsolutePath() + " " + b("bg", fileD, packRoot) + " " + b("fg", fileD2, packRoot));
    }

    public final void g(int slotIndex, @NotNull String packRoot, @Nullable File vjaFile, @Nullable File pdaFile) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        hnp.d("healthLinkageLanding", "slot=" + slotIndex + " " + b("vja", vjaFile, packRoot) + " " + b("pda", pdaFile, packRoot));
    }

    public final void h(int slotIndex, boolean dofEnabled, @NotNull String packRoot, @NotNull List<String> bgFileNames, @NotNull List<String> fgFileNames, @Nullable String fgConfigRel) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(bgFileNames, "bgFileNames");
        Intrinsics.checkNotNullParameter(fgFileNames, "fgFileNames");
        hnp.d("linkageFrameSplitPack", "slot=" + slotIndex + " dof=" + (dofEnabled ? DebugKt.DEBUG_PROPERTY_VALUE_ON : DebugKt.DEBUG_PROPERTY_VALUE_OFF) + " packRoot=" + packRoot + " bgFiles=" + bgFileNames + " fgFiles=" + fgFileNames + " fgConfig=" + (fgConfigRel == null ? "" : fgConfigRel));
        Iterator<T> it = bgFileNames.iterator();
        while (it.hasNext()) {
            hnp.d("linkageFrameSplitPack", "slot=" + slotIndex + " " + a.c("bg", (String) it.next(), packRoot));
        }
        Iterator<T> it2 = fgFileNames.iterator();
        while (it2.hasNext()) {
            hnp.d("linkageFrameSplitPack", "slot=" + slotIndex + " " + a.c("fg", (String) it2.next(), packRoot));
        }
        if (fgConfigRel != null) {
            hnp.d("linkageFrameSplitPack", "slot=" + slotIndex + " " + a.c("fgConfig", fgConfigRel, packRoot));
        }
    }
}
