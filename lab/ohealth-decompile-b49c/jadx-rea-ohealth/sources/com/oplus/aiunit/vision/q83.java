package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/q83;", "", "<init>", "()V", "c", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/q83$a;", "Lcom/oplus/aiunit/vision/q83$b;", "Lcom/oplus/aiunit/vision/q83$c;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class q83 {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B^\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012=\u0010\u000e\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dRN\u0010\u000e\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/q83$a;", "Lcom/oplus/aiunit/vision/q83;", "", "loadingMessageRes", "errorToastRes", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "onProgress", "Lkotlin/coroutines/Continuation;", "Lcom/oplus/aiunit/vision/q83$b;", "", "prepare", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "c", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class a extends q83 {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public final Integer loadingMessageRes;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final Integer errorToastRes;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Function2<Function1<? super Integer, Unit>, Continuation<? super Cached>, Object> prepare;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@StringRes @Nullable Integer num, @StringRes @Nullable Integer num2, @NotNull Function2<? super Function1<? super Integer, Unit>, ? super Continuation<? super Cached>, ? extends Object> prepare) {
            super(null);
            Intrinsics.checkNotNullParameter(prepare, "prepare");
            this.loadingMessageRes = num;
            this.errorToastRes = num2;
            this.prepare = prepare;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Integer getErrorToastRes() {
            return this.errorToastRes;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Integer getLoadingMessageRes() {
            return this.loadingMessageRes;
        }

        @NotNull
        public final Function2<Function1<? super Integer, Unit>, Continuation<? super Cached>, Object> c() {
            return this.prepare;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.loadingMessageRes, aVar.loadingMessageRes) && Intrinsics.areEqual(this.errorToastRes, aVar.errorToastRes) && Intrinsics.areEqual(this.prepare, aVar.prepare);
        }

        public int hashCode() {
            Integer num = this.loadingMessageRes;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.errorToastRes;
            return ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + this.prepare.hashCode();
        }

        @NotNull
        public String toString() {
            return "Async";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/q83$b;", "Lcom/oplus/aiunit/vision/q83;", "", "supported", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "templateItem", "", "notSupportedToastRes", "<init>", "(ZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.q83$b, reason: from toString */
    public static final /* data */ class Cached extends q83 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean supported;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final TemplateImageItem templateItem;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final Integer notSupportedToastRes;

        public /* synthetic */ Cached(boolean z, TemplateImageItem templateImageItem, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : templateImageItem, (i & 4) != 0 ? null : num);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Integer getNotSupportedToastRes() {
            return this.notSupportedToastRes;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getSupported() {
            return this.supported;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final TemplateImageItem getTemplateItem() {
            return this.templateItem;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cached)) {
                return false;
            }
            Cached cached = (Cached) other;
            return this.supported == cached.supported && Intrinsics.areEqual(this.templateItem, cached.templateItem) && Intrinsics.areEqual(this.notSupportedToastRes, cached.notSupportedToastRes);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.supported) * 31;
            TemplateImageItem templateImageItem = this.templateItem;
            int iHashCode2 = (iHashCode + (templateImageItem == null ? 0 : templateImageItem.hashCode())) * 31;
            Integer num = this.notSupportedToastRes;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Cached(supported=" + this.supported + ")";
        }

        public Cached(boolean z, @Nullable TemplateImageItem templateImageItem, @StringRes @Nullable Integer num) {
            super(null);
            this.supported = z;
            this.templateItem = templateImageItem;
            this.notSupportedToastRes = num;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/q83$c;", "Lcom/oplus/aiunit/vision/q83;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends q83 {

        @NotNull
        public static final c a = new c();

        public c() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "None";
        }
    }

    public /* synthetic */ q83(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public q83() {
    }
}
