package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.pool.WidgetLocaleColumn;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u0011\u0010!\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ppl;", "", "", "id", FontOption.TYPE_FONT, "cn", "en", "hk", "tw", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/facekit/converter/context/pool/WidgetLocaleColumn;", "column", "g", "(Lcom/heytap/facekit/converter/context/pool/WidgetLocaleColumn;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "c", "d", "e", "f", "()Z", "isRootNameSlot", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ppl, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class StringPoolExportEntry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String font;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cn;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String en;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String hk;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tw;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ppl$a */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WidgetLocaleColumn.values().length];
            try {
                iArr[WidgetLocaleColumn.ZH_CN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WidgetLocaleColumn.EN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WidgetLocaleColumn.ZH_HK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WidgetLocaleColumn.ZH_TW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public StringPoolExportEntry(@NotNull String id, @NotNull String font, @NotNull String cn, @NotNull String en, @NotNull String hk, @NotNull String tw) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(cn, "cn");
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(hk, "hk");
        Intrinsics.checkNotNullParameter(tw, "tw");
        this.id = id;
        this.font = font;
        this.cn = cn;
        this.en = en;
        this.hk = hk;
        this.tw = tw;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCn() {
        return this.cn;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEn() {
        return this.en;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHk() {
        return this.hk;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTw() {
        return this.tw;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StringPoolExportEntry)) {
            return false;
        }
        StringPoolExportEntry stringPoolExportEntry = (StringPoolExportEntry) other;
        return Intrinsics.areEqual(this.id, stringPoolExportEntry.id) && Intrinsics.areEqual(this.font, stringPoolExportEntry.font) && Intrinsics.areEqual(this.cn, stringPoolExportEntry.cn) && Intrinsics.areEqual(this.en, stringPoolExportEntry.en) && Intrinsics.areEqual(this.hk, stringPoolExportEntry.hk) && Intrinsics.areEqual(this.tw, stringPoolExportEntry.tw);
    }

    public final boolean f() {
        return Intrinsics.areEqual(this.font, "__root_name__");
    }

    @NotNull
    public final String g(@NotNull WidgetLocaleColumn column) {
        Intrinsics.checkNotNullParameter(column, "column");
        int i = a.$EnumSwitchMapping$0[column.ordinal()];
        if (i == 1) {
            return this.cn;
        }
        if (i == 2) {
            return this.en;
        }
        if (i == 3) {
            return this.hk;
        }
        if (i == 4) {
            return this.tw;
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.font.hashCode()) * 31) + this.cn.hashCode()) * 31) + this.en.hashCode()) * 31) + this.hk.hashCode()) * 31) + this.tw.hashCode();
    }

    @NotNull
    public String toString() {
        return "StringPoolExportEntry(id=" + this.id + ", font=" + this.font + ", cn=" + this.cn + ", en=" + this.en + ", hk=" + this.hk + ", tw=" + this.tw + ")";
    }
}
