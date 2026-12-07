package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateExportMode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001DB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ]\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0019\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010)JM\u0010-\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000f2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u00100J7\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010+2\u0006\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103J%\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010+2\u0006\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u00010\u000f2\u0006\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0004\b7\u00100J5\u00109\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010+H\u0002¢\u0006\u0004\b9\u0010:J5\u0010;\u001a\u00020\u00112\u0006\u00108\u001a\u0002012\u0006\u0010\u001a\u001a\u00020\u000f2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010+H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b@\u0010?J!\u0010B\u001a\u00020A2\u0006\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/bpm;", "", "<init>", "()V", "", "packRoot", "", "slotIndex", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "exportMode", "Lcom/oplus/aiunit/vision/bpm$a;", "x", "(Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;)Lcom/oplus/aiunit/vision/bpm$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Ljava/io/File;", "kitPortraitDir", "", "hasExportableOverlay", "mergeSlotToBg", "isLinkage", "editableWorkspaceRoot", "y", "(Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;ZZZLjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;)I", "destFile", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/io/File;)Z", "path", "r", "(Ljava/lang/String;)Ljava/io/File;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/io/File;I)Z", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Ljava/io/File;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "file", CmcdData.STREAM_TYPE_LIVE, "(Ljava/io/File;)Z", "exportRoot", "Lkotlin/Pair;", "targetSize", "v", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;ZLjava/io/File;Lkotlin/Pair;)Z", "n", "(Ljava/io/File;)Ljava/io/File;", "Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/Pair;Ljava/io/File;)Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "(Ljava/io/File;)Lkotlin/Pair;", "dir", "j", "source", "w", "(Ljava/io/File;Ljava/io/File;Lkotlin/Pair;)Z", "u", "(Landroid/graphics/Bitmap;Ljava/io/File;Lkotlin/Pair;)Z", "sourceDir", "e", "(Ljava/io/File;Ljava/io/File;)Z", "d", "", "z", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateCustomForegroundLanding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateCustomForegroundLanding.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomForegroundLanding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,386:1\n1#2:387\n1#2:398\n1#2:415\n1617#3,9:388\n1869#3:397\n1870#3:399\n1626#3:400\n1563#3:401\n1634#3,3:402\n1617#3,9:405\n1869#3:414\n1870#3:416\n1626#3:417\n183#4,2:418\n608#4:420\n608#4:421\n*S KotlinDebug\n*F\n+ 1 TemplateCustomForegroundLanding.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomForegroundLanding\n*L\n195#1:398\n201#1:415\n195#1:388,9\n195#1:397\n195#1:399\n195#1:400\n197#1:401\n197#1:402,3\n201#1:405,9\n201#1:414\n201#1:416\n201#1:417\n218#1:418,2\n274#1:420\n319#1:421\n*E\n"})
/* loaded from: classes2.dex */
public final class bpm {

