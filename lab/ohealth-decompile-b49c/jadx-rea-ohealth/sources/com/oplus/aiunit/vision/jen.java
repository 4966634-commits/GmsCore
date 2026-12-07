package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/jen;", "", "<init>", "()V", "", "source", "fontId", "weightSubdir", "Lkotlin/Function1;", "", "assetExists", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "assetDir", "", "digit", "c", "(Ljava/lang/String;I)Ljava/lang/String;", "colonAssetName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class jen {

    @NotNull
    public static final jen a = new jen();

    @NotNull
    public final String a(@NotNull String assetDir, @NotNull String colonAssetName) {
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(colonAssetName, "colonAssetName");
        return (StringsKt.trimEnd(assetDir, '/') + "/") + colonAssetName + ".png";
    }

    @Nullable
    public final String b(@Nullable String source, @Nullable String fontId, @Nullable String weightSubdir, @NotNull Function1<? super String, Boolean> assetExists) {
        Intrinsics.checkNotNullParameter(assetExists, "assetExists");
        if (source == null || StringsKt.isBlank(source) || fontId == null || StringsKt.isBlank(fontId)) {
            return null;
        }
        String str = StringsKt.trimEnd(source, '/') + "/" + fontId;
        if (weightSubdir != null && !StringsKt.isBlank(weightSubdir)) {
            String str2 = str + "/" + weightSubdir + "/";
            if (assetExists.invoke(str2 + "00.png").booleanValue()) {
                return str2;
            }
        }
        return str + "/";
    }

    @NotNull
    public final String c(@NotNull String assetDir, int digit) {
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        return (StringsKt.trimEnd(assetDir, '/') + "/") + StringsKt.padStart(String.valueOf(digit), 2, '0') + ".png";
    }
}
