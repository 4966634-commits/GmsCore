package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/woe;", "Lcom/oplus/aiunit/vision/w74;", "<init>", "()V", "", "packageResourceRoot", "", "b", "(Ljava/lang/String;)V", "c", "Lcom/oplus/aiunit/vision/v74;", "item", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/v74;)V", "relativePath", "e", "(Ljava/lang/String;)Ljava/lang/String;", "root", "child", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "WINDOWS_DRIVE_PREFIX", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConvertedImageFileWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConvertedImageFileWriter.kt\ncom/heytap/facekit/packageBin/image/writer/PlatformConvertedImageFileWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1#2:114\n766#3:115\n857#3,2:116\n2624#3,3:118\n*S KotlinDebug\n*F\n+ 1 ConvertedImageFileWriter.kt\ncom/heytap/facekit/packageBin/image/writer/PlatformConvertedImageFileWriter\n*L\n97#1:115\n97#1:116,2\n99#1:118,3\n*E\n"})
/* loaded from: classes8.dex */
public final class woe implements w74 {

    @NotNull
    public static final woe a = new woe();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex WINDOWS_DRIVE_PREFIX = new Regex("^[A-Za-z]:");

    @Override // com.oplus.aiunit.vision.w74
    public void a(@NotNull String packageResourceRoot, @NotNull ConvertedImageFileItem item) {
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(item, "item");
        if (StringsKt.isBlank(packageResourceRoot)) {
            return;
        }
        String strD = d(d(packageResourceRoot, "pic"), e(item.getRelativePath()));
        PlatformFileIO_androidKt.e(strD);
        PlatformFileIO_androidKt.j(strD, item.getBytes());
    }

    public void b(@NotNull String packageResourceRoot) {
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        if (StringsKt.isBlank(packageResourceRoot)) {
            return;
        }
        String strD = d(packageResourceRoot, "pic");
        PlatformFileIO_androidKt.d(strD);
        PlatformFileIO_androidKt.a(strD);
    }

    public void c(@NotNull String packageResourceRoot) {
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        if (StringsKt.isBlank(packageResourceRoot)) {
            return;
        }
        PlatformFileIO_androidKt.c(d(packageResourceRoot, "pic"));
    }

    public final String d(String root, String child) {
        if (StringsKt.isBlank(root)) {
            return child;
        }
        return StringsKt.trimEnd(root, '/', AbstractJsonLexerKt.STRING_ESC) + "/" + StringsKt.trimStart(child, '/', AbstractJsonLexerKt.STRING_ESC);
    }

    @NotNull
    public final String e(@NotNull String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        String string = StringsKt.trim((CharSequence) relativePath).toString();
        if (string.length() <= 0) {
            throw new IllegalArgumentException("relativePath must not be blank");
        }
        if (StringsKt.startsWith$default((CharSequence) string, '/', false, 2, (Object) null) || StringsKt.startsWith$default((CharSequence) string, AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) {
            throw new IllegalArgumentException(("relativePath must be relative: " + relativePath).toString());
        }
        if (WINDOWS_DRIVE_PREFIX.matches(string)) {
            throw new IllegalArgumentException(("relativePath must not contain drive prefix: " + relativePath).toString());
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(string, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null), new char[]{'/'}, false, 0, 6, (Object) null);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException(("relativePath must contain valid segments: " + relativePath).toString());
        }
        if (!arrayList.isEmpty()) {
            for (String str : arrayList) {
                if (Intrinsics.areEqual(str, "..") || Intrinsics.areEqual(str, ".")) {
                    throw new IllegalArgumentException(("relativePath must not contain traversal segments: " + relativePath).toString());
                }
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "/", null, null, 0, null, null, 62, null);
    }
}
