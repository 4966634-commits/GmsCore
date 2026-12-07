package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\tB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\t\u0010\bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/c48;", "Lcom/oplus/aiunit/vision/v53;", "", "id", "rawValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "", "c", "I", "getTypefaceStyle", "()I", "typefaceStyle", "assetSubdir", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontWeightChoice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontWeightChoice.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/FontWeightChoice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.c48, reason: from toString */
/* loaded from: classes2.dex */
public final class FontWeightChoice implements v53 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: c, reason: from kotlin metadata */
    public final int typefaceStyle;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/c48$a;", "", "<init>", "()V", "", "value", "", "c", "(Ljava/lang/String;)I", "", "b", "(Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.c48$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean b(String value) {
            return StringsKt.contains$default((CharSequence) value, '/', false, 2, (Object) null) || StringsKt.endsWith(value, ".png", true) || StringsKt.endsWith(value, ".jpg", true);
        }

        @JvmStatic
        public final int c(@Nullable String value) {
            String lowerCase;
            if (value != null) {
                lowerCase = value.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase == null) {
                return 0;
            }
            int iHashCode = lowerCase.hashCode();
            return iHashCode != 98 ? iHashCode != 3029637 ? (iHashCode == 2077653996 && lowerCase.equals("weight_bold")) ? 1 : 0 : lowerCase.equals(TtmlNode.BOLD) ? 1 : 0 : !lowerCase.equals("b") ? 0 : 1;
        }

        public Companion() {
        }
    }

    public FontWeightChoice(@NotNull String id, @NotNull String rawValue) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        this.id = id;
        this.rawValue = rawValue;
        this.typefaceStyle = INSTANCE.c(getRawValue());
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getRawValue() {
        return this.rawValue;
    }

    @Nullable
    public final String b() {
        String string = StringsKt.trim((CharSequence) getRawValue()).toString();
        if (!StringsKt.isBlank(string) && !INSTANCE.b(string)) {
            return string;
        }
        String string2 = StringsKt.trim((CharSequence) getId()).toString();
        if (StringsKt.isBlank(string2)) {
            return null;
        }
        return string2;
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public String toString() {
        return "FontWeightChoice(id=" + getId() + ", value=" + getRawValue() + ")";
    }
}