    @NotNull
    public static final bpm a = new bpm();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/bpm$a;", "", "", "kitRelPath", "pureRelPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.bpm$a, reason: from toString */
    public static final /* data */ class PlaceholderPaths {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String kitRelPath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pureRelPath;

        public PlaceholderPaths(@NotNull String kitRelPath, @NotNull String pureRelPath) {
            Intrinsics.checkNotNullParameter(kitRelPath, "kitRelPath");
            Intrinsics.checkNotNullParameter(pureRelPath, "pureRelPath");
            this.kitRelPath = kitRelPath;
            this.pureRelPath = pureRelPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKitRelPath() {
            return this.kitRelPath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPureRelPath() {
            return this.pureRelPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaceholderPaths)) {
                return false;
            }
            PlaceholderPaths placeholderPaths = (PlaceholderPaths) other;
            return Intrinsics.areEqual(this.kitRelPath, placeholderPaths.kitRelPath) && Intrinsics.areEqual(this.pureRelPath, placeholderPaths.pureRelPath);
        }

        public int hashCode() {
            return (this.kitRelPath.hashCode() * 31) + this.pureRelPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlaceholderPaths(kitRelPath=" + this.kitRelPath + ", pureRelPath=" + this.pureRelPath + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateCustomForegroundLanding.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomForegroundLanding\n*L\n1#1,328:1\n319#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateCustomForegroundLanding.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomForegroundLanding\n*L\n1#1,328:1\n274#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    public static final boolean k(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith(name, ".png", true);
    }

    public static final boolean o(File file) {
        if (file.isFile()) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "save_fg_", false, 2, (Object) null)) {
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (StringsKt.endsWith(name2, ".png", true) && file.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final Bitmap t(a.FrameLayers use) {
        Intrinsics.checkNotNullParameter(use, "$this$use");
        Bitmap foreground = use.getForeground();
        if (foreground != null) {
            return foreground.copy(Bitmap.Config.ARGB_8888, false);
        }
        return null;
    }

    public final boolean d(File source, File destFile) {
        if (Intrinsics.areEqual(source.getCanonicalPath(), destFile.getCanonicalPath())) {
            return destFile.isFile() && destFile.length() > 0;
        }
        File parentFile = destFile.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ep7 ep7Var = ep7.a;
        String absolutePath = source.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        File parentFile2 = destFile.getParentFile();
        String absolutePath2 = parentFile2 != null ? parentFile2.getAbsolutePath() : null;
        if (absolutePath2 == null) {
            absolutePath2 = "";
        }
        String name = destFile.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return ep7Var.d(absolutePath, absolutePath2, name) && destFile.isFile() && destFile.length() > 0;
    }

    public final boolean e(File sourceDir, File destFile) {
        File fileJ = j(sourceDir);
        if (fileJ == null) {
            return false;
        }
        return d(fileJ, destFile);
    }

    public final boolean f(TemplateImageItem item, int slotIndex, File destFile) {
        File fileR = r(item.getFgPath());
        if (fileR == null) {
            return false;
        }
        if (d(fileR, destFile) && destFile.length() >= 1024) {
            hnp.d("TemplateCustomFgLanding", "writePureForeground slot=" + slotIndex + " from item.fgPath=" + fileR.getAbsolutePath() + " video=" + item.isVideoType());
            return true;
        }
        hnp.g("TemplateCustomFgLanding", "copyForegroundFromItemFgPath slot=" + slotIndex + " failed source=" + fileR.getAbsolutePath() + " bytes=" + destFile.length() + " video=" + item.isVideoType());
        return false;
    }

    public final boolean g(TemplateImageItem item, String packRoot, File destFile, int slotIndex) {
        File fileQ = q(item, packRoot);
        if (fileQ == null) {
            return false;
        }
        if (d(fileQ, destFile) && destFile.length() >= 1024) {
            hnp.d("TemplateCustomFgLanding", "writePureForeground slot=" + slotIndex + " from preset fg=" + fileQ.getAbsolutePath());
            return true;
        }
        hnp.g("TemplateCustomFgLanding", "copyPresetForeground slot=" + slotIndex + " failed source=" + fileQ.getAbsolutePath() + " bytes=" + destFile.length());
        return false;
    }

    public final String h(String path) {
        String strReplace$default = StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strReplace$default, "images/edit_template/", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return null;
        }
        String strSubstring = strReplace$default.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final File i(String packRoot) {
        File file = new File(packRoot, StringsKt.trimEnd("images/edit_template/", '/'));
        File file2 = null;
        if (!file.isDirectory()) {
            return null;
        }
        Iterator<File> it = FilesKt.walkTopDown(file).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            File next = it.next();
            File file3 = next;
            if (file3.isFile() && StringsKt.equals(file3.getName(), "slot_fg.png", true) && a.l(file3)) {
                file2 = next;
                break;
            }
        }
        return file2;
    }

    public final File j(File dir) {
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        Sequence sequenceSortedWith;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null || (sequenceAsSequence = ArraysKt.asSequence(fileArrListFiles)) == null || (sequenceFilter = SequencesKt.filter(sequenceAsSequence, new Function1() { // from class: com.oplus.aiunit.vision.yom
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(bpm.k((File) obj));
            }
        })) == null || (sequenceSortedWith = SequencesKt.sortedWith(sequenceFilter, new b())) == null) {
            return null;
        }
        return (File) SequencesKt.firstOrNull(sequenceSortedWith);
    }

    public final boolean l(File file) {
        return file.isFile() && file.length() >= 1024;
    }

    public final int m(TemplateExportMode exportMode) {
        return exportMode == TemplateExportMode.SHARE ? 100 : 1;
    }

