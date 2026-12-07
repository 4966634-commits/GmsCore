package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$string;
import com.oplus.aiunit.vision.jf8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0015BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;", "", "", DBHealthReviewPlan.TITLE, "id", "", "colorArray", "", "isGradient", "isTitle", "isCurrent", "<init>", "(Ljava/lang/String;Ljava/lang/String;[IZZZ)V", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "b", "g", "c", "[I", "f", "()[I", "d", "Z", "j", "()Z", "e", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, "(Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StyleColorData {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;
    public static final Matcher i = Pattern.compile("^#([0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8})$").matcher("");
    public static final Matcher j = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){2}$").matcher("");
    public static final Matcher k = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){3}$").matcher("");
    public static final Matcher l = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){2}R$").matcher("");
    public static final Matcher m = Pattern.compile("^(#[0-9a-fA-F]{6}|[0-9a-fA-F]{3}|[0-9a-fA-F]{8}){3}R$").matcher("");

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final int[] colorArray;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isGradient;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isTitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isCurrent;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001c\u0010\u001b\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\u001c\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001c\u0010\u001d\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a$a;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;", "styleSetting", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;", "b", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;)Ljava/util/List;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;)Ljava/util/List;", "", "colorStr", "", "d", "(Ljava/lang/String;)Z", "", "e", "(Ljava/lang/String;)[I", "c", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "mColorMatcher", "Ljava/util/regex/Matcher;", "mTwoColorMatcher", "mThreeColorMatcher", "mTwoGradientMatcher", "mThreeGradientMatcher", "", "CHAR_HASHTAG", "C", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStyleColorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleColorView.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,358:1\n1869#2,2:359\n1869#2,2:361\n*S KotlinDebug\n*F\n+ 1 StyleColorView.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorData$Companion\n*L\n188#1:359,2\n243#1:361,2\n*E\n"})
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<StyleColorData> a(@NotNull ComplicationsUserStyleSetting styleSetting) {
            Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ComplicationsStyleOption currentOption = styleSetting.getCurrentOption();
            StyleColorData styleColorData = null;
            boolean z = true;
            for (ComplicationsStyleOption complicationsStyleOption : styleSetting.getOptions()) {
                Companion companion = StyleColorData.INSTANCE;
                if (companion.d(complicationsStyleOption.getScreenReaderName())) {
                    z = false;
                    styleColorData = new StyleColorData(null, complicationsStyleOption.getZzb().toString(), new int[]{0}, true, false, Intrinsics.areEqual(currentOption.getZzb().toString(), complicationsStyleOption.getZzb().toString()), 17, null);
                } else if (z) {
                    arrayList2.add(new StyleColorData(null, complicationsStyleOption.getZzb().toString(), companion.e(complicationsStyleOption.getScreenReaderName()), companion.c(complicationsStyleOption.getScreenReaderName()), false, Intrinsics.areEqual(currentOption.getZzb().toString(), complicationsStyleOption.getZzb().toString()), 17, null));
                } else {
                    arrayList3.add(new StyleColorData(null, complicationsStyleOption.getZzb().toString(), companion.e(complicationsStyleOption.getScreenReaderName()), companion.c(complicationsStyleOption.getScreenReaderName()), false, Intrinsics.areEqual(currentOption.getZzb().toString(), complicationsStyleOption.getZzb().toString()), 17, null));
                }
            }
            if (styleColorData != null) {
                String string = jf8.a().getString(R$string.watch_face_widgets_default_color);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new StyleColorData(string, null, null, false, true, false, 46, null));
                arrayList.add(styleColorData);
            }
            if (!arrayList2.isEmpty()) {
                String string2 = jf8.a().getString(R$string.watch_face_widgets_color);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(new StyleColorData(string2, null, null, false, true, false, 46, null));
                arrayList.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                String string3 = jf8.a().getString(R$string.watch_face_widgets_background_color);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                arrayList.add(new StyleColorData(string3, null, null, false, true, false, 46, null));
                arrayList.addAll(arrayList3);
            }
            return arrayList;
        }

        @NotNull
        public final List<StyleColorData> b(@NotNull ListUserStyleSetting styleSetting) {
            Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ListStyleOption currentOption = styleSetting.getCurrentOption();
            StyleColorData styleColorData = null;
            boolean z = true;
            for (ListStyleOption listStyleOption : styleSetting.getOptions()) {
                Companion companion = StyleColorData.INSTANCE;
                if (companion.d(listStyleOption.getScreenReaderName())) {
                    z = false;
                    styleColorData = new StyleColorData(null, listStyleOption.getZzb().toString(), new int[]{0}, true, false, Intrinsics.areEqual(currentOption.getZzb().toString(), listStyleOption.getZzb().toString()), 17, null);
                } else if (z) {
                    arrayList2.add(new StyleColorData(null, listStyleOption.getZzb().toString(), companion.e(listStyleOption.getScreenReaderName()), companion.c(listStyleOption.getScreenReaderName()), false, Intrinsics.areEqual(currentOption.getZzb().toString(), listStyleOption.getZzb().toString()), 17, null));
                } else {
                    arrayList3.add(new StyleColorData(null, listStyleOption.getZzb().toString(), companion.e(listStyleOption.getScreenReaderName()), companion.c(listStyleOption.getScreenReaderName()), false, Intrinsics.areEqual(currentOption.getZzb().toString(), listStyleOption.getZzb().toString()), 17, null));
                }
            }
            if (styleColorData != null) {
                String string = jf8.a().getString(R$string.watch_face_widgets_default_color);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new StyleColorData(string, null, null, false, true, false, 46, null));
                arrayList.add(styleColorData);
            }
            if (!arrayList2.isEmpty()) {
                String string2 = jf8.a().getString(R$string.watch_face_widgets_color);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(new StyleColorData(string2, null, null, false, true, false, 46, null));
                arrayList.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                String string3 = jf8.a().getString(R$string.watch_face_widgets_background_color);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                arrayList.add(new StyleColorData(string3, null, null, false, true, false, 46, null));
                arrayList.addAll(arrayList3);
            }
            return arrayList;
        }

        public final boolean c(String colorStr) {
            return StyleColorData.i.reset(colorStr).matches() || StyleColorData.l.reset(colorStr).matches() || StyleColorData.m.reset(colorStr).matches();
        }

        public final boolean d(String colorStr) {
            return StyleColorData.i.reset(colorStr).matches() && Color.parseColor(colorStr) == 0;
        }

        public final int[] e(String colorStr) {
            if (StyleColorData.i.reset(colorStr).matches()) {
                return new int[]{Color.parseColor(colorStr)};
            }
            if (StyleColorData.l.reset(colorStr).matches() || StyleColorData.m.reset(colorStr).matches()) {
                colorStr = colorStr.substring(0, colorStr.length() - 1);
                Intrinsics.checkNotNullExpressionValue(colorStr, "substring(...)");
            }
            String str = colorStr;
            if (StyleColorData.j.reset(str).matches()) {
                int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '#', 0, false, 6, (Object) null);
                String strSubstring = str.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int color = Color.parseColor(strSubstring);
                String strSubstring2 = str.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return new int[]{color, Color.parseColor(strSubstring2)};
            }
            if (!StyleColorData.k.reset(str).matches()) {
                return new int[0];
            }
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '#', 1, false, 4, (Object) null);
            int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) str, '#', 0, false, 6, (Object) null);
            String strSubstring3 = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            int color2 = Color.parseColor(strSubstring3);
            String strSubstring4 = str.substring(iIndexOf$default, iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            int color3 = Color.parseColor(strSubstring4);
            String strSubstring5 = str.substring(iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
            return new int[]{color2, color3, Color.parseColor(strSubstring5)};
        }

        public Companion() {
        }
    }

    public StyleColorData() {
        this(null, null, null, false, false, false, 63, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(StyleColorData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorData");
        StyleColorData styleColorData = (StyleColorData) other;
        return Intrinsics.areEqual(this.title, styleColorData.title) && Intrinsics.areEqual(this.id, styleColorData.id) && Arrays.equals(this.colorArray, styleColorData.colorArray) && this.isGradient == styleColorData.isGradient && this.isTitle == styleColorData.isTitle && this.isCurrent == styleColorData.isCurrent;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final int[] getColorArray() {
        return this.colorArray;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.id.hashCode()) * 31) + Arrays.hashCode(this.colorArray)) * 31) + Boolean.hashCode(this.isGradient)) * 31) + Boolean.hashCode(this.isTitle)) * 31) + Boolean.hashCode(this.isCurrent);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsGradient() {
        return this.isGradient;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsTitle() {
        return this.isTitle;
    }

    public final void l(boolean z) {
        this.isCurrent = z;
    }

    @NotNull
    public String toString() {
        return "StyleColorData(title=" + this.title + ", id=" + this.id + ", colorArray=" + Arrays.toString(this.colorArray) + ", isGradient=" + this.isGradient + ", isTitle=" + this.isTitle + ", isCurrent=" + this.isCurrent + ")";
    }

    public StyleColorData(@NotNull String title, @NotNull String id, @NotNull int[] colorArray, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(colorArray, "colorArray");
        this.title = title;
        this.id = id;
        this.colorArray = colorArray;
        this.isGradient = z;
        this.isTitle = z2;
        this.isCurrent = z3;
    }

    public /* synthetic */ StyleColorData(String str, String str2, int[] iArr, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? new int[0] : iArr, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3);
    }
}
