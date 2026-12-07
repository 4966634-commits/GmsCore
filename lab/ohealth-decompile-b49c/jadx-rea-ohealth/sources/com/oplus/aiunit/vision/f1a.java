package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/f1a;", "", "<init>", "()V", "", "rawPath", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "profile", "", "e", "(Ljava/lang/String;Lcom/heytap/facekit/converter/context/DeviceProfile;)I", "reason", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "", "rawPaths", "b", "(Ljava/util/List;Ljava/lang/String;)V", "d", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageFormatResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFormatResolver.kt\ncom/heytap/facekit/converter/image/ImageFormatResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1549#2:105\n1620#2,3:106\n*S KotlinDebug\n*F\n+ 1 ImageFormatResolver.kt\ncom/heytap/facekit/converter/image/ImageFormatResolver\n*L\n79#1:105\n79#1:106,3\n*E\n"})
/* loaded from: classes8.dex */
public final class f1a {

    @NotNull
    public static final f1a a = new f1a();

    @NotNull
    public final String a(@NotNull String rawPath) {
        Intrinsics.checkNotNullParameter(rawPath, "rawPath");
        if (rawPath.length() == 0) {
            return "";
        }
        String str = rawPath;
        int iMax = Math.max(StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) str, AbstractJsonLexerKt.STRING_ESC, 0, false, 6, (Object) null));
        if (iMax >= 0) {
            String strSubstring = str.substring(iMax + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            str = strSubstring;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0 || iLastIndexOf$default == str.length() - 1) {
            return "";
        }
        String strSubstring2 = str.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        String lowerCase = strSubstring2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    public final void b(@NotNull List<String> rawPaths, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(rawPaths, "rawPaths");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Iterator<String> it = rawPaths.iterator();
        while (it.hasNext()) {
            c(it.next(), reason);
        }
    }

    public final void c(@NotNull String rawPath, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(rawPath, "rawPath");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String strA = a(rawPath);
        if (Intrinsics.areEqual(strA, "png")) {
            return;
        }
        throw new IllegalArgumentException(reason + ": ext='" + strA + "' path=" + rawPath);
    }

    public final void d(@NotNull List<String> rawPaths) {
        Intrinsics.checkNotNullParameter(rawPaths, "rawPaths");
        if (rawPaths.size() <= 1) {
            return;
        }
        List<String> list = rawPaths;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.a((String) it.next()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.size() <= 1) {
            return;
        }
        List listTake = CollectionsKt.take(list, 5);
        throw new IllegalStateException("组内素材扩展名不一致：扩展名集合=" + set + "，路径示例（前" + listTake.size() + "条）=" + listTake);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r2.equals("jpg") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        return r4.getImageFormatOpaque();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r2.equals("jpeg") != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(@NotNull String rawPath, @NotNull DeviceProfile profile) {
        Intrinsics.checkNotNullParameter(rawPath, "rawPath");
        Intrinsics.checkNotNullParameter(profile, "profile");
        String strA = a(rawPath);
        int iHashCode = strA.hashCode();
        if (iHashCode != 105441) {
            if (iHashCode != 111145) {
                if (iHashCode == 3268712) {
                }
            } else if (strA.equals("png")) {
                return profile.getImageFormatAlpha();
            }
            throw new IllegalArgumentException("不支持的图片扩展名: ext='" + strA + "' path=" + rawPath + "（仅允许 png / jpg / jpeg）");
        }
    }
}
