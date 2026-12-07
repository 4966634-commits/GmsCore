package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010 \u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "wfVersionCode", "", "wristRaiseSwitchPic", "", "e", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ix6;Ljava/lang/Integer;Z)[B", "Lcom/oplus/aiunit/vision/kto;", "editColors", "d", "(Lcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/kto;)[B", "", "packageResourceRoot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ix6;Ljava/lang/String;)[B", "b", "isAod", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "profile", "c", "(Lcom/oplus/aiunit/vision/kto;ZLcom/heytap/facekit/converter/context/DeviceProfile;)[B", "hexStr", "f", "(Ljava/lang/String;)Ljava/lang/Integer;", "g", "(Ljava/lang/String;Lcom/heytap/facekit/converter/context/DeviceProfile;)Ljava/lang/Integer;", "explicitCode", "manifestVersionStr", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Integer;Ljava/lang/String;)[B", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuBinBytesGenerators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinBytesGenerators.kt\ncom/heytap/facekit/packageBin/McuBinBytesGeneratorsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1864#2,3:276\n1#3:279\n*S KotlinDebug\n*F\n+ 1 McuBinBytesGenerators.kt\ncom/heytap/facekit/packageBin/McuBinBytesGeneratorsKt\n*L\n171#1:276,3\n*E\n"})
/* loaded from: classes8.dex */
public final class rjb {
    @Nullable
    public static final byte[] a(@NotNull EncodingContext context, @NotNull String packageResourceRoot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        if (StringsKt.isBlank(packageResourceRoot)) {
            return null;
        }
        DeviceProfile deviceProfile = context.getDeviceProfile();
        return owe.a.e(r0h.a.f(packageResourceRoot), deviceProfile.getPreviewSpec(), deviceProfile.getWatchName());
    }

    @Nullable
    public static final byte[] b(@NotNull EncodingContext context, @NotNull String packageResourceRoot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        if (StringsKt.isBlank(packageResourceRoot)) {
            return null;
        }
        DeviceProfile deviceProfile = context.getDeviceProfile();
        return owe.a.d(r0h.a.f(packageResourceRoot), deviceProfile.getScreenWidth(), deviceProfile.getScreenHeight(), 0, deviceProfile.getWatchName());
    }

    @NotNull
    public static final byte[] c(@NotNull WatchFaceEditColors editColors, boolean z, @NotNull DeviceProfile profile) {
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (z) {
            return new sjb(null, 4, new int[25], 1, null).a();
        }
        int[] iArr = new int[25];
        for (int i = 0; i < 25; i++) {
            iArr[i] = -1;
        }
        WatchFaceEditColorItem watchFaceEditColorItem = (WatchFaceEditColorItem) CollectionsKt.firstOrNull((List) editColors.a());
        if (watchFaceEditColorItem != null) {
            Integer numG = g(watchFaceEditColorItem.getMBgColor(), profile);
            iArr[0] = numG != null ? numG.intValue() : 0;
            Integer numG2 = g(watchFaceEditColorItem.getMTintColor(), profile);
            iArr[1] = numG2 != null ? numG2.intValue() : 0;
            Integer numG3 = g(watchFaceEditColorItem.getMDataColor(), profile);
            iArr[2] = numG3 != null ? numG3.intValue() : 0;
            int i2 = 0;
            for (Object obj : watchFaceEditColorItem.d()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                int i4 = i2 + 3;
                if (i4 < 25 && !StringsKt.isBlank(str)) {
                    Integer numG4 = g(str, profile);
                    iArr[i4] = numG4 != null ? numG4.intValue() : 0;
                }
                i2 = i3;
            }
        }
        Integer numValueOf = Integer.valueOf(editColors.getMEditColorsNum());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return new sjb(null, numValueOf != null ? numValueOf.intValue() : 5, iArr, 1, null).a();
    }

    @NotNull
    public static final byte[] d(@NotNull EncodingContext context, @NotNull WatchFaceEditColors editColors) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        return tjb.INSTANCE.a(1, yjb.INSTANCE.a(editColors, context.getDeviceProfile()).b(), new byte[0], context.getStyleIndex()).a();
    }

    @NotNull
    public static final byte[] e(@NotNull WatchFaceManifest manifest, @NotNull EncodingContext context, @Nullable Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(context, "context");
        return new McuBinSettings(0, 0, manifest.getUuid(), h(num, manifest.getWfVersion()), context.getStyleNum(), 2, 0, false, 0, "", "reserved", 1, 255, z, 3, null).a();
    }

    @Nullable
    public static final Integer f(@NotNull String hexStr) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(hexStr, "hexStr");
        if (StringsKt.isBlank(hexStr) || (longOrNull = StringsKt.toLongOrNull(StringsKt.removePrefix(hexStr, (CharSequence) "#"), 16)) == null) {
            return null;
        }
        return Integer.valueOf((int) longOrNull.longValue());
    }

    @Nullable
    public static final Integer g(@NotNull String hexStr, @NotNull DeviceProfile profile) {
        Intrinsics.checkNotNullParameter(hexStr, "hexStr");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Integer numF = f(hexStr);
        if (numF != null) {
            return Integer.valueOf(nr5.a(numF.intValue(), profile));
        }
        return null;
    }

    @NotNull
    public static final byte[] h(@Nullable Integer num, @NotNull String manifestVersionStr) {
        Intrinsics.checkNotNullParameter(manifestVersionStr, "manifestVersionStr");
        int iIntValue = (num == null && (num = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) manifestVersionStr).toString())) == null) ? 10000 : num.intValue();
        return new byte[]{(byte) (iIntValue & 255), (byte) ((iIntValue >> 8) & 255), (byte) ((iIntValue >> 16) & 255), (byte) ((iIntValue >> 24) & 255)};
    }
}
