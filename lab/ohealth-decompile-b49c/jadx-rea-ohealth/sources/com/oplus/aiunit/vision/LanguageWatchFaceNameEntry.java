package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\fR\u0011\u0010\u001b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/cra;", "", "", "index", "", "item", "name", "output", "text", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "c", "d", "getOutput", "e", "packKey", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cra, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class LanguageWatchFaceNameEntry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String item;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String output;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    public LanguageWatchFaceNameEntry(int i, @NotNull String item, @NotNull String name, @NotNull String output, @NotNull String text) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(text, "text");
        this.index = i;
        this.item = item;
        this.name = name;
        this.output = output;
        this.text = text;
    }

    /* renamed from: a, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String d() {
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(this.output, '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null);
        if (StringsKt.endsWith(strSubstringAfterLast$default, ".bin", true)) {
            strSubstringAfterLast$default = StringsKt.dropLast(strSubstringAfterLast$default, 4);
        }
        if (!StringsKt.startsWith(strSubstringAfterLast$default, "font_", true)) {
            return strSubstringAfterLast$default;
        }
        String strSubstring = strSubstringAfterLast$default.substring(5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageWatchFaceNameEntry)) {
            return false;
        }
        LanguageWatchFaceNameEntry languageWatchFaceNameEntry = (LanguageWatchFaceNameEntry) other;
        return this.index == languageWatchFaceNameEntry.index && Intrinsics.areEqual(this.item, languageWatchFaceNameEntry.item) && Intrinsics.areEqual(this.name, languageWatchFaceNameEntry.name) && Intrinsics.areEqual(this.output, languageWatchFaceNameEntry.output) && Intrinsics.areEqual(this.text, languageWatchFaceNameEntry.text);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.index) * 31) + this.item.hashCode()) * 31) + this.name.hashCode()) * 31) + this.output.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "LanguageWatchFaceNameEntry(index=" + this.index + ", item=" + this.item + ", name=" + this.name + ", output=" + this.output + ", text=" + this.text + ")";
    }
}
