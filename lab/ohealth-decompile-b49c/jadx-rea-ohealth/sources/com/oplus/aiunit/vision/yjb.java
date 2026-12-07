package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001\u0014BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u0015R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/yjb;", "", "", "defaultStyleIndices", "", "defaultColorNum", "", "defaultColors", "styleNums", "colorGroupNum", "colorGroupData", "<init>", "([BI[I[BI[I)V", "b", "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "c", "(Lcom/oplus/aiunit/vision/alb;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "[B", "getDefaultStyleIndices", "I", "getDefaultColorNum", "[I", "getDefaultColors", "()[I", "d", "getStyleNums", "e", "getColorGroupNum", "f", "getColorGroupData", "g", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuBinStyleColorOutput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinStyleColorOutput.kt\ncom/heytap/facekit/packageBin/bin/McuBinStyleColorOutput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
/* loaded from: classes8.dex */
public final class yjb {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final byte[] defaultStyleIndices;

    /* renamed from: b, reason: from kotlin metadata */
    public final int defaultColorNum;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final int[] defaultColors;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final byte[] styleNums;

    /* renamed from: e, reason: from kotlin metadata */
    public final int colorGroupNum;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final int[] colorGroupData;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/yjb$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/kto;", "editColors", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "profile", "Lcom/oplus/aiunit/vision/yjb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/kto;Lcom/heytap/facekit/converter/context/DeviceProfile;)Lcom/oplus/aiunit/vision/yjb;", "", "COLOR_SLOT_DEFAULT", "I", "HDR_SIZE", "MAX_COLORS_CNT", "STYLE_SLOT_COUNT", "THEME_COLOR_CNT", "THEME_MAX_COLOR_CNT", "WF_EDIT_STYLECOLOR", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMcuBinStyleColorOutput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinStyleColorOutput.kt\ncom/heytap/facekit/packageBin/bin/McuBinStyleColorOutput$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n1#2:217\n1864#3,3:218\n*S KotlinDebug\n*F\n+ 1 McuBinStyleColorOutput.kt\ncom/heytap/facekit/packageBin/bin/McuBinStyleColorOutput$Companion\n*L\n197#1:218,3\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.yjb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final yjb a(@NotNull WatchFaceEditColors editColors, @NotNull DeviceProfile profile) {
            Intrinsics.checkNotNullParameter(editColors, "editColors");
            Intrinsics.checkNotNullParameter(profile, "profile");
            List<WatchFaceEditColorItem> listA = editColors.a();
            int size = listA.size();
            Integer numValueOf = Integer.valueOf(editColors.getMEditColorsNum());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 5;
            ArrayList arrayList = new ArrayList();
            for (WatchFaceEditColorItem watchFaceEditColorItem : listA) {
                ArrayList arrayList2 = new ArrayList();
                Integer numG = rjb.g(watchFaceEditColorItem.getMBgColor(), profile);
                if (numG != null) {
                    arrayList2.add(Integer.valueOf(numG.intValue()));
                }
                Integer numG2 = rjb.g(watchFaceEditColorItem.getMTintColor(), profile);
                if (numG2 != null) {
                    arrayList2.add(Integer.valueOf(numG2.intValue()));
                }
                Integer numG3 = rjb.g(watchFaceEditColorItem.getMDataColor(), profile);
                if (numG3 != null) {
                    arrayList2.add(Integer.valueOf(numG3.intValue()));
                }
                while (arrayList2.size() < 5) {
                    arrayList2.add(0);
                }
                arrayList.addAll(arrayList2);
                List listPlus = CollectionsKt.plus((Collection) watchFaceEditColorItem.d(), (Iterable) watchFaceEditColorItem.b());
                for (int i = 0; i < iIntValue; i++) {
                    String str = (String) CollectionsKt.getOrNull(listPlus, i);
                    if (str == null) {
                        str = "";
                    }
                    Integer numG4 = rjb.g(str, profile);
                    arrayList.add(Integer.valueOf(numG4 != null ? numG4.intValue() : 0));
                }
            }
            byte[] bArr = new byte[12];
            byte[] bArr2 = new byte[12];
            if (size > 0) {
                bArr2[11] = (byte) size;
            }
            int[] iArr = new int[25];
            for (int i2 = 0; i2 < 25; i2++) {
                iArr[i2] = -1;
            }
            if (!listA.isEmpty()) {
                WatchFaceEditColorItem watchFaceEditColorItem2 = listA.get(0);
                Integer numG5 = rjb.g(watchFaceEditColorItem2.getMBgColor(), profile);
                iArr[0] = numG5 != null ? numG5.intValue() : 0;
                Integer numG6 = rjb.g(watchFaceEditColorItem2.getMTintColor(), profile);
                iArr[1] = numG6 != null ? numG6.intValue() : 0;
                Integer numG7 = rjb.g(watchFaceEditColorItem2.getMDataColor(), profile);
                iArr[2] = numG7 != null ? numG7.intValue() : 0;
                int i3 = 0;
                for (Object obj : watchFaceEditColorItem2.d()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) obj;
                    int i5 = i3 + 3;
                    if (i5 < 25 && !StringsKt.isBlank(str2)) {
                        Integer numG8 = rjb.g(str2, profile);
                        iArr[i5] = numG8 != null ? numG8.intValue() : 0;
                    }
                    i3 = i4;
                }
            }
            return new yjb(bArr, iIntValue, iArr, bArr2, size, CollectionsKt.toIntArray(arrayList));
        }

        public Companion() {
        }
    }

    public yjb(@NotNull byte[] defaultStyleIndices, int i, @NotNull int[] defaultColors, @NotNull byte[] styleNums, int i2, @NotNull int[] colorGroupData) {
        Intrinsics.checkNotNullParameter(defaultStyleIndices, "defaultStyleIndices");
        Intrinsics.checkNotNullParameter(defaultColors, "defaultColors");
        Intrinsics.checkNotNullParameter(styleNums, "styleNums");
        Intrinsics.checkNotNullParameter(colorGroupData, "colorGroupData");
        this.defaultStyleIndices = defaultStyleIndices;
        this.defaultColorNum = i;
        this.defaultColors = defaultColors;
        this.styleNums = styleNums;
        this.colorGroupNum = i2;
        this.colorGroupData = colorGroupData;
    }

    public final int a() {
        return (this.colorGroupData.length * 4) + FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE;
    }

    @NotNull
    public final byte[] b() {
        alb albVar = new alb(null, 1, null);
        c(albVar);
        return albVar.b();
    }

    public final void c(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        int iA = a();
        writer.f(1);
        writer.f(0);
        writer.f(0);
        writer.h(iA);
        writer.h(0);
        writer.h(0);
        writer.c(0);
        writer.c(0);
        writer.f(0);
        int i = 0;
        while (i < 12) {
            byte[] bArr = this.defaultStyleIndices;
            writer.c((i < 0 || i > ArraysKt.getLastIndex(bArr)) ? (byte) 0 : bArr[i]);
            i++;
        }
        writer.f(this.defaultColorNum);
        int i2 = 0;
        while (i2 < 25) {
            int[] iArr = this.defaultColors;
            writer.f((i2 < 0 || i2 > ArraysKt.getLastIndex(iArr)) ? 0 : iArr[i2]);
            i2++;
        }
        int i3 = 0;
        while (i3 < 12) {
            byte[] bArr2 = this.styleNums;
            writer.c((i3 < 0 || i3 > ArraysKt.getLastIndex(bArr2)) ? (byte) 0 : bArr2[i3]);
            i3++;
        }
        writer.g(12);
        writer.c(this.colorGroupNum);
        writer.g(31);
        for (int i4 : this.colorGroupData) {
            writer.f(i4);
        }
    }
}
