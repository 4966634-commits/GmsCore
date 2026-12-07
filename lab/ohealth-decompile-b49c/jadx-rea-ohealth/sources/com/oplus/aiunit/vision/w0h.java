package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0010\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0004\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0011\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0015\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u001a\u001a\u00020\u0002*\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001c\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\f\u001a\u001b\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u0004\u0018\u00010!*\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010%\u001a\u00020\u0000*\u00020$¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010'\u001a\u00020$*\u00020$¢\u0006\u0004\b'\u0010(\u001a\u0011\u0010)\u001a\u00020\u0000*\u00020$¢\u0006\u0004\b)\u0010&\u001a\u0015\u0010*\u001a\n \u0003*\u0004\u0018\u00010\u00170\u0017¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010!¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"", "", "", "kotlin.jvm.PlatformType", TtmlNode.TAG_P, "(I)[Ljava/lang/String;", "j", "(I)Ljava/lang/String;", "format", CmcdData.OBJECT_TYPE_MANIFEST, "(ILjava/lang/String;)Ljava/lang/String;", "k", "(II)Ljava/lang/String;", "format1", "format2", "n", "(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "(III)Ljava/lang/String;", "format3", "format4", "o", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "num", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILandroid/content/Context;I)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "f", "(ILandroid/content/Context;)I", "e", "(I)I", "Landroid/graphics/drawable/Drawable;", "g", "(I)Landroid/graphics/drawable/Drawable;", "", "b", "(F)I", "c", "(F)F", "q", "d", "()Landroid/content/Context;", "text", ResourcesUtil.ResourceType.DRAWABLE, "Landroid/text/SpannableStringBuilder;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Landroid/text/SpannableStringBuilder;", "lib_base_overseasRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResourceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceUtils.kt\ncom/heytap/health/base/string/ResourceUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
/* loaded from: classes8.dex */
public final class w0h {
    @NotNull
    public static final SpannableStringBuilder a(@NotNull String text, @Nullable Drawable drawable) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (drawable == null) {
            return new SpannableStringBuilder(text);
        }
        String str = text + " #";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ImageSpan(drawable), str.length() - 1, str.length(), 33);
        return spannableStringBuilder;
    }

    public static final int b(float f) {
        Context contextD = d();
        if (contextD != null) {
            return oth.a(contextD, f);
        }
        return 1;
    }

    public static final float c(float f) {
        Context contextD = d();
        if (contextD != null) {
            return TypedValue.applyDimension(1, f, contextD.getResources().getDisplayMetrics());
        }
        return 1.0f;
    }

    public static final Context d() {
        Activity activityL = bt.j().l();
        return activityL != null ? activityL : jf8.a();
    }

    public static final int e(int i) {
        Context contextD = d();
        return contextD != null ? contextD.getColor(i) : ViewCompat.MEASURED_STATE_MASK;
    }

    public static final int f(int i, @Nullable Context context) {
        Context contextD;
        return (context == null || (contextD = d()) == null) ? ViewCompat.MEASURED_STATE_MASK : contextD.getColor(i);
    }

    @Nullable
    public static final Drawable g(int i) {
        Context contextD = d();
        if (contextD != null) {
            return contextD.getDrawable(i);
        }
        return null;
    }

    @NotNull
    public static final String h(int i, int i2) {
        Resources resources;
        String quantityString;
        Context contextD = d();
        return (contextD == null || (resources = contextD.getResources()) == null || (quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2))) == null) ? "" : quantityString;
    }

    @NotNull
    public static final String i(int i, @Nullable Context context, int i2) {
        Resources resources;
        String quantityString;
        return (context == null || (resources = context.getResources()) == null || (quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2))) == null) ? "" : quantityString;
    }

    @NotNull
    public static final String j(int i) {
        String string;
        Context contextD = d();
        return (contextD == null || (string = contextD.getString(i)) == null) ? "" : string;
    }

    @NotNull
    public static final String k(int i, int i2) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(j(i), Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String l(int i, int i2, int i3) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(j(i), Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String m(int i, @NotNull String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(j(i), Arrays.copyOf(new Object[]{format}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String n(int i, @NotNull String format1, @NotNull String format2) {
        Intrinsics.checkNotNullParameter(format1, "format1");
        Intrinsics.checkNotNullParameter(format2, "format2");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(j(i), Arrays.copyOf(new Object[]{format1, format2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String o(int i, @NotNull String format1, @NotNull String format2, @NotNull String format3, @NotNull String format4) {
        Intrinsics.checkNotNullParameter(format1, "format1");
        Intrinsics.checkNotNullParameter(format2, "format2");
        Intrinsics.checkNotNullParameter(format3, "format3");
        Intrinsics.checkNotNullParameter(format4, "format4");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(j(i), Arrays.copyOf(new Object[]{format1, format2, format3, format4}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String[] p(int i) throws Resources.NotFoundException {
        String[] stringArray = jf8.a().getResources().getStringArray(i);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    public static final int q(float f) {
        return (int) ((f / d().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