    public final File n(File exportRoot) {
        File[] fileArrListFiles;
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        Sequence sequenceSortedWith;
        File file = new File(exportRoot, "compositor");
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || (sequenceAsSequence = ArraysKt.asSequence(fileArrListFiles)) == null || (sequenceFilter = SequencesKt.filter(sequenceAsSequence, new Function1() { // from class: com.oplus.aiunit.vision.zom
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(bpm.o((File) obj));
            }
        })) == null || (sequenceSortedWith = SequencesKt.sortedWith(sequenceFilter, new c())) == null) {
            return null;
        }
        return (File) SequencesKt.firstOrNull(sequenceSortedWith);
    }

    public final Pair<Integer, Integer> p(File exportRoot) {
        File fileJ = j(new File(exportRoot, "bg"));
        if (fileJ == null && (fileJ = j(new File(exportRoot, "portrait"))) == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(fileJ.getAbsolutePath(), options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final File q(TemplateImageItem item, String packRoot) {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{item.getFgPath(), item.getPresetImagePath(), item.getSourceUri()});
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOfNotNull.iterator();
        while (it.hasNext()) {
            String strH = a.h((String) it.next());
            if (strH != null) {
                arrayList.add(strH);
            }
        }
        List<String> listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList<File> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        for (String str : listDistinct) {
            File file = new File(packRoot, str);
            if (!file.isFile()) {
                file = new File(str);
            }
            arrayList2.add(file);
        }
        ArrayList arrayList3 = new ArrayList();
        for (File file2 : arrayList2) {
            File file3 = new File(file2.getParentFile(), "slot_fg.png");
            if (!StringsKt.equals(file2.getName(), "slot_fg.png", true) || !a.l(file2)) {
                file2 = a.l(file3) ? file3 : null;
            }
            if (file2 != null) {
                arrayList3.add(file2);
            }
        }
        File file4 = (File) CollectionsKt.firstOrNull((List) arrayList3);
        return file4 == null ? i(packRoot) : file4;
    }

    public final File r(String path) {
        if (path != null && !StringsKt.isBlank(path)) {
            if (StringsKt.startsWith$default(path, "file://", false, 2, (Object) null) && (path = Uri.parse(path).getPath()) == null) {
                path = "";
            }
            File file = new File(path);
            if (file.isFile() && file.length() >= 1024) {
                return file;
            }
        }
        return null;
    }

    public final Bitmap s(TemplateImageItem item, Pair<Integer, Integer> targetSize, File exportRoot) {
        if (targetSize == null && (targetSize = p(exportRoot)) == null) {
            targetSize = TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(item.getWidthPx(), 1)), Integer.valueOf(RangesKt.coerceAtLeast(item.getHeightPx(), 1)));
        }
        int iIntValue = targetSize.component1().intValue();
        int iIntValue2 = targetSize.component2().intValue();
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue3 = numValueOf != null ? numValueOf.intValue() : iIntValue;
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        a.FrameLayers frameLayersM = com.heytap.health.watchface.business.creation.category.template.preview.a.a.m(item, iIntValue3, numValueOf2 != null ? numValueOf2.intValue() : iIntValue2, iIntValue, iIntValue2);
        if (frameLayersM == null) {
            return null;
        }
        return (Bitmap) frameLayersM.f(true, new Function1() { // from class: com.oplus.aiunit.vision.apm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bpm.t((a.FrameLayers) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(Bitmap source, File destFile, Pair<Integer, Integer> targetSize) {
        Bitmap bitmapCreateScaledBitmap;
        boolean z;
        if (targetSize == null) {
            targetSize = TuplesKt.to(Integer.valueOf(source.getWidth()), Integer.valueOf(source.getHeight()));
        }
        int iIntValue = targetSize.component1().intValue();
        int iIntValue2 = targetSize.component2().intValue();
        if (source.getWidth() == iIntValue && source.getHeight() == iIntValue2) {
            bitmapCreateScaledBitmap = source;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(source, iIntValue, iIntValue2, true);
            if (bitmapCreateScaledBitmap != source && !source.isRecycled()) {
                source.recycle();
            }
            Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
        }
        try {
            File parentFile = destFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            in1.K(bitmapCreateScaledBitmap, destFile.getAbsolutePath());
            if (destFile.isFile()) {
                z = destFile.length() > 0;
            }
            if (bitmapCreateScaledBitmap != source && !bitmapCreateScaledBitmap.isRecycled()) {
                bitmapCreateScaledBitmap.recycle();
            }
            return z;
        } catch (Throwable th) {
            if (bitmapCreateScaledBitmap != source && !bitmapCreateScaledBitmap.isRecycled()) {
                bitmapCreateScaledBitmap.recycle();
            }
            throw th;
        }
    }

    public final boolean v(File exportRoot, TemplateImageItem item, File kitPortraitDir, boolean hasExportableOverlay, File destFile, Pair<Integer, Integer> targetSize) {
        File fileN = n(exportRoot);
        if (fileN != null && a.w(fileN, destFile, targetSize)) {
            hnp.d("TemplateCustomFgLanding", "writePureForeground from compositor fg=" + fileN.getAbsolutePath());
            return true;
        }
        if (!hasExportableOverlay && e(kitPortraitDir, destFile)) {
            hnp.d("TemplateCustomFgLanding", "writePureForeground from export portrait (no overlay)");
            return true;
        }
        Bitmap bitmapS = s(item, targetSize, exportRoot);
        if (bitmapS == null) {
            return false;
        }
        try {
            boolean zU = u(bitmapS, destFile, targetSize);
            if (zU) {
                hnp.d("TemplateCustomFgLanding", "writePureForeground from FrameImageCompositor synthesize");
            }
            return zU;
        } finally {
            if (!bitmapS.isRecycled()) {
                bitmapS.recycle();
            }
        }
    }

    public final boolean w(File source, File destFile, Pair<Integer, Integer> targetSize) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(source.getAbsolutePath()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM4889constructorimpl;
        if (bitmap == null) {
            return false;
        }
        try {
            return u(bitmap, destFile, targetSize);
        } finally {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
    }

    @NotNull
    public final PlaceholderPaths x(@NotNull String packRoot, int slotIndex, @NotNull TemplateExportMode exportMode) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        q1n q1nVar = q1n.a;
        File fileK = q1nVar.k(packRoot);
        int iM = m(exportMode);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM, iM, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(0);
        File file = new File(fileK, "fg_" + slotIndex + ".png");
        File file2 = new File(fileK, "fg_kit_" + slotIndex + ".png");
        in1.K(bitmapCreateBitmap, file.getAbsolutePath());
        boolean zE = vk7.a.e(bitmapCreateBitmap, file2);
        if (!bitmapCreateBitmap.isRecycled()) {
            bitmapCreateBitmap.recycle();
        }
        if (!zE) {
            hnp.b("TemplateCustomFgLanding", "FG_KIT_PLACEHOLDER_FAILED slot=" + slotIndex + " dest=" + file2.getAbsolutePath());
        }
        return new PlaceholderPaths(q1nVar.h(slotIndex), q1nVar.e(slotIndex));
    }

    @NotNull
    public final String y(@NotNull String packRoot, int slotIndex, @NotNull TemplateImageItem item, @NotNull File kitPortraitDir, boolean hasExportableOverlay, boolean mergeSlotToBg, boolean isLinkage, @Nullable String editableWorkspaceRoot, @NotNull TemplateExportMode exportMode) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(kitPortraitDir, "kitPortraitDir");
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        q1n q1nVar = q1n.a;
        File fileK = q1nVar.k(packRoot);
        File file = new File(fileK, "fg_" + slotIndex + ".png");
        fileK.mkdirs();
        if (item.isVideoSlot()) {
            if (file.isFile()) {
                file.delete();
            }
            hnp.d("TemplateCustomFgLanding", "skip pure fg for video slot=" + slotIndex);
            return q1nVar.e(slotIndex);
        }
        if (!item.isVideoType() && !mergeSlotToBg && f(item, slotIndex, file)) {
            return q1nVar.e(slotIndex);
        }
        if (mergeSlotToBg) {
            z(file, exportMode);
            return q1nVar.e(slotIndex);
        }
        if (g(item, packRoot, file, slotIndex)) {
            return q1nVar.e(slotIndex);
        }
        File parentFile = kitPortraitDir.getParentFile();
        if (parentFile == null) {
            parentFile = kitPortraitDir;
        }
        if (!v(parentFile, item, kitPortraitDir, hasExportableOverlay, file, p(parentFile))) {
            hnp.g("TemplateCustomFgLanding", "writePureForeground slot=" + slotIndex + " cropped fg missing, write transparent");
            z(file, exportMode);
        }
        return q1nVar.e(slotIndex);
    }

    public final void z(File destFile, TemplateExportMode exportMode) throws Throwable {
        int iM = m(exportMode);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM, iM, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(0);
        in1.K(bitmapCreateBitmap, destFile.getAbsolutePath());
        if (bitmapCreateBitmap.isRecycled()) {
            return;
        }
        bitmapCreateBitmap.recycle();
    }
}
