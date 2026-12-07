package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/r0h;", "", "<init>", "()V", "", "root", "logical", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "folder", "d", "relativePath", "c", "f", "(Ljava/lang/String;)Ljava/lang/String;", ResourcesUtil.ResourceType.RAW, "b", "child", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class r0h {

    @NotNull
    public static final r0h a = new r0h();

    @NotNull
    public final String a(@NotNull String root, @NotNull String child) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(child, "child");
        if (StringsKt.isBlank(root)) {
            return child;
        }
        return StringsKt.trimEnd(root, '/') + "/" + StringsKt.trimStart(child, '/');
    }

    @NotNull
    public final String b(@NotNull String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.startsWith$default((CharSequence) string, '/', false, 2, (Object) null)) {
            string = StringsKt.trimStart(string, '/');
        }
        return StringsKt.removePrefix(StringsKt.removePrefix(string, (CharSequence) "./"), (CharSequence) "images/");
    }

    @NotNull
    public final String c(@NotNull String root, @NotNull String relativePath) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        String string = StringsKt.trim((CharSequence) relativePath).toString();
        if (string.length() == 0) {
            return "";
        }
        if (StringsKt.isBlank(root)) {
            return string;
        }
        String strRemovePrefix = StringsKt.removePrefix(string, (CharSequence) "./");
        if (StringsKt.startsWith$default((CharSequence) strRemovePrefix, '/', false, 2, (Object) null)) {
            strRemovePrefix = StringsKt.trimStart(strRemovePrefix, '/');
        }
        return a(a(root, "fonts"), StringsKt.removePrefix(strRemovePrefix, (CharSequence) "fonts/"));
    }

    @NotNull
    public final String d(@NotNull String root, @NotNull String folder) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(folder, "folder");
        String string = StringsKt.trim((CharSequence) folder).toString();
        if (string.length() == 0) {
            return "";
        }
        if (StringsKt.isBlank(root)) {
            return string;
        }
        String strB = b(string);
        return strB.length() == 0 ? "" : a(a(root, "images"), strB);
    }

    @NotNull
    public final String e(@NotNull String root, @Nullable String logical) {
        Intrinsics.checkNotNullParameter(root, "root");
        String string = logical != null ? StringsKt.trim((CharSequence) logical).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return "";
        }
        if (StringsKt.isBlank(root)) {
            return string;
        }
        return a(a(root, "images"), b(string));
    }

    @NotNull
    public final String f(@NotNull String root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return StringsKt.isBlank(root) ? "images/preview.png" : a(root, "images/preview.png");
    }
}
