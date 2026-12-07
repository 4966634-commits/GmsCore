package com.oplus.aiunit.vision;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u0012%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u0007\u0012'\b\u0002\u0010\u000f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007\u0012%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R4\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R4\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u00078\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R6\u0010\u000f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R4\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/w2n;", "", "", "sectionId", "", "Landroid/view/View;", "groupViews", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "palette", "", "hasContent", "", "bindContent", "isEnabled", "enabled", "applyEnabled", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getSectionId", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", "c", "Lkotlin/jvm/functions/Function1;", CmcdData.STREAMING_FORMAT_HLS, "()Lkotlin/jvm/functions/Function1;", "d", "f", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.w2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateUiSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sectionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<View> groupViews;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Object, Boolean> hasContent;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Object, Unit> bindContent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Function1<Object, Boolean> isEnabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Function1<Boolean, Unit> applyEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateUiSection(@NotNull String sectionId, @NotNull List<? extends View> groupViews, @NotNull Function1<Object, Boolean> hasContent, @NotNull Function1<Object, Unit> bindContent, @Nullable Function1<Object, Boolean> function1, @Nullable Function1<? super Boolean, Unit> function12) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(groupViews, "groupViews");
        Intrinsics.checkNotNullParameter(hasContent, "hasContent");
        Intrinsics.checkNotNullParameter(bindContent, "bindContent");
        this.sectionId = sectionId;
        this.groupViews = groupViews;
        this.hasContent = hasContent;
        this.bindContent = bindContent;
        this.isEnabled = function1;
        this.applyEnabled = function12;
    }

    public static final boolean c(Object obj) {
        return true;
    }

    public static final Unit d(Object obj) {
        return Unit.INSTANCE;
    }

    @Nullable
    public final Function1<Boolean, Unit> e() {
        return this.applyEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateUiSection)) {
            return false;
        }
        TemplateUiSection templateUiSection = (TemplateUiSection) other;
        return Intrinsics.areEqual(this.sectionId, templateUiSection.sectionId) && Intrinsics.areEqual(this.groupViews, templateUiSection.groupViews) && Intrinsics.areEqual(this.hasContent, templateUiSection.hasContent) && Intrinsics.areEqual(this.bindContent, templateUiSection.bindContent) && Intrinsics.areEqual(this.isEnabled, templateUiSection.isEnabled) && Intrinsics.areEqual(this.applyEnabled, templateUiSection.applyEnabled);
    }

    @NotNull
    public final Function1<Object, Unit> f() {
        return this.bindContent;
    }

    @NotNull
    public final List<View> g() {
        return this.groupViews;
    }

    @NotNull
    public final Function1<Object, Boolean> h() {
        return this.hasContent;
    }

    public int hashCode() {
        int iHashCode = ((((((this.sectionId.hashCode() * 31) + this.groupViews.hashCode()) * 31) + this.hasContent.hashCode()) * 31) + this.bindContent.hashCode()) * 31;
        Function1<Object, Boolean> function1 = this.isEnabled;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Boolean, Unit> function12 = this.applyEnabled;
        return iHashCode2 + (function12 != null ? function12.hashCode() : 0);
    }

    @Nullable
    public final Function1<Object, Boolean> i() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "TemplateUiSection(sectionId=" + this.sectionId + ", groupViews=" + this.groupViews + ", hasContent=" + this.hasContent + ", bindContent=" + this.bindContent + ", isEnabled=" + this.isEnabled + ", applyEnabled=" + this.applyEnabled + ")";
    }

    public /* synthetic */ TemplateUiSection(String str, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.u2n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateUiSection.c(obj));
            }
        } : function1, (i & 8) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.v2n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateUiSection.d(obj);
            }
        } : function12, (i & 16) != 0 ? null : function13, (i & 32) != 0 ? null : function14);
    }
}
