package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u0007J\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/bt6;", "", "<init>", "()V", "", "slotKey", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/io/File;", "imgRoot", "e", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "widgetId", "f", "saveDirPath", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "d", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "", "c", "(Landroid/content/Context;Landroid/net/Uri;)Z", "g", "mime", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditorPathConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorPathConstants.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/EditorPathConstants\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,87:1\n1#2:88\n1069#3,2:89\n*S KotlinDebug\n*F\n+ 1 EditorPathConstants.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/EditorPathConstants\n*L\n45#1:89,2\n*E\n"})
/* loaded from: classes2.dex */
public final class bt6 {

    @NotNull
    public static final bt6 a = new bt6();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r6.equals(androidx.media3.common.MimeTypes.VIDEO_MP4) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        if (r6.equals("video/3gpp2") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0077, code lost:
    
        if (r6.equals(androidx.media3.common.MimeTypes.VIDEO_H263) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x007a, code lost:
    
        return "mp4";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String mime) {
        if (mime != null) {
            switch (mime.hashCode()) {
                case -1664118616:
                    break;
                case -1662095187:
                    if (mime.equals(MimeTypes.VIDEO_WEBM)) {
                        return "webm";
                    }
                    break;
                case -1487464693:
                    if (mime.equals(MimeTypes.IMAGE_HEIC)) {
                        return "heic";
                    }
                    break;
                case -1487464690:
                    if (mime.equals(MimeTypes.IMAGE_HEIF)) {
                        return "heic";
                    }
                    break;
                case -1487018032:
                    if (mime.equals(MimeTypes.IMAGE_WEBP)) {
                        return "webp";
                    }
                    break;
                case -879258763:
                    if (mime.equals(MimeTypes.IMAGE_PNG)) {
                        return "png";
                    }
                    break;
                case -107252314:
                    if (mime.equals("video/quicktime")) {
                        return "mov";
                    }
                    break;
                case -48069494:
                    break;
                case 1331848029:
                    break;
                case 2039520277:
                    if (mime.equals(MimeTypes.VIDEO_MATROSKA)) {
                        return "mkv";
                    }
                    break;
            }
        }
        if (mime != null && StringsKt.startsWith$default(mime, "video/", false, 2, (Object) null)) {
            return "mp4";
        }
        if (mime != null) {
            StringsKt.startsWith$default(mime, "image/", false, 2, (Object) null);
        }
        return "jpg";
    }

    @NotNull
    public final File b(@NotNull String saveDirPath, @NotNull String widgetId) {
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        File file = new File(new File(q1n.a.v(saveDirPath), "slot_" + g(widgetId)), "img");
        file.mkdirs();
        return file;
    }

    public final boolean c(@NotNull Context context, @NotNull Uri uri) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String type = context.getContentResolver().getType(uri);
        if (type != null && StringsKt.startsWith$default(type, "video/", false, 2, (Object) null)) {
            return true;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            lowerCase = lastPathSegment.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        return StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mov", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mkv", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".3gp", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String d(@NotNull Context context, @NotNull Uri uri) {
        String strSubstringAfterLast;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String lastPathSegment = uri.getLastPathSegment();
        String lowerCase = null;
        if (lastPathSegment != null && (strSubstringAfterLast = StringsKt.substringAfterLast(lastPathSegment, '.', "")) != null) {
            if (StringsKt.isBlank(strSubstringAfterLast) || strSubstringAfterLast.length() > 5) {
                strSubstringAfterLast = null;
                if (strSubstringAfterLast != null) {
                    String lowerCase2 = strSubstringAfterLast.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 != null) {
                        return lowerCase2;
                    }
                }
            } else {
                for (int i = 0; i < strSubstringAfterLast.length(); i++) {
                    if (!Character.isLetterOrDigit(strSubstringAfterLast.charAt(i))) {
                        strSubstringAfterLast = null;
                        break;
                    }
                }
                if (strSubstringAfterLast != null) {
                }
            }
        }
        String type = context.getContentResolver().getType(uri);
        if (type != null) {
            lowerCase = type.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return a(lowerCase);
    }

    @NotNull
    public final File e(@NotNull File imgRoot, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(imgRoot, "imgRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return new File(new File(imgRoot, "edit"), h(slotKey));
    }

    @NotNull
    public final String f(@Nullable String widgetId) {
        if (widgetId == null) {
            return "noid";
        }
        if (StringsKt.isBlank(widgetId)) {
            widgetId = null;
        }
        return widgetId == null ? "noid" : widgetId;
    }

    public final String g(String widgetId) {
        return StringsKt.replace$default(new Regex("[/\\\\]").replace(widgetId, "_"), "..", "_", false, 4, (Object) null);
    }

    @NotNull
    public final String h(@NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return "slot_export_" + slotKey;
    }
}
