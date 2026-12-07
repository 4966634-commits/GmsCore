package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0016J+\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0016J+\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0016J+\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0016J+\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0016J/\u0010 \u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001c¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0014J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010-R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/pym;", "", "<init>", "()V", "", "path", "packRoot", "o", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "e", "(Ljava/lang/String;)Ljava/lang/Integer;", "slotIndex", "layerPrefix", TtmlNode.TAG_P, "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "widgetId", "index", "prefix", "j", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "n", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.OBJECT_TYPE_MANIFEST, "f", CmcdData.STREAM_TYPE_LIVE, "", "candidateRoots", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "c", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "root", "", "d", "(Ljava/lang/String;)Z", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)Z", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "SLOT_INDEX_REGEX", "CUSTOM_LAYER_INDEX_REGEX", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePackagedPathResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePackagedPathResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplatePackagedPathResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,238:1\n1#2:239\n434#3:240\n507#3,5:241\n434#3:248\n507#3,5:249\n434#3:256\n507#3,5:257\n434#3:264\n507#3,5:265\n434#3:272\n507#3,5:273\n295#4,2:246\n295#4,2:254\n295#4,2:262\n295#4,2:270\n295#4,2:278\n1869#4,2:280\n1869#4:282\n1870#4:285\n1321#5,2:283\n12637#6,2:286\n*S KotlinDebug\n*F\n+ 1 TemplatePackagedPathResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplatePackagedPathResolver\n*L\n58#1:240\n58#1:241,5\n77#1:248\n77#1:249,5\n98#1:256\n98#1:257,5\n140#1:264\n140#1:265,5\n161#1:272\n161#1:273,5\n66#1:246,2\n87#1:254,2\n108#1:262,2\n150#1:270,2\n169#1:278,2\n176#1:280,2\n182#1:282\n182#1:285\n193#1:283,2\n215#1:286,2\n*E\n"})
/* loaded from: classes2.dex */
public final class pym {

    @NotNull
    public static final pym a = new pym();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex SLOT_INDEX_REGEX = new Regex("slot_(\\d+)");

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Regex CUSTOM_LAYER_INDEX_REGEX = new Regex("(?:bg|fg)_(\\d+)\\.png", RegexOption.IGNORE_CASE);
    public static final int d = 8;

