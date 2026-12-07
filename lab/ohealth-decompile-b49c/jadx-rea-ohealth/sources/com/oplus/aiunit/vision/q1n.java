package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010!\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u001fJ\u0015\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u001aJ\u001d\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b+\u0010\u001fJ\u0015\u0010-\u001a\u00020,2\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020,2\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b/\u0010.J\u0015\u00100\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\u001aJ\u001d\u00101\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b1\u0010'J\u001d\u00103\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0007¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u001aJ\u0015\u00106\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b6\u0010\u001aJ\u0015\u00107\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b7\u0010\u001aJ\u0015\u00108\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b8\u0010\u001aJ%\u00109\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b=\u0010\u0013J\u001d\u0010>\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\u001fJ\u001d\u0010?\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b?\u0010\u001fJ\u001d\u0010@\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\u001fJ\u0015\u0010A\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\bA\u0010\u0013J\u001d\u0010B\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\bB\u0010\u001fJ\u001b\u0010E\u001a\u00020\u00072\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070C¢\u0006\u0004\bE\u0010FJ!\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00140G2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00140G¢\u0006\u0004\bI\u0010JJ\u001d\u0010K\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bK\u0010\u0018J\u0015\u0010L\u001a\u00020,2\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\bL\u0010.J\u001d\u0010M\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\bM\u0010<J3\u0010O\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00072\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bR\u0010\u0013JE\u0010V\u001a\u0004\u0018\u00010\u00072\b\u0010S\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010U\u001a\u00020\u0007¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\bY\u0010<J\u0015\u0010Z\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u0007¢\u0006\u0004\bZ\u0010\u0013R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00070G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010[¨\u0006]"}, d2 = {"Lcom/oplus/aiunit/vision/q1n;", "", "<init>", "()V", "", "index", "", "", "used", "b", "(ILjava/util/Set;)Ljava/lang/String;", "tempRoot", "packageName", "templateId", "Ljava/io/File;", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "widgetKey", "K", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "packIndex", "C", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)Ljava/lang/String;", "I", "(I)Ljava/lang/String;", "slotKey", "B", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "L", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "w", "P", "M", "slotIndex", UserInfo.SEX_OTHER, "packRoot", "N", "(Ljava/lang/String;I)Ljava/io/File;", "k", "(Ljava/lang/String;)Ljava/io/File;", "fileName", "d", "", "y", "(Ljava/lang/String;)Z", "c", TtmlNode.TAG_P, "o", "prefix", "j", "(ILjava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "f", "g", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;ILjava/lang/String;)Ljava/io/File;", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "r", CmcdData.STREAM_TYPE_LIVE, "q", "n", CmcdData.OBJECT_TYPE_MANIFEST, "", "allocatedIds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Collection;)Ljava/lang/String;", "", "items", "z", "(Ljava/util/List;)Ljava/util/List;", "J", "x", "G", "legacyPackIndex", "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/io/File;", "path", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "rawPath", "editableWorkspaceRoot", "customLayerPrefix", UserInfo.SEX_FEMALE, "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "basePath", "H", "v", "Ljava/util/List;", "PACK_COVER_FILE_NAMES", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSlotWorkspace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSlotWorkspace.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateSlotWorkspace\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,413:1\n1#2:414\n1#2:425\n1617#3,9:415\n1869#3:424\n1870#3:426\n1626#3:427\n1573#3:428\n1604#3,4:429\n295#3,2:439\n295#3,2:441\n360#3,7:443\n434#4:433\n507#4,5:434\n*S KotlinDebug\n*F\n+ 1 TemplateSlotWorkspace.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateSlotWorkspace\n*L\n226#1:425\n226#1:415,9\n226#1:424\n226#1:426\n226#1:427\n246#1:428\n246#1:429,4\n308#1:439,2\n326#1:441,2\n354#1:443,7\n259#1:433\n259#1:434,5\n*E\n"})
/* loaded from: classes2.dex */
public final class q1n {

    @NotNull
    public static final q1n a = new q1n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> PACK_COVER_FILE_NAMES = CollectionsKt.listOf((Object[]) new String[]{"preview.png", "edit.png", "preview_small.png"});
    public static final int c = 8;

    public static /* synthetic */ File E(q1n q1nVar, String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        return q1nVar.D(str, str2, str3, num);
    }

