package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/x0n;", "", "<init>", "()V", "", "fileName", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "", "slotIndex", "prefix", "", "b", "(ILjava/lang/String;)Ljava/util/List;", "", "Ljava/util/Set;", "legacyGenericLayers", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class x0n {

    @NotNull
    public static final x0n a = new x0n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> legacyGenericLayers = SetsKt.setOf((Object[]) new String[]{"fg.png", "bg.jpg", "fg.jpg", "bg.png"});
    public static final int c = 8;

    public final boolean a(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Set<String> set = legacyGenericLayers;
        String lowerCase = fileName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    @NotNull
    public final List<String> b(int slotIndex, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        String strJ = q1n.a.j(slotIndex, prefix);
        if (!Intrinsics.areEqual(prefix, "bg")) {
            return CollectionsKt.listOf(strJ);
        }
        return CollectionsKt.listOf((Object[]) new String[]{StringsKt.removeSuffix(strJ, (CharSequence) ".png") + ".jpg", strJ});
    }
}