    public static /* synthetic */ String k(pym pymVar, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = "src";
        }
        return pymVar.j(str, str2, i, str3);
    }

    public final boolean a(File packRoot) {
        File[] fileArrListFiles;
        File file = new File(packRoot, "images/custom");
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "src_", false, 2, (Object) null)) {
                        return true;
                    }
                    String name2 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (StringsKt.startsWith$default(name2, "video_", false, 2, (Object) null)) {
                        return true;
                    }
                    String name3 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (StringsKt.startsWith$default(name3, "portrait_video_", false, 2, (Object) null)) {
                        return true;
                    }
                    String name4 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                    if (StringsKt.startsWith$default(name4, "reedit_", false, 2, (Object) null)) {
                        return true;
                    }
                    String name5 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                    if (StringsKt.startsWith$default(name5, "bg_", false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String b(String path) {
        File file = new File(path);
        if (!file.isAbsolute()) {
            return null;
        }
        if (file.isFile()) {
            file = file.getParentFile();
        }
        for (int i = 0; i < 8 && file != null; i++) {
            pym pymVar = a;
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            if (pymVar.d(absolutePath)) {
                return file.getAbsolutePath();
            }
            file = file.getParentFile();
        }
        return null;
    }

    @Nullable
    public final String c(@NotNull List<String> candidateRoots, @NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(candidateRoots, "candidateRoots");
        Intrinsics.checkNotNullParameter(items, "items");
        List<String> list = candidateRoots;
        for (String str : CollectionsKt.distinct(CollectionsKt.filterNotNull(list))) {
            if (a.d(str)) {
                hnp.a("TemplatePackagedPathResolver", "inferPackRoot hit candidate=" + str);
                return str;
            }
        }
        for (TemplateImageItem templateImageItem : items) {
            for (String str2 : SequencesKt.filterNotNull(SequencesKt.sequenceOf((Object[]) new String[]{templateImageItem.getBgPath(), templateImageItem.getFgPath(), templateImageItem.getSourceUri(), templateImageItem.getUserImagePath(), templateImageItem.getCover(), templateImageItem.getVideoFusedUri(), templateImageItem.getDofBitmapPath()}))) {
                String strB = a.b(str2);
                if (strB != null) {
                    hnp.a("TemplatePackagedPathResolver", "inferPackRoot hit fromPath=" + str2 + " root=" + strB);
                    return strB;
                }
            }
        }
        return (String) CollectionsKt.firstOrNull(CollectionsKt.filterNotNull(list));
    }

    public final boolean d(String root) {
        File file = new File(root);
        if (new File(file, "template.json").isFile()) {
            return new File(file, "images/custom").isDirectory() || new File(file, "images/custom/bg_0.png").isFile() || new File(file, "images/custom/bg_0.jpg").isFile() || a(file);
        }
        return false;
    }

    @Nullable
    public final Integer e(@Nullable String path) {
        List<String> groupValues;
        String str;
        List<String> groupValues2;
        String str2;
        Integer intOrNull;
        if (path == null || StringsKt.isBlank(path)) {
            return null;
        }
        String strReplace$default = StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
        MatchResult matchResultFind$default = Regex.find$default(SLOT_INDEX_REGEX, strReplace$default, 0, 2, null);
        if (matchResultFind$default != null && (groupValues2 = matchResultFind$default.getGroupValues()) != null && (str2 = (String) CollectionsKt.getOrNull(groupValues2, 1)) != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            return Integer.valueOf(intOrNull.intValue());
        }
        MatchResult matchResultFind$default2 = Regex.find$default(CUSTOM_LAYER_INDEX_REGEX, strReplace$default, 0, 2, null);
        if (matchResultFind$default2 == null || (groupValues = matchResultFind$default2.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str);
    }

    @Nullable
    public final String f(@Nullable String packRoot, @Nullable String widgetId, int index) {
        return h(packRoot, widgetId, index, "black_source_video");
    }

    @Nullable
    public final String g(@Nullable String packRoot, @Nullable String widgetId, int index) {
        return h(packRoot, widgetId, index, "mask_video");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String h(String packRoot, String widgetId, int index, String prefix) throws IOException {
        Object next;
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            return null;
        }
        if (widgetId == null) {
            widgetId = "idx" + index;
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = widgetId.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = widgetId.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "idx" + index;
        }
        File fileK = q1n.a.k(packRoot);
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(fileK, prefix + "_" + string + ".mp4"), new File(fileK, prefix + "_" + widgetId + ".mp4"), new File(fileK, prefix + "_idx" + index + ".mp4")}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.length() > 0) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(@Nullable String packRoot, @Nullable String widgetId, int index) throws IOException {
        Object next;
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            return null;
        }
        if (widgetId == null) {
            widgetId = "idx" + index;
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = widgetId.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = widgetId.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "idx" + index;
        }
        q1n q1nVar = q1n.a;
        File fileK = q1nVar.k(packRoot);
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(fileK, "portrait_video_" + string + ".mp4"), new File(fileK, "portrait_video_" + widgetId + ".mp4"), new File(fileK, "portrait_video_idx" + index + ".mp4"), q1nVar.l(packRoot, string), q1nVar.l(packRoot, widgetId)}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.length() > 0) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String j(@Nullable String packRoot, @Nullable String widgetId, int index, @NotNull String prefix) throws IOException {
        Object next;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            return null;
        }
        if (widgetId == null) {
            widgetId = "idx" + index;
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = widgetId.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = widgetId.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "idx" + index;
        }
        File fileK = q1n.a.k(packRoot);
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(fileK, prefix + "_" + string + ".png"), new File(fileK, prefix + "_" + widgetId + ".png"), new File(fileK, prefix + "_idx" + index + ".png")}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.length() > 0) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String l(@Nullable String packRoot, @Nullable String widgetId, int index) throws IOException {
        Object next;
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            return null;
        }
        if (widgetId == null) {
            widgetId = "idx" + index;
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = widgetId.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = widgetId.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "idx" + index;
        }
        q1n q1nVar = q1n.a;
        File fileK = q1nVar.k(packRoot);
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(fileK, "stroke_cover_" + string + ".png"), new File(fileK, "stroke_cover_" + widgetId + ".png"), new File(fileK, "stroke_cover_idx" + index + ".png"), q1nVar.q(packRoot, string), q1nVar.q(packRoot, widgetId)}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.length() > 0) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    @Nullable
    public final String m(@Nullable String packRoot, @Nullable String widgetId, int index) {
        return h(packRoot, widgetId, index, "stroke_mask_video");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String n(@Nullable String packRoot, @Nullable String widgetId, int index) throws IOException {
        Object next;
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            return null;
        }
        if (widgetId == null) {
            widgetId = "idx" + index;
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = widgetId.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = widgetId.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "idx" + index;
        }
        q1n q1nVar = q1n.a;
        File fileK = q1nVar.k(packRoot);
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(fileK, "video_" + string + ".mp4"), new File(fileK, "video_" + widgetId + ".mp4"), new File(fileK, "video_idx" + index + ".mp4"), q1nVar.r(packRoot, string), q1nVar.r(packRoot, widgetId)}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.length() > 0) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    @Nullable
    public final String o(@Nullable String path, @Nullable String packRoot) {
        if (path != null && !StringsKt.isBlank(path)) {
            String string = StringsKt.trim((CharSequence) path).toString();
            if (StringsKt.startsWith$default(string, "content://", false, 2, (Object) null)) {
                return string;
            }
            File file = new File(string);
            if (file.isAbsolute() && file.exists() && file.isFile()) {
                return file.getAbsolutePath();
            }
            if (packRoot != null && !StringsKt.isBlank(packRoot)) {
                File file2 = new File(packRoot, StringsKt.trimStart(string, '/'));
                if (file2.exists() && file2.isFile()) {
                    return file2.getAbsolutePath();
                }
            }
            if (!file.isAbsolute() && file.exists() && file.isFile()) {
                return file.getAbsolutePath();
            }
        }
        return null;
    }

    @Nullable
    public final String p(@NotNull String packRoot, int slotIndex, @NotNull String layerPrefix) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(layerPrefix, "layerPrefix");
        File fileI = q1n.a.i(packRoot, slotIndex, layerPrefix);
        if (!fileI.isFile() || fileI.length() <= 0) {
            fileI = null;
        }
        if (fileI != null) {
            return fileI.getAbsolutePath();
        }
        return null;
    }
}