    @Nullable
    public final String A(@Nullable String path) {
        Object next;
        if (path != null && !StringsKt.isBlank(path)) {
            Iterator it = StringsKt.split$default((CharSequence) StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null), new char[]{'/'}, false, 0, 6, (Object) null).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (StringsKt.startsWith$default((String) next, "slot_", false, 2, (Object) null)) {
                    break;
                }
            }
            String str = (String) next;
            if (str == null) {
                return null;
            }
            String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "slot_");
            if (!StringsKt.isBlank(strRemovePrefix)) {
                return strRemovePrefix;
            }
        }
        return null;
    }

    @NotNull
    public final String B(@NotNull String tempRoot, @NotNull String packageName, @NotNull String templateId, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        String absolutePath = u(tempRoot, packageName, templateId).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return G(absolutePath, slotKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String C(@NotNull TemplateImageItem item, int packIndex) {
        Intrinsics.checkNotNullParameter(item, "item");
        String widgetId = item.getWidgetId();
        if (widgetId == null) {
            widgetId = I(packIndex);
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        return K(widgetId);
    }

    @Nullable
    public final File D(@NotNull String tempRoot, @NotNull String slotKey, @NotNull String fileName, @Nullable Integer legacyPackIndex) {
        Object next;
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (StringsKt.isBlank(fileName)) {
            return null;
        }
        String strK = K(slotKey);
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(w(tempRoot, strK), fileName), new File(P(tempRoot, strK), fileName), new File(L(tempRoot, strK), fileName)}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.exists()) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            return file2;
        }
        String string = legacyPackIndex != null ? legacyPackIndex.toString() : null;
        if (string == null || Intrinsics.areEqual(string, strK)) {
            return null;
        }
        return D(tempRoot, string, fileName, null);
    }

    @Nullable
    public final String F(@Nullable String rawPath, @NotNull TemplateImageItem item, int packIndex, @Nullable String editableWorkspaceRoot, @Nullable String packRoot, @NotNull String customLayerPrefix) {
        String name;
        File fileE;
        String absolutePath;
        String absolutePath2;
        String path;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(customLayerPrefix, "customLayerPrefix");
        if (rawPath != null && !StringsKt.isBlank(rawPath)) {
            if (StringsKt.startsWith$default(rawPath, "file://", false, 2, (Object) null)) {
                path = Uri.parse(rawPath).getPath();
                if (path == null) {
                    path = "";
                }
            } else {
                path = rawPath;
            }
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                return rawPath;
            }
        }
        if (rawPath != null && (name = new File(StringsKt.replace$default(rawPath, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null)).getName()) != null) {
            String str = !StringsKt.isBlank(name) ? name : null;
            if (str != null && editableWorkspaceRoot != null) {
                String str2 = !StringsKt.isBlank(editableWorkspaceRoot) ? editableWorkspaceRoot : null;
                if (str2 != null) {
                    q1n q1nVar = a;
                    File fileD = q1nVar.D(str2, q1nVar.C(item, packIndex), str, Integer.valueOf(packIndex));
                    if (fileD != null && (absolutePath2 = fileD.getAbsolutePath()) != null) {
                        return absolutePath2;
                    }
                    String strA = q1nVar.A(rawPath);
                    if (strA != null && (fileE = E(q1nVar, str2, strA, str, null, 8, null)) != null && (absolutePath = fileE.getAbsolutePath()) != null) {
                        return absolutePath;
                    }
                }
            }
        }
        return null;
    }

    @NotNull
    public final String G(@NotNull String tempRoot, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        String absolutePath = w(tempRoot, slotKey).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @NotNull
    public final String H(@NotNull String basePath, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return G(v(basePath), slotKey);
    }

    @NotNull
    public final String I(int packIndex) {
        return K(b(RangesKt.coerceAtLeast(packIndex, 0), SetsKt.emptySet()));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String J(@NotNull TemplateImageItem item, int index) throws IOException {
        Intrinsics.checkNotNullParameter(item, "item");
        String widgetId = item.getWidgetId();
        if (widgetId == null) {
            widgetId = b(index, SetsKt.emptySet());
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
        return StringsKt.isBlank(string) ? a.b(index, SetsKt.emptySet()) : string;
    }

    @NotNull
    public final String K(@NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return StringsKt.replace$default(new Regex("[/\\\\]").replace(widgetKey, "_"), "..", "_", false, 4, (Object) null);
    }

    @NotNull
    public final File L(@NotNull String tempRoot, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return new File(tempRoot, "slot_" + K(slotKey));
    }

    @NotNull
    public final File M(@NotNull String tempRoot, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        File file = new File(w(tempRoot, slotKey), "export");
        file.mkdirs();
        return file;
    }

    @NotNull
    public final File N(@NotNull String packRoot, int slotIndex) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        File file = new File(packRoot, O(slotIndex));
        file.mkdirs();
        return file;
    }

    @NotNull
    public final String O(int slotIndex) {
        return "images/slot_" + slotIndex + "/img";
    }

    @NotNull
    public final File P(@NotNull String tempRoot, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        File file = new File(L(tempRoot, slotKey), MimeTypes.BASE_TYPE_VIDEO);
        file.mkdirs();
        return file;
    }

    @NotNull
    public final String a(@NotNull Collection<String> allocatedIds) {
        Intrinsics.checkNotNullParameter(allocatedIds, "allocatedIds");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = allocatedIds.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return "100";
        }
        int iIntValue = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) set)).intValue();
        do {
            iIntValue += 100;
        } while (set.contains(Integer.valueOf(iIntValue)));
        return String.valueOf(iIntValue);
    }

    public final String b(int index, Set<String> used) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(index, 0) * 100;
        do {
            iCoerceAtLeast += 100;
        } while (used.contains(String.valueOf(iCoerceAtLeast)));
        return String.valueOf(iCoerceAtLeast);
    }

    public final boolean c(@NotNull String packRoot) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        File file = new File(packRoot, "images");
        Iterator<String> it = PACK_COVER_FILE_NAMES.iterator();
        boolean z = true;
        while (it.hasNext()) {
            File file2 = new File(file, it.next());
            if (file2.exists() && !file2.delete()) {
                z = false;
            }
        }
        return z;
    }

    @NotNull
    public final File d(@NotNull String packRoot, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new File(k(packRoot), fileName);
    }

    @NotNull
    public final String e(int slotIndex) {
        return j(slotIndex, "fg");
    }

    @NotNull
    public final String f(int slotIndex) {
        return "bg_kit_" + slotIndex + ".jpg";
    }

    @NotNull
    public final String g(int slotIndex) {
        return "images/custom/" + f(slotIndex);
    }

    @NotNull
    public final String h(int slotIndex) {
        return j(slotIndex, "fg_kit");
    }

    @NotNull
    public final File i(@NotNull String packRoot, int slotIndex, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return new File(k(packRoot), prefix + "_" + slotIndex + ".png");
    }

    @NotNull
    public final String j(int slotIndex, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return "images/custom/" + prefix + "_" + slotIndex + ".png";
    }

    @NotNull
    public final File k(@NotNull String packRoot) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        File file = new File(packRoot, "images/custom");
        file.mkdirs();
        return file;
    }

    @NotNull
    public final File l(@NotNull String packRoot, @NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return new File(k(packRoot), "portrait_video_" + K(widgetKey) + ".mp4");
    }

    @NotNull
    public final File m(@NotNull String packRoot, @NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return new File(k(packRoot), "reedit_" + K(widgetKey) + ".png");
    }

    @NotNull
    public final String n(@NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return "images/custom/reedit_" + K(widgetKey) + ".png";
    }

    @NotNull
    public final File o(@NotNull String packRoot, int index) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        return new File(k(packRoot), "sticker_" + RangesKt.coerceAtLeast(index, 0) + ".png");
    }

    @NotNull
    public final String p(int index) {
        return "images/custom/sticker_" + RangesKt.coerceAtLeast(index, 0) + ".png";
    }

    @NotNull
    public final File q(@NotNull String packRoot, @NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return new File(k(packRoot), "stroke_cover_" + K(widgetKey) + ".png");
    }

    @NotNull
    public final File r(@NotNull String packRoot, @NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return new File(k(packRoot), "video_" + K(widgetKey) + ".mp4");
    }

    @NotNull
    public final String s(@NotNull String widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        return "images/custom/video_" + K(widgetKey) + ".mp4";
    }

    @NotNull
    public final String t(@NotNull String widgetKey, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return "images/custom/" + prefix + "_" + widgetKey + ".png";
    }

    @NotNull
    public final File u(@NotNull String tempRoot, @NotNull String packageName, @NotNull String templateId) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        File file = new File(tempRoot, packageName + "_" + templateId);
        file.mkdirs();
        return file;
    }

    @NotNull
    public final String v(@NotNull String path) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        while (true) {
            if (file == null) {
                break;
            }
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "slot_", false, 2, (Object) null)) {
                File parentFile = file.getParentFile();
                if (parentFile == null || (absolutePath = parentFile.getAbsolutePath()) == null) {
                    break;
                }
                return absolutePath;
            }
            file = file.getParentFile();
        }
        return path;
    }

    @NotNull
    public final File w(@NotNull String tempRoot, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(tempRoot, "tempRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        File file = new File(L(tempRoot, slotKey), "img");
        file.mkdirs();
        return file;
    }

    public final boolean x(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String lowerCase = fileName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.startsWith$default(lowerCase, "src_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "dof_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "reedit_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "video_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "portrait_video_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "mask_video_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "stroke_mask_video_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "black_source_video_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "stroke_cover_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "stroke_border_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "user_pick_", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "sticker_", false, 2, (Object) null);
    }

    public final boolean y(@NotNull String packRoot) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        File file = new File(packRoot, "images");
        file.mkdirs();
        for (String str : PACK_COVER_FILE_NAMES) {
            File fileD = d(packRoot, str);
            if (!fileD.exists()) {
                return false;
            }
            ep7 ep7Var = ep7.a;
            String absolutePath = fileD.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            if (!ep7Var.d(absolutePath, absolutePath2, str) || !new File(file, str).exists()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final List<TemplateImageItem> z(@NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return items;
        }
        Set<String> linkedHashSet = new LinkedHashSet<>();
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItemCopy$default = (TemplateImageItem) obj;
            String widgetId = templateImageItemCopy$default.getWidgetId();
            if (widgetId == null || StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null || linkedHashSet.contains(widgetId)) {
                widgetId = a.b(i, linkedHashSet);
            }
            linkedHashSet.add(widgetId);
            if (!Intrinsics.areEqual(widgetId, templateImageItemCopy$default.getWidgetId())) {
                templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, widgetId, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -262145, -1, 3, null);
            }
            arrayList.add(templateImageItemCopy$default);
            i = i2;
        }
        return arrayList;
    }
}
