package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/j2n;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "mode", "", "entryStyleId", "", "Lcom/oplus/aiunit/vision/g2n;", "items", "lastMatchSessionId", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "primary", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/oplus/aiunit/vision/j2n;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "imageKey", "g", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/oplus/aiunit/vision/j2n;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "b", "Ljava/lang/String;", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "getLastMatchSessionId", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleContract.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeRenderState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n295#2,2:143\n*S KotlinDebug\n*F\n+ 1 TemplateSmartTimeStyleContract.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeRenderState\n*L\n108#1:143,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.j2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTimeRenderState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeRenderMode mode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String entryStyleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateTimeRenderItem> items;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String lastMatchSessionId;

    public TemplateTimeRenderState() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateTimeRenderState b(TemplateTimeRenderState templateTimeRenderState, TimeRenderMode timeRenderMode, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            timeRenderMode = templateTimeRenderState.mode;
        }
        if ((i & 2) != 0) {
            str = templateTimeRenderState.entryStyleId;
        }
        if ((i & 4) != 0) {
            list = templateTimeRenderState.items;
        }
        if ((i & 8) != 0) {
            str2 = templateTimeRenderState.lastMatchSessionId;
        }
        return templateTimeRenderState.a(timeRenderMode, str, list, str2);
    }

    @NotNull
    public final TemplateTimeRenderState a(@NotNull TimeRenderMode mode, @Nullable String entryStyleId, @NotNull List<TemplateTimeRenderItem> items, @Nullable String lastMatchSessionId) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(items, "items");
        return new TemplateTimeRenderState(mode, entryStyleId, items, lastMatchSessionId);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getEntryStyleId() {
        return this.entryStyleId;
    }

    @NotNull
    public final List<TemplateTimeRenderItem> d() {
        return this.items;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TimeRenderMode getMode() {
        return this.mode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTimeRenderState)) {
            return false;
        }
        TemplateTimeRenderState templateTimeRenderState = (TemplateTimeRenderState) other;
        return this.mode == templateTimeRenderState.mode && Intrinsics.areEqual(this.entryStyleId, templateTimeRenderState.entryStyleId) && Intrinsics.areEqual(this.items, templateTimeRenderState.items) && Intrinsics.areEqual(this.lastMatchSessionId, templateTimeRenderState.lastMatchSessionId);
    }

    @NotNull
    public final TemplateTimeState f() {
        TemplateTimeState timeState;
        TemplateTimeRenderItem templateTimeRenderItem = (TemplateTimeRenderItem) CollectionsKt.firstOrNull((List) this.items);
        return (templateTimeRenderItem == null || (timeState = templateTimeRenderItem.getTimeState()) == null) ? new TemplateTimeState(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null) : timeState;
    }

    @Nullable
    public final TemplateTimeState g(@NotNull String imageKey) {
        Object next;
        Intrinsics.checkNotNullParameter(imageKey, "imageKey");
        Iterator<T> it = this.items.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TemplateTimeRenderItem) next).getImageKey(), imageKey)) {
                break;
            }
        }
        TemplateTimeRenderItem templateTimeRenderItem = (TemplateTimeRenderItem) next;
        if (templateTimeRenderItem != null) {
            return templateTimeRenderItem.getTimeState();
        }
        return null;
    }

    @NotNull
    public final TemplateTimeRenderState h(@NotNull TemplateTimeState primary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        TemplateTimeRenderItem templateTimeRenderItem = (TemplateTimeRenderItem) CollectionsKt.firstOrNull((List) this.items);
        if (templateTimeRenderItem == null) {
            templateTimeRenderItem = new TemplateTimeRenderItem(null, null, null, 7, null);
        }
        return b(this, null, null, CollectionsKt.plus((Collection) CollectionsKt.listOf(templateTimeRenderItem.a(null, primary.getTimeStyleId(), primary)), (Iterable) (this.items.size() > 1 ? CollectionsKt.drop(this.items, 1) : CollectionsKt.emptyList())), null, 11, null);
    }

    public int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        String str = this.entryStyleId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.items.hashCode()) * 31;
        String str2 = this.lastMatchSessionId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final TemplateTimeRenderState i(@NotNull TemplateTimeState primary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        return b(this, null, null, CollectionsKt.listOf(new TemplateTimeRenderItem(null, primary.getTimeStyleId(), primary)), null, 11, null);
    }

    @NotNull
    public String toString() {
        return "TemplateTimeRenderState(mode=" + this.mode + ", entryStyleId=" + this.entryStyleId + ", items=" + this.items + ", lastMatchSessionId=" + this.lastMatchSessionId + ")";
    }

    public TemplateTimeRenderState(@NotNull TimeRenderMode mode, @Nullable String str, @NotNull List<TemplateTimeRenderItem> items, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(items, "items");
        this.mode = mode;
        this.entryStyleId = str;
        this.items = items;
        this.lastMatchSessionId = str2;
    }

    public /* synthetic */ TemplateTimeRenderState(TimeRenderMode timeRenderMode, String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TimeRenderMode.NORMAL : timeRenderMode, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.listOf(new TemplateTimeRenderItem(null, null, null, 7, null)) : list, (i & 8) != 0 ? null : str2);
    }
}
