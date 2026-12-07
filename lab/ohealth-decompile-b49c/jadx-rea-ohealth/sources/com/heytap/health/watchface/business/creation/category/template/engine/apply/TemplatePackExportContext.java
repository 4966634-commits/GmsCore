package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.e3n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\u0018\u0015B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "", "", "slotIndex", "", "contextVersion", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "snapshot", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g$b;", "sourceState", "<init>", "(IJLcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g$b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getSlotIndex", "b", "J", "()J", "c", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "d", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g$b;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g$b;", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplatePackExportContext {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int slotIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long contextVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplatePackExportSnapshot snapshot;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SourceState sourceState;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g$a;", "", "<init>", "()V", "", "slotIndex", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplatePackExportContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePackExportContext.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportContext$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1761#2,3:73\n1761#2,3:76\n1761#2,3:79\n*S KotlinDebug\n*F\n+ 1 TemplatePackExportContext.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportContext$Companion\n*L\n33#1:73,3\n40#1:76,3\n43#1:79,3\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TemplatePackExportContext a(int slotIndex, @NotNull TemplateImageItem item) {
            String fgPath;
            String bgPath;
            String userImagePath;
            String presetImagePath;
            String sourceUri;
            Intrinsics.checkNotNullParameter(item, "item");
            boolean zIsVideoSlot = item.isVideoSlot();
            boolean z = false;
            boolean z2 = (!zIsVideoSlot || (sourceUri = item.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) ? false : true;
            boolean z3 = e3n.j(item) != null;
            boolean z4 = (zIsVideoSlot || (((bgPath = item.getBgPath()) == null || StringsKt.isBlank(bgPath)) && (((userImagePath = item.getUserImagePath()) == null || StringsKt.isBlank(userImagePath)) && ((presetImagePath = item.getPresetImagePath()) == null || StringsKt.isBlank(presetImagePath))))) ? false : true;
            if (!zIsVideoSlot && (((fgPath = item.getFgPath()) != null && !StringsKt.isBlank(fgPath)) || item.getDofBitmap() != null)) {
                z = true;
            }
            return new TemplatePackExportContext(slotIndex, item.getEditVersion(), TemplatePackExportSnapshot.INSTANCE.b(item), new SourceState(z2, z3, z4, z));
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g$b;", "", "", "hasVideoSource", "hasPortraitVideoSource", "hasStaticBackgroundSource", "hasStaticForegroundSource", "<init>", "(ZZZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "getHasVideoSource", "b", "getHasPortraitVideoSource", "c", "getHasStaticBackgroundSource", "d", "getHasStaticForegroundSource", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.g$b, reason: from toString */
    public static final /* data */ class SourceState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean hasVideoSource;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean hasPortraitVideoSource;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean hasStaticBackgroundSource;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean hasStaticForegroundSource;

        public SourceState(boolean z, boolean z2, boolean z3, boolean z4) {
            this.hasVideoSource = z;
            this.hasPortraitVideoSource = z2;
            this.hasStaticBackgroundSource = z3;
            this.hasStaticForegroundSource = z4;
        }

        public final boolean a() {
            return this.hasVideoSource || this.hasStaticBackgroundSource || this.hasStaticForegroundSource;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SourceState)) {
                return false;
            }
            SourceState sourceState = (SourceState) other;
            return this.hasVideoSource == sourceState.hasVideoSource && this.hasPortraitVideoSource == sourceState.hasPortraitVideoSource && this.hasStaticBackgroundSource == sourceState.hasStaticBackgroundSource && this.hasStaticForegroundSource == sourceState.hasStaticForegroundSource;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.hasVideoSource) * 31) + Boolean.hashCode(this.hasPortraitVideoSource)) * 31) + Boolean.hashCode(this.hasStaticBackgroundSource)) * 31) + Boolean.hashCode(this.hasStaticForegroundSource);
        }

        @NotNull
        public String toString() {
            return "SourceState(hasVideoSource=" + this.hasVideoSource + ", hasPortraitVideoSource=" + this.hasPortraitVideoSource + ", hasStaticBackgroundSource=" + this.hasStaticBackgroundSource + ", hasStaticForegroundSource=" + this.hasStaticForegroundSource + ")";
        }
    }

    public TemplatePackExportContext(int i, long j, @NotNull TemplatePackExportSnapshot snapshot, @NotNull SourceState sourceState) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(sourceState, "sourceState");
        this.slotIndex = i;
        this.contextVersion = j;
        this.snapshot = snapshot;
        this.sourceState = sourceState;
    }

    /* renamed from: a, reason: from getter */
    public final long getContextVersion() {
        return this.contextVersion;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplatePackExportSnapshot getSnapshot() {
        return this.snapshot;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SourceState getSourceState() {
        return this.sourceState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplatePackExportContext)) {
            return false;
        }
        TemplatePackExportContext templatePackExportContext = (TemplatePackExportContext) other;
        return this.slotIndex == templatePackExportContext.slotIndex && this.contextVersion == templatePackExportContext.contextVersion && Intrinsics.areEqual(this.snapshot, templatePackExportContext.snapshot) && Intrinsics.areEqual(this.sourceState, templatePackExportContext.sourceState);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.slotIndex) * 31) + Long.hashCode(this.contextVersion)) * 31) + this.snapshot.hashCode()) * 31) + this.sourceState.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplatePackExportContext(slotIndex=" + this.slotIndex + ", contextVersion=" + this.contextVersion + ", snapshot=" + this.snapshot + ", sourceState=" + this.sourceState + ")";
    }
}
