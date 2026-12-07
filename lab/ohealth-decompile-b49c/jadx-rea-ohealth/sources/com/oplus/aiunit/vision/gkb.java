package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/gkb;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/ix6;", "context", "Lcom/oplus/aiunit/vision/kto;", "editColors", "", "packageResourceRoot", "tempDir", "", "wfVersionCode", "", "wristRaiseSwitchPic", "Lcom/oplus/aiunit/vision/akb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/kto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/oplus/aiunit/vision/akb;", "extractPath", "", "bytes", "Lcom/oplus/aiunit/vision/rrg;", "c", "(Ljava/lang/String;Ljava/lang/String;[B)Lcom/oplus/aiunit/vision/rrg;", TtmlNode.RUBY_BASE, "relative", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class gkb {

    @NotNull
    public static final gkb a = new gkb();

    @NotNull
    public final McuBinTempArtifacts a(@NotNull WatchFaceManifest manifest, @NotNull EncodingContext context, @NotNull WatchFaceEditColors editColors, @NotNull String packageResourceRoot, @NotNull String tempDir, @Nullable Integer wfVersionCode, boolean wristRaiseSwitchPic) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        boolean z = context.getEncodingMode() == EncodingMode.AOD;
        String str = z ? "bin/aod" : "bin";
        ArrayList arrayList = new ArrayList();
        arrayList.add(c(tempDir, str + "/setting.bin", rjb.e(manifest, context, wfVersionCode, wristRaiseSwitchPic)));
        if (!z) {
            byte[] bArrA = rjb.a(context, packageResourceRoot);
            if (bArrA != null) {
                arrayList.add(a.c(tempDir, str + "/preview.bin", bArrA));
            }
            byte[] bArrB = rjb.b(context, packageResourceRoot);
            if (bArrB != null) {
                arrayList.add(a.c(tempDir, str + "/view_img.bin", bArrB));
            }
            arrayList.add(c(tempDir, str + "/edit.bin", rjb.d(context, editColors)));
        }
        arrayList.add(c(tempDir, str + "/colors_bak.bin", rjb.c(editColors, z, context.getDeviceProfile())));
        return new McuBinTempArtifacts(tempDir, arrayList);
    }

    public final String b(String base, String relative) {
        String strTrimEnd = StringsKt.trimEnd(base, '/', AbstractJsonLexerKt.STRING_ESC);
        String strTrimStart = StringsKt.trimStart(relative, '/', AbstractJsonLexerKt.STRING_ESC);
        if (strTrimEnd.length() == 0) {
            return strTrimStart;
        }
        return strTrimEnd + "/" + strTrimStart;
    }

    public final RelativeBinFile c(String tempDir, String extractPath, byte[] bytes) {
        String strB = b(tempDir, extractPath);
        PlatformFileIO_androidKt.e(strB);
        PlatformFileIO_androidKt.j(strB, bytes);
        return new RelativeBinFile(extractPath, strB);
    }
}
