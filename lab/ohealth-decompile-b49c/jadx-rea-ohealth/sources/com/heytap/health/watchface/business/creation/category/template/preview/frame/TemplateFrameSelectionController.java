package com.heytap.health.watchface.business.creation.category.template.preview.frame;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.e6l;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jtm;
import com.oplus.aiunit.vision.qnm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0003 \u000e#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$a;", "callbacks", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$a;)V", "", "index", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/itm;", "frameItem", "", "onlyIfMissing", "c", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/itm;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "rebakeStatic", "", "f", "(Lcom/oplus/aiunit/vision/itm;Z)V", "Landroid/content/Context;", "context", "screenW", "screenH", "", "outputDirPath", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/itm;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$c;", "request", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$a;", "Lkotlinx/coroutines/sync/Mutex;", "b", "Lkotlinx/coroutines/sync/Mutex;", "selectionMutex", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateFrameSelectionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateFrameSelectionController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,245:1\n1573#2:246\n1604#2,4:247\n1761#2,3:251\n1573#2:265\n1604#2,4:266\n1056#2:270\n116#3,11:254\n*S KotlinDebug\n*F\n+ 1 TemplateFrameSelectionController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController\n*L\n69#1:246\n69#1:247,4\n70#1:251,3\n120#1:265\n120#1:266,4\n187#1:270\n110#1:254,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateFrameSelectionController {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final a callbacks;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Mutex selectionMutex;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$a;", "", "Lcom/oplus/aiunit/vision/x2n;", "c", "()Lcom/oplus/aiunit/vision/x2n;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "", "e", "(Ljava/util/List;)V", "Lkotlin/Function1;", "transform", "d", "(Lkotlin/jvm/functions/Function1;)V", "index", "item", "b", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "f", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        int a();

        void b(int index, @NotNull TemplateImageItem item);

        @NotNull
        TemplateUiState c();

        void d(@NotNull Function1<? super TemplateUiState, TemplateUiState> transform);

        void e(@NotNull List<TemplateImageItem> items);

        void f();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010\u000e¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$c;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/itm;", "frameItem", "", "screenW", "screenH", "", "outputDirPath", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/itm;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lcom/oplus/aiunit/vision/itm;", "()Lcom/oplus/aiunit/vision/itm;", "c", "I", "e", "d", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController$c, reason: from toString */
    public static final /* data */ class FrameSelectionRequest {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateFrameItem frameItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int screenW;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int screenH;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String outputDirPath;

        public FrameSelectionRequest(@NotNull Context context, @NotNull TemplateFrameItem frameItem, int i, int i2, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(frameItem, "frameItem");
            this.context = context;
            this.frameItem = frameItem;
            this.screenW = i;
            this.screenH = i2;
            this.outputDirPath = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TemplateFrameItem getFrameItem() {
            return this.frameItem;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final String getOutputDirPath() {
            return this.outputDirPath;
        }

        /* renamed from: d, reason: from getter */
        public final int getScreenH() {
            return this.screenH;
        }

        /* renamed from: e, reason: from getter */
        public final int getScreenW() {
            return this.screenW;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameSelectionRequest)) {
                return false;
            }
            FrameSelectionRequest frameSelectionRequest = (FrameSelectionRequest) other;
            return Intrinsics.areEqual(this.context, frameSelectionRequest.context) && Intrinsics.areEqual(this.frameItem, frameSelectionRequest.frameItem) && this.screenW == frameSelectionRequest.screenW && this.screenH == frameSelectionRequest.screenH && Intrinsics.areEqual(this.outputDirPath, frameSelectionRequest.outputDirPath);
        }

        public int hashCode() {
            int iHashCode = ((((((this.context.hashCode() * 31) + this.frameItem.hashCode()) * 31) + Integer.hashCode(this.screenW)) * 31) + Integer.hashCode(this.screenH)) * 31;
            String str = this.outputDirPath;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "FrameSelectionRequest(context=" + this.context + ", frameItem=" + this.frameItem + ", screenW=" + this.screenW + ", screenH=" + this.screenH + ", outputDirPath=" + this.outputDirPath + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateFrameSelectionController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController\n*L\n1#1,328:1\n187#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        public final /* synthetic */ int i;

        public d(int i) {
            this.i = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((Number) t).intValue() == this.i ? 1 : 0), Integer.valueOf(((Number) t2).intValue() == this.i ? 1 : 0));
        }
    }

    public TemplateFrameSelectionController(@NotNull a callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.callbacks = callbacks;
        this.selectionMutex = MutexKt.Mutex$default(false, 1, null);
    }

    @NotNull
    public final TemplateImageItem c(int index, @NotNull TemplateImageItem item, @NotNull TemplateFrameItem frameItem, boolean onlyIfMissing) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frameItem, "frameItem");
        return jtm.a.d(index, item, frameItem, onlyIfMissing);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull Context context, @NotNull TemplateFrameItem templateFrameItem, int i, int i2, @Nullable String str, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        TemplateFrameSelectionController$applyFrameSelection$1 templateFrameSelectionController$applyFrameSelection$1;
        Context context2;
        TemplateFrameItem templateFrameItem2;
        String str2;
        Mutex mutex;
        int i3;
        FrameSelectionRequest frameSelectionRequest;
        int i4;
        int i5;
        Mutex mutex2;
        if (continuation instanceof TemplateFrameSelectionController$applyFrameSelection$1) {
            templateFrameSelectionController$applyFrameSelection$1 = (TemplateFrameSelectionController$applyFrameSelection$1) continuation;
            int i6 = templateFrameSelectionController$applyFrameSelection$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                templateFrameSelectionController$applyFrameSelection$1.label = i6 - Integer.MIN_VALUE;
            } else {
                templateFrameSelectionController$applyFrameSelection$1 = new TemplateFrameSelectionController$applyFrameSelection$1(this, continuation);
            }
        }
        Object obj = templateFrameSelectionController$applyFrameSelection$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = templateFrameSelectionController$applyFrameSelection$1.label;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                FrameSelectionRequest frameSelectionRequest2 = new FrameSelectionRequest(context, templateFrameItem, i, i2, str);
                Mutex mutex3 = this.selectionMutex;
                templateFrameSelectionController$applyFrameSelection$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                templateFrameSelectionController$applyFrameSelection$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem);
                templateFrameSelectionController$applyFrameSelection$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                templateFrameSelectionController$applyFrameSelection$1.L$3 = frameSelectionRequest2;
                templateFrameSelectionController$applyFrameSelection$1.L$4 = mutex3;
                templateFrameSelectionController$applyFrameSelection$1.I$0 = i;
                templateFrameSelectionController$applyFrameSelection$1.I$1 = i2;
                templateFrameSelectionController$applyFrameSelection$1.I$2 = 0;
                templateFrameSelectionController$applyFrameSelection$1.label = 1;
                if (mutex3.lock(null, templateFrameSelectionController$applyFrameSelection$1) != coroutine_suspended) {
                    context2 = context;
                    templateFrameItem2 = templateFrameItem;
                    str2 = str;
                    mutex = mutex3;
                    i3 = i2;
                    frameSelectionRequest = frameSelectionRequest2;
                    i4 = i;
                    i5 = 0;
                }
                return coroutine_suspended;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) templateFrameSelectionController$applyFrameSelection$1.L$4;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i5 = templateFrameSelectionController$applyFrameSelection$1.I$2;
            i3 = templateFrameSelectionController$applyFrameSelection$1.I$1;
            i4 = templateFrameSelectionController$applyFrameSelection$1.I$0;
            mutex = (Mutex) templateFrameSelectionController$applyFrameSelection$1.L$4;
            frameSelectionRequest = (FrameSelectionRequest) templateFrameSelectionController$applyFrameSelection$1.L$3;
            str2 = (String) templateFrameSelectionController$applyFrameSelection$1.L$2;
            templateFrameItem2 = (TemplateFrameItem) templateFrameSelectionController$applyFrameSelection$1.L$1;
            context2 = (Context) templateFrameSelectionController$applyFrameSelection$1.L$0;
            ResultKt.throwOnFailure(obj);
            templateFrameSelectionController$applyFrameSelection$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            templateFrameSelectionController$applyFrameSelection$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
            templateFrameSelectionController$applyFrameSelection$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            templateFrameSelectionController$applyFrameSelection$1.L$3 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest);
            templateFrameSelectionController$applyFrameSelection$1.L$4 = mutex;
            templateFrameSelectionController$applyFrameSelection$1.I$0 = i4;
            templateFrameSelectionController$applyFrameSelection$1.I$1 = i3;
            templateFrameSelectionController$applyFrameSelection$1.I$2 = i5;
            templateFrameSelectionController$applyFrameSelection$1.I$3 = 0;
            templateFrameSelectionController$applyFrameSelection$1.label = 2;
            if (e(frameSelectionRequest, templateFrameSelectionController$applyFrameSelection$1) != coroutine_suspended) {
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x0146: MOVE (r21 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:23:0x0145 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0148: MOVE (r22 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:23:0x0145 */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x014a: MOVE (r23 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:23:0x0145 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x014c: MOVE (r24 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:23:0x0145 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x014e: MOVE (r19 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:23:0x0145 */
    /* JADX WARN: Path cross not found for [B:65:0x031c, B:68:0x0325], limit reached: 375 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x041d A[Catch: all -> 0x0432, TRY_LEAVE, TryCatch #9 {all -> 0x0432, blocks: (B:100:0x0415, B:102:0x041d, B:116:0x045e), top: B:310:0x0415 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x045e A[Catch: all -> 0x0432, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0432, blocks: (B:100:0x0415, B:102:0x041d, B:116:0x045e), top: B:310:0x0415 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x09ad  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0493 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x03da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0384 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:377:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x039e  */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0626 -> B:294:0x048d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x0742 -> B:198:0x0758). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(FrameSelectionRequest frameSelectionRequest, Continuation<? super Unit> continuation) throws Throwable {
        TemplateFrameSelectionController$runFrameSelectionCycle$1 templateFrameSelectionController$runFrameSelectionCycle$1;
        Object obj;
        TemplateImageItem templateImageItem;
        TemplateImageItem templateImageItem2;
        List list;
        List list2;
        List<TemplateImageItem> list3;
        List<TemplateImageItem> listB;
        TemplateFrameItem templateFrameItem;
        TemplateFrameItem templateFrameItem2;
        FrameSelectionRequest frameSelectionRequest2;
        FrameSelectionRequest frameSelectionRequest3;
        FrameSelectionRequest frameSelectionRequest4;
        long jF;
        int i;
        long j;
        int i2;
        int i3;
        int i4;
        NonCancellable nonCancellable;
        TemplateFrameSelectionController$runFrameSelectionCycle$5 templateFrameSelectionController$runFrameSelectionCycle$5;
        int i5;
        ?? r10;
        int iR;
        int iCoerceIn;
        TemplateImageItem templateImageItem3;
        String str;
        String str2;
        long jB;
        String str3;
        boolean z;
        Object objWithContext;
        FrameSelectionRequest frameSelectionRequest5;
        TemplateFrameItem templateFrameItem3;
        List list4;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        ImageContentType contentType;
        Object obj2;
        Boolean boolBoxBoolean;
        String str4;
        String str5;
        Object obj3;
        Object objA;
        Object obj4;
        Object obj5;
        String rootDir;
        Iterator it;
        Object obj6;
        String str6;
        List list5;
        long j2;
        List list6;
        TemplateFrameItem templateFrameItem4;
        int i6;
        long j3;
        int i7;
        int i8;
        int i9;
        int i10;
        TemplateFrameSelectionController$runFrameSelectionCycle$1 templateFrameSelectionController$runFrameSelectionCycle$12;
        FrameSelectionRequest frameSelectionRequest6;
        int i11;
        int i12;
        List list7;
        TemplateImageItem templateImageItem4;
        List list8;
        List<TemplateImageItem> list9;
        FrameSelectionRequest frameSelectionRequest7;
        Object obj7;
        TemplateImageItem templateImageItem5;
        String str7;
        TemplateFrameItem templateFrameItem5;
        TemplateImageItem templateImageItem6;
        List list10;
        TemplateImageItem templateImageItem7;
        List<TemplateImageItem> list11;
        long j4;
        Object objWithContext2;
        List list12;
        int i13;
        int i14;
        int i15;
        Iterator it2;
        int i16;
        int i17;
        TemplateFrameItem templateFrameItem6;
        FrameSelectionRequest frameSelectionRequest8;
        TemplateFrameSelectionController$runFrameSelectionCycle$1 templateFrameSelectionController$runFrameSelectionCycle$13;
        int i18;
        String str8;
        TemplateFrameSelectionController templateFrameSelectionController;
        Object obj8;
        FrameSelectionRequest frameSelectionRequest9;
        int i19;
        long j5;
        List list13;
        int i20;
        long j6;
        int i21;
        TemplateImageItem templateImageItem8;
        int i22;
        long j7;
        String str9;
        int i23;
        int i24;
        int i25;
        Object obj9;
        int i26;
        List list14;
        long j8;
        String str10;
        int i27;
        TemplateImageItem templateImageItem9;
        FrameSelectionRequest frameSelectionRequest10;
        List list15;
        TemplateFrameItem templateFrameItem7;
        Object obj10;
        Object obj11;
        List list16;
        FrameSelectionRequest frameSelectionRequest11;
        TemplateImageItem templateImageItem10;
        String str11;
        List list17;
        TemplateFrameItem templateFrameItem8;
        long j9;
        int i28;
        int i29;
        List list18;
        long j10;
        TemplateFrameSelectionController templateFrameSelectionController2 = this;
        if (continuation instanceof TemplateFrameSelectionController$runFrameSelectionCycle$1) {
            templateFrameSelectionController$runFrameSelectionCycle$1 = (TemplateFrameSelectionController$runFrameSelectionCycle$1) continuation;
            int i30 = templateFrameSelectionController$runFrameSelectionCycle$1.label;
            if ((i30 & Integer.MIN_VALUE) != 0) {
                templateFrameSelectionController$runFrameSelectionCycle$1.label = i30 - Integer.MIN_VALUE;
            } else {
                templateFrameSelectionController$runFrameSelectionCycle$1 = new TemplateFrameSelectionController$runFrameSelectionCycle$1(templateFrameSelectionController2, continuation);
            }
        }
        Object obj12 = templateFrameSelectionController$runFrameSelectionCycle$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i31 = templateFrameSelectionController$runFrameSelectionCycle$1.label;
        try {
            try {
                switch (i31) {
                    case 0:
                        ResultKt.throwOnFailure(obj12);
                        TemplateFrameItem frameItem = frameSelectionRequest.getFrameItem();
                        hnp.a("TemplateEditViewModel", "applyFrameSelection start relatedId=" + frameItem.getRelatedId() + " id=" + frameItem.getId());
                        listB = templateFrameSelectionController2.callbacks.c().getImage().b();
                        List<TemplateImageItem> list19 = listB;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list19, 10));
                        int i32 = 0;
                        for (Object obj13 : list19) {
                            int i33 = i32 + 1;
                            if (i32 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            TemplateImageItem templateImageItemC = templateFrameSelectionController2.c(i32, (TemplateImageItem) obj13, frameItem, false);
                            arrayList.add(templateImageItemC.isVideoSlot() ? erm.a.p(templateImageItemC, frameSelectionRequest.getScreenW(), frameSelectionRequest.getScreenH(), frameSelectionRequest.getContext()) : e6l.a.a(templateImageItemC, frameSelectionRequest.getScreenW(), frameSelectionRequest.getScreenH()));
                            i32 = i33;
                        }
                        qnm template = templateFrameSelectionController2.callbacks.c().getTemplate();
                        try {
                            try {
                                if (template == null || (imagePalette = template.getImagePalette()) == null || (contentType = imagePalette.getContentType()) == null) {
                                    i5 = 1;
                                } else {
                                    i5 = 1;
                                    r10 = contentType.isMulti() ? 1 : 0;
                                    g gVar = g.a;
                                    iR = gVar.r(arrayList.size(), r10);
                                    iCoerceIn = iR != i5 ? 0 : RangesKt.coerceIn(templateFrameSelectionController2.callbacks.a(), 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(arrayList), 0));
                                    jF = gVar.f(arrayList, iCoerceIn, iR);
                                    templateImageItem3 = (TemplateImageItem) CollectionsKt.getOrNull(arrayList, iCoerceIn);
                                    i = (templateImageItem3 == null && templateImageItem3.isVideoSlot()) ? 1 : 0;
                                    str = " id=";
                                    str2 = "TemplateEditViewModel";
                                    jB = VpLiveRecomposeTracker.a.b(iCoerceIn, jF);
                                    MainCoroutineDispatcher main = Dispatchers.getMain();
                                    str3 = " maskRev=";
                                    TemplateFrameSelectionController$runFrameSelectionCycle$2 templateFrameSelectionController$runFrameSelectionCycle$2 = new TemplateFrameSelectionController$runFrameSelectionCycle$2(templateFrameSelectionController2, arrayList, frameItem, null);
                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = frameSelectionRequest;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = frameItem;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = arrayList;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = templateImageItem3;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = r10;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = iR;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = iCoerceIn;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = jB;
                                    z = true;
                                    templateFrameSelectionController$runFrameSelectionCycle$1.label = 1;
                                    objWithContext = BuildersKt.withContext(main, templateFrameSelectionController$runFrameSelectionCycle$2, templateFrameSelectionController$runFrameSelectionCycle$1);
                                    obj = coroutine_suspended;
                                    if (objWithContext != obj) {
                                        return obj;
                                    }
                                    int i34 = r10;
                                    i2 = iCoerceIn;
                                    i3 = i34;
                                    templateImageItem2 = templateImageItem3;
                                    frameSelectionRequest5 = frameSelectionRequest;
                                    templateFrameItem3 = frameItem;
                                    list4 = arrayList;
                                    i4 = iR;
                                    j = jB;
                                    try {
                                        String id = templateFrameItem3.getId();
                                        if (i == 0) {
                                            z = false;
                                        }
                                        if (templateImageItem2 == null) {
                                            try {
                                                obj2 = obj;
                                                boolBoxBoolean = Boxing.boxBoolean(templateImageItem2.isVideoSlot());
                                            } catch (Throwable th) {
                                                th = th;
                                                frameSelectionRequest3 = frameSelectionRequest5;
                                                list2 = list4;
                                                templateFrameItem2 = templateFrameItem3;
                                                VpLiveRecomposeTracker.a.c(j);
                                                nonCancellable = NonCancellable.INSTANCE;
                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                }
                                            }
                                        } else {
                                            obj2 = obj;
                                            boolBoxBoolean = null;
                                        }
                                        long j11 = j;
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("applyFrameSelection preview published frameId=");
                                            sb.append(id);
                                            str4 = str3;
                                            sb.append(str4);
                                            sb.append(jF);
                                            sb.append(" visibleSlot=");
                                            sb.append(i2);
                                            sb.append(" needsLiveWait=");
                                            sb.append(z);
                                            sb.append(" videoSlot=");
                                            sb.append(boolBoxBoolean);
                                            str5 = str2;
                                            hnp.d(str5, sb.toString());
                                            if (i == 0) {
                                                try {
                                                    templateFrameSelectionController2.callbacks.f();
                                                    VpLiveRecomposeTracker vpLiveRecomposeTracker = VpLiveRecomposeTracker.a;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = frameSelectionRequest5;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = templateFrameItem3;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = list4;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                    j = j11;
                                                    try {
                                                        templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                        frameSelectionRequest3 = frameSelectionRequest5;
                                                        try {
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 2;
                                                            objA = vpLiveRecomposeTracker.a(j, templateFrameSelectionController$runFrameSelectionCycle$1);
                                                            obj4 = obj2;
                                                            if (objA == obj4) {
                                                                return obj4;
                                                            }
                                                            list2 = list4;
                                                            templateFrameItem2 = templateFrameItem3;
                                                            try {
                                                                if (!((Boolean) objA).booleanValue()) {
                                                                    hnp.g(str5, "applyFrameSelection Step2 proceed without live render slot=" + i2);
                                                                }
                                                                try {
                                                                    qnm template2 = templateFrameSelectionController2.callbacks.c().getTemplate();
                                                                    rootDir = template2 != null ? template2.getRootDir() : null;
                                                                    List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.getIndices(list2), new d(i2));
                                                                    it = listSortedWith.iterator();
                                                                    obj6 = obj4;
                                                                    str6 = str5;
                                                                    list5 = listSortedWith;
                                                                    j2 = jF;
                                                                    list6 = list2;
                                                                    templateFrameItem4 = templateFrameItem2;
                                                                    i6 = i;
                                                                    j3 = j;
                                                                    i7 = i3;
                                                                    i8 = i2;
                                                                    i9 = 0;
                                                                    i10 = i4;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$12 = templateFrameSelectionController$runFrameSelectionCycle$1;
                                                                    frameSelectionRequest6 = frameSelectionRequest3;
                                                                    try {
                                                                        if (!it.hasNext()) {
                                                                            try {
                                                                                str7 = str4;
                                                                                int iIntValue = ((Number) it.next()).intValue();
                                                                                int i35 = i9;
                                                                                templateImageItem5 = (TemplateImageItem) list6.get(iIntValue);
                                                                                if (iIntValue != i8) {
                                                                                    List list20 = list6;
                                                                                    obj7 = obj6;
                                                                                    frameSelectionRequest10 = frameSelectionRequest6;
                                                                                    str10 = rootDir;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                    templateImageItem9 = templateImageItem5;
                                                                                    i4 = i10;
                                                                                    i3 = i7;
                                                                                    i2 = i8;
                                                                                    j = j3;
                                                                                    i = i6;
                                                                                    i27 = iIntValue;
                                                                                    list12 = list20;
                                                                                    jF = j2;
                                                                                    list15 = list5;
                                                                                    templateFrameItem7 = templateFrameItem4;
                                                                                    i11 = i35;
                                                                                    CoroutineDispatcher io2 = Dispatchers.getIO();
                                                                                    TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1 templateFrameSelectionController$runFrameSelectionCycle$rebaked$1 = new TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1(frameSelectionRequest10, templateImageItem9, i27, i3 != 0, str10, null);
                                                                                    obj11 = obj7;
                                                                                    list16 = list15;
                                                                                    frameSelectionRequest11 = frameSelectionRequest10;
                                                                                    templateImageItem10 = templateImageItem9;
                                                                                    str11 = str10;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = frameSelectionRequest11;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = templateFrameItem7;
                                                                                    frameSelectionRequest10 = frameSelectionRequest11;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = list12;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = str11;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = SpillingKt.nullOutSpilledVariable(list16);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = it;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = templateImageItem10;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$4 = i11;
                                                                                    int i36 = i27;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$5 = i36;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.label = 4;
                                                                                    objWithContext2 = BuildersKt.withContext(io2, templateFrameSelectionController$runFrameSelectionCycle$rebaked$1, templateFrameSelectionController$runFrameSelectionCycle$1);
                                                                                    obj7 = obj11;
                                                                                    if (objWithContext2 != obj7) {
                                                                                    }
                                                                                    return obj7;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                                                                            TemplateFrameSelectionController$runFrameSelectionCycle$3 templateFrameSelectionController$runFrameSelectionCycle$3 = new TemplateFrameSelectionController$runFrameSelectionCycle$3(null);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$0 = frameSelectionRequest6;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$1 = templateFrameItem4;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$3 = list6;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$5 = rootDir;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$6 = SpillingKt.nullOutSpilledVariable(list5);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$7 = it;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$8 = templateImageItem5;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.L$9 = null;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.I$0 = i7;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.I$1 = i10;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.I$2 = i8;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.J$0 = j2;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.I$3 = i6;
                                                                                            j3 = j10;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.J$1 = j3;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.I$4 = i35;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.I$5 = iIntValue;
                                                                                            i12 = iIntValue;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$12.label = 3;
                                                                                            obj7 = obj6;
                                                                                            if (BuildersKt.withContext(main2, templateFrameSelectionController$runFrameSelectionCycle$3, templateFrameSelectionController$runFrameSelectionCycle$12) != obj7) {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            list9 = listB;
                                                                                                            list8 = list18;
                                                                                                            frameSelectionRequest7 = frameSelectionRequest6;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                                            i4 = i10;
                                                                                                            i2 = i8;
                                                                                                            templateImageItem4 = templateImageItem2;
                                                                                                            list7 = list5;
                                                                                                            templateFrameItem5 = templateFrameItem4;
                                                                                                            i11 = i35;
                                                                                                            CoroutineDispatcher io22 = Dispatchers.getIO();
                                                                                                            TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1 templateFrameSelectionController$runFrameSelectionCycle$rebaked$12 = new TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1(frameSelectionRequest10, templateImageItem9, i27, i3 != 0, str10, null);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = frameSelectionRequest11;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = templateFrameItem7;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = list12;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = str11;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = SpillingKt.nullOutSpilledVariable(list16);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = it;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = templateImageItem10;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$4 = i11;
                                                                                                            int i362 = i27;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$5 = i362;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 4;
                                                                                                            objWithContext2 = BuildersKt.withContext(io22, templateFrameSelectionController$runFrameSelectionCycle$rebaked$12, templateFrameSelectionController$runFrameSelectionCycle$1);
                                                                                                            obj7 = obj11;
                                                                                                            if (objWithContext2 != obj7) {
                                                                                                                j4 = j;
                                                                                                                list11 = listB;
                                                                                                                i13 = i4;
                                                                                                                i14 = i3;
                                                                                                                templateImageItem7 = templateImageItem2;
                                                                                                                list10 = list16;
                                                                                                                i16 = i11;
                                                                                                                templateImageItem6 = templateImageItem10;
                                                                                                                it2 = it;
                                                                                                                i15 = i;
                                                                                                                frameSelectionRequest8 = frameSelectionRequest10;
                                                                                                                templateFrameItem6 = templateFrameItem7;
                                                                                                                i17 = i2;
                                                                                                                str8 = str11;
                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13 = templateFrameSelectionController$runFrameSelectionCycle$1;
                                                                                                                i18 = i362;
                                                                                                                try {
                                                                                                                    templateImageItem8 = (TemplateImageItem) objWithContext2;
                                                                                                                    Object obj14 = obj7;
                                                                                                                    if (templateImageItem8 != null) {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    String widgetId = templateImageItem6.getWidgetId();
                                                                                                                                    String id2 = templateFrameItem6.getId();
                                                                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                                                                    sb2.append("applyFrameSelection persist failed index=");
                                                                                                                                    sb2.append(i18);
                                                                                                                                    sb2.append(" widgetId=");
                                                                                                                                    sb2.append(widgetId);
                                                                                                                                    sb2.append(" frameId=");
                                                                                                                                    sb2.append(id2);
                                                                                                                                    String string = sb2.toString();
                                                                                                                                    String str12 = str6;
                                                                                                                                    hnp.g(str12, string);
                                                                                                                                    list6 = list12;
                                                                                                                                    frameSelectionRequest6 = frameSelectionRequest8;
                                                                                                                                    rootDir = str8;
                                                                                                                                    str6 = str12;
                                                                                                                                    templateFrameItem4 = templateFrameItem6;
                                                                                                                                    it = it2;
                                                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$12 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                    i10 = i13;
                                                                                                                                    i7 = i14;
                                                                                                                                    i8 = i17;
                                                                                                                                    i6 = i22;
                                                                                                                                    list5 = list10;
                                                                                                                                    templateImageItem2 = templateImageItem7;
                                                                                                                                    listB = list11;
                                                                                                                                    str4 = str7;
                                                                                                                                    obj6 = obj14;
                                                                                                                                    j2 = j7;
                                                                                                                                    j3 = j4;
                                                                                                                                    i9 = 1;
                                                                                                                                    if (!it.hasNext()) {
                                                                                                                                        String str13 = str4;
                                                                                                                                        list17 = list6;
                                                                                                                                        int i37 = i9;
                                                                                                                                        String str14 = str6;
                                                                                                                                        obj5 = obj6;
                                                                                                                                        templateFrameSelectionController2 = this;
                                                                                                                                        try {
                                                                                                                                            String relatedId = templateFrameItem4.getRelatedId();
                                                                                                                                            String id3 = templateFrameItem4.getId();
                                                                                                                                            frameSelectionRequest3 = frameSelectionRequest6;
                                                                                                                                            try {
                                                                                                                                                int size = list17.size();
                                                                                                                                                templateFrameItem8 = templateFrameItem4;
                                                                                                                                                boolean z2 = i37 != 0;
                                                                                                                                                try {
                                                                                                                                                    g gVar2 = g.a;
                                                                                                                                                    int i38 = i6;
                                                                                                                                                    try {
                                                                                                                                                        long j12 = j2;
                                                                                                                                                        try {
                                                                                                                                                            long jC = gVar2.c(templateFrameSelectionController2.callbacks.c().getImage().b());
                                                                                                                                                            int i39 = i10;
                                                                                                                                                            int i40 = i7;
                                                                                                                                                            try {
                                                                                                                                                                hnp.d(str14, "applyFrameSelection done relatedId=" + relatedId + str + id3 + " images=" + size + " rebakeFailed=" + z2 + str13 + jC + " pathRev=" + gVar2.d(templateFrameSelectionController2.callbacks.c().getImage().b()));
                                                                                                                                                                VpLiveRecomposeTracker.a.c(j3);
                                                                                                                                                                NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                                                                                                                                                                TemplateFrameSelectionController$runFrameSelectionCycle$5 templateFrameSelectionController$runFrameSelectionCycle$52 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem8);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$3 = SpillingKt.nullOutSpilledVariable(list17);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$5 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$6 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$7 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$8 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.L$9 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.I$0 = i40;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.I$1 = i39;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.I$2 = i8;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.J$0 = j12;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.I$3 = i38;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.J$1 = j3;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12.label = 6;
                                                                                                                                                                if (BuildersKt.withContext(nonCancellable2, templateFrameSelectionController$runFrameSelectionCycle$52, templateFrameSelectionController$runFrameSelectionCycle$12) == obj5) {
                                                                                                                                                                    return obj5;
                                                                                                                                                                }
                                                                                                                                                                return Unit.INSTANCE;
                                                                                                                                                            } catch (Throwable th2) {
                                                                                                                                                                th = th2;
                                                                                                                                                                i28 = i38;
                                                                                                                                                                i29 = i39;
                                                                                                                                                                i3 = i40;
                                                                                                                                                                obj5 = obj5;
                                                                                                                                                                j9 = j12;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                                                                                                i4 = i29;
                                                                                                                                                                i2 = i8;
                                                                                                                                                                j = j3;
                                                                                                                                                                templateFrameItem2 = templateFrameItem8;
                                                                                                                                                                list2 = list17;
                                                                                                                                                                jF = j9;
                                                                                                                                                                i = i28;
                                                                                                                                                                obj = obj5;
                                                                                                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th3) {
                                                                                                                                                            th = th3;
                                                                                                                                                            i3 = i7;
                                                                                                                                                            i28 = i38;
                                                                                                                                                            obj5 = obj5;
                                                                                                                                                            j9 = j12;
                                                                                                                                                            i29 = i10;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                                                                                            i4 = i29;
                                                                                                                                                            i2 = i8;
                                                                                                                                                            j = j3;
                                                                                                                                                            templateFrameItem2 = templateFrameItem8;
                                                                                                                                                            list2 = list17;
                                                                                                                                                            jF = j9;
                                                                                                                                                            i = i28;
                                                                                                                                                            obj = obj5;
                                                                                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th4) {
                                                                                                                                                        th = th4;
                                                                                                                                                        j9 = j2;
                                                                                                                                                        i3 = i7;
                                                                                                                                                        i28 = i38;
                                                                                                                                                        obj5 = obj5;
                                                                                                                                                        i29 = i10;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                                                                                        i4 = i29;
                                                                                                                                                        i2 = i8;
                                                                                                                                                        j = j3;
                                                                                                                                                        templateFrameItem2 = templateFrameItem8;
                                                                                                                                                        list2 = list17;
                                                                                                                                                        jF = j9;
                                                                                                                                                        i = i28;
                                                                                                                                                        obj = obj5;
                                                                                                                                                        VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                        nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                        templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                        if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th5) {
                                                                                                                                                    th = th5;
                                                                                                                                                    j9 = j2;
                                                                                                                                                    i3 = i7;
                                                                                                                                                    i28 = i6;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th6) {
                                                                                                                                                th = th6;
                                                                                                                                                templateFrameItem8 = templateFrameItem4;
                                                                                                                                                j9 = j2;
                                                                                                                                                i3 = i7;
                                                                                                                                                i28 = i6;
                                                                                                                                                i29 = i10;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                                                                                i4 = i29;
                                                                                                                                                i2 = i8;
                                                                                                                                                j = j3;
                                                                                                                                                templateFrameItem2 = templateFrameItem8;
                                                                                                                                                list2 = list17;
                                                                                                                                                jF = j9;
                                                                                                                                                i = i28;
                                                                                                                                                obj = obj5;
                                                                                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th7) {
                                                                                                                                            th = th7;
                                                                                                                                            frameSelectionRequest3 = frameSelectionRequest6;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } catch (Throwable th8) {
                                                                                                                                    th = th8;
                                                                                                                                    i22 = i15;
                                                                                                                                }
                                                                                                                            } catch (Throwable th9) {
                                                                                                                                th = th9;
                                                                                                                                templateFrameSelectionController2 = this;
                                                                                                                                list2 = list12;
                                                                                                                                templateFrameItem2 = templateFrameItem6;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                i4 = i13;
                                                                                                                                i3 = i14;
                                                                                                                                i2 = i17;
                                                                                                                                i = i22;
                                                                                                                                templateImageItem2 = templateImageItem7;
                                                                                                                                listB = list11;
                                                                                                                                obj = obj14;
                                                                                                                                jF = j7;
                                                                                                                                j = j4;
                                                                                                                                frameSelectionRequest4 = frameSelectionRequest8;
                                                                                                                                frameSelectionRequest3 = frameSelectionRequest4;
                                                                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                }
                                                                                                                            }
                                                                                                                            j7 = jF;
                                                                                                                        } catch (Throwable th10) {
                                                                                                                            th = th10;
                                                                                                                            templateFrameSelectionController2 = this;
                                                                                                                            list2 = list12;
                                                                                                                            templateFrameItem2 = templateFrameItem6;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                            i4 = i13;
                                                                                                                            i3 = i14;
                                                                                                                            i2 = i17;
                                                                                                                            i = i22;
                                                                                                                            templateImageItem2 = templateImageItem7;
                                                                                                                            listB = list11;
                                                                                                                            obj = obj14;
                                                                                                                            j = j4;
                                                                                                                            frameSelectionRequest4 = frameSelectionRequest8;
                                                                                                                            frameSelectionRequest3 = frameSelectionRequest4;
                                                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        i22 = i15;
                                                                                                                    } else {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            i19 = i15;
                                                                                                                                            j5 = jF;
                                                                                                                                            str9 = str6;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                String widgetId2 = templateImageItem8.getWidgetId();
                                                                                                                                                                boolean zIsVideoSlot = templateImageItem8.isVideoSlot();
                                                                                                                                                                int i41 = i16;
                                                                                                                                                                String fgPath = templateImageItem8.getFgPath();
                                                                                                                                                                String bgPath = templateImageItem8.getBgPath();
                                                                                                                                                                long editVersion = templateImageItem8.getEditVersion();
                                                                                                                                                                Iterator it3 = it2;
                                                                                                                                                                StringBuilder sb3 = new StringBuilder();
                                                                                                                                                                String str15 = str8;
                                                                                                                                                                sb3.append("applyFrameSelection persist ok index=");
                                                                                                                                                                sb3.append(i18);
                                                                                                                                                                sb3.append(" widgetId=");
                                                                                                                                                                sb3.append(widgetId2);
                                                                                                                                                                sb3.append(" video=");
                                                                                                                                                                sb3.append(zIsVideoSlot);
                                                                                                                                                                sb3.append(" fgPath=");
                                                                                                                                                                sb3.append(fgPath);
                                                                                                                                                                sb3.append(" bgPath=");
                                                                                                                                                                sb3.append(bgPath);
                                                                                                                                                                sb3.append(" editVersion=");
                                                                                                                                                                sb3.append(editVersion);
                                                                                                                                                                hnp.a(str9, sb3.toString());
                                                                                                                                                                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                                                                                                                                                                TemplateFrameSelectionController$runFrameSelectionCycle$4 templateFrameSelectionController$runFrameSelectionCycle$4 = new TemplateFrameSelectionController$runFrameSelectionCycle$4(templateFrameSelectionController, i18, templateImageItem8, null);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$0 = frameSelectionRequest8;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$1 = templateFrameItem6;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$2 = SpillingKt.nullOutSpilledVariable(list11);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$3 = list12;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem7);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$5 = str15;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$6 = SpillingKt.nullOutSpilledVariable(list10);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$7 = it3;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem6);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.L$9 = SpillingKt.nullOutSpilledVariable(templateImageItem8);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.I$0 = i14;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.I$1 = i21;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.I$2 = i20;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.J$0 = j5;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.I$3 = i19;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.J$1 = j6;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.I$4 = i41;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.I$5 = i18;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$13.label = 5;
                                                                                                                                                                obj9 = obj14;
                                                                                                                                                                if (BuildersKt.withContext(main3, templateFrameSelectionController$runFrameSelectionCycle$4, templateFrameSelectionController$runFrameSelectionCycle$13) == obj9) {
                                                                                                                                                                    return obj9;
                                                                                                                                                                }
                                                                                                                                                                list6 = list13;
                                                                                                                                                                i9 = i41;
                                                                                                                                                                i26 = i19;
                                                                                                                                                                list14 = list10;
                                                                                                                                                                templateImageItem2 = templateImageItem7;
                                                                                                                                                                listB = list11;
                                                                                                                                                                templateFrameItem4 = templateFrameItem6;
                                                                                                                                                                rootDir = str15;
                                                                                                                                                                it = it3;
                                                                                                                                                                i7 = i14;
                                                                                                                                                                i8 = i20;
                                                                                                                                                                j8 = j6;
                                                                                                                                                                obj6 = obj9;
                                                                                                                                                                str6 = str9;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$12 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                                                i10 = i21;
                                                                                                                                                                j3 = j8;
                                                                                                                                                                list5 = list14;
                                                                                                                                                                frameSelectionRequest6 = frameSelectionRequest9;
                                                                                                                                                                j2 = j5;
                                                                                                                                                                i6 = i26;
                                                                                                                                                                str4 = str7;
                                                                                                                                                                if (!it.hasNext()) {
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th11) {
                                                                                                                                                                th = th11;
                                                                                                                                                                list13 = list12;
                                                                                                                                                                i20 = i23;
                                                                                                                                                                i21 = i24;
                                                                                                                                                                i14 = i25;
                                                                                                                                                                obj8 = obj14;
                                                                                                                                                                frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                                                                j6 = j4;
                                                                                                                                                                obj = obj8;
                                                                                                                                                                templateFrameItem2 = templateFrameItem6;
                                                                                                                                                                templateFrameSelectionController2 = templateFrameSelectionController;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                                                i3 = i14;
                                                                                                                                                                i4 = i21;
                                                                                                                                                                i2 = i20;
                                                                                                                                                                i = i19;
                                                                                                                                                                frameSelectionRequest3 = frameSelectionRequest9;
                                                                                                                                                                templateImageItem2 = templateImageItem7;
                                                                                                                                                                listB = list11;
                                                                                                                                                                j = j6;
                                                                                                                                                                list2 = list13;
                                                                                                                                                                jF = j5;
                                                                                                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            templateFrameSelectionController = this;
                                                                                                                                                        } catch (Throwable th12) {
                                                                                                                                                            th = th12;
                                                                                                                                                            obj8 = obj14;
                                                                                                                                                            obj = obj8;
                                                                                                                                                            templateFrameItem2 = templateFrameItem6;
                                                                                                                                                            templateFrameSelectionController2 = templateFrameSelectionController;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                                            i3 = i14;
                                                                                                                                                            i4 = i21;
                                                                                                                                                            i2 = i20;
                                                                                                                                                            i = i19;
                                                                                                                                                            frameSelectionRequest3 = frameSelectionRequest9;
                                                                                                                                                            templateImageItem2 = templateImageItem7;
                                                                                                                                                            listB = list11;
                                                                                                                                                            j = j6;
                                                                                                                                                            list2 = list13;
                                                                                                                                                            jF = j5;
                                                                                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        i19 = i19;
                                                                                                                                                        j6 = j4;
                                                                                                                                                    } catch (Throwable th13) {
                                                                                                                                                        th = th13;
                                                                                                                                                        templateFrameSelectionController = this;
                                                                                                                                                    }
                                                                                                                                                    i24 = i13;
                                                                                                                                                    i25 = i14;
                                                                                                                                                } catch (Throwable th14) {
                                                                                                                                                    th = th14;
                                                                                                                                                    templateFrameSelectionController = this;
                                                                                                                                                    list13 = list12;
                                                                                                                                                    i21 = i13;
                                                                                                                                                }
                                                                                                                                                i23 = i17;
                                                                                                                                            } catch (Throwable th15) {
                                                                                                                                                th = th15;
                                                                                                                                                templateFrameSelectionController = this;
                                                                                                                                                list13 = list12;
                                                                                                                                                frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                                                i20 = i17;
                                                                                                                                                obj8 = obj14;
                                                                                                                                                j6 = j4;
                                                                                                                                                i21 = i13;
                                                                                                                                                obj = obj8;
                                                                                                                                                templateFrameItem2 = templateFrameItem6;
                                                                                                                                                templateFrameSelectionController2 = templateFrameSelectionController;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                                i3 = i14;
                                                                                                                                                i4 = i21;
                                                                                                                                                i2 = i20;
                                                                                                                                                i = i19;
                                                                                                                                                frameSelectionRequest3 = frameSelectionRequest9;
                                                                                                                                                templateImageItem2 = templateImageItem7;
                                                                                                                                                listB = list11;
                                                                                                                                                j = j6;
                                                                                                                                                list2 = list13;
                                                                                                                                                jF = j5;
                                                                                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th16) {
                                                                                                                                            th = th16;
                                                                                                                                            i19 = i19;
                                                                                                                                            obj8 = obj14;
                                                                                                                                            j6 = j4;
                                                                                                                                            obj = obj8;
                                                                                                                                            templateFrameItem2 = templateFrameItem6;
                                                                                                                                            templateFrameSelectionController2 = templateFrameSelectionController;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                            i3 = i14;
                                                                                                                                            i4 = i21;
                                                                                                                                            i2 = i20;
                                                                                                                                            i = i19;
                                                                                                                                            frameSelectionRequest3 = frameSelectionRequest9;
                                                                                                                                            templateImageItem2 = templateImageItem7;
                                                                                                                                            listB = list11;
                                                                                                                                            j = j6;
                                                                                                                                            list2 = list13;
                                                                                                                                            jF = j5;
                                                                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        j5 = j5;
                                                                                                                                    } catch (Throwable th17) {
                                                                                                                                        th = th17;
                                                                                                                                        j5 = j5;
                                                                                                                                    }
                                                                                                                                    list13 = list12;
                                                                                                                                    frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                                } catch (Throwable th18) {
                                                                                                                                    th = th18;
                                                                                                                                    list13 = list12;
                                                                                                                                    frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                                }
                                                                                                                                i20 = i23;
                                                                                                                            } catch (Throwable th19) {
                                                                                                                                th = th19;
                                                                                                                                list13 = list12;
                                                                                                                                i20 = i23;
                                                                                                                                obj8 = obj14;
                                                                                                                                frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                                j6 = j4;
                                                                                                                                obj = obj8;
                                                                                                                                templateFrameItem2 = templateFrameItem6;
                                                                                                                                templateFrameSelectionController2 = templateFrameSelectionController;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                                i3 = i14;
                                                                                                                                i4 = i21;
                                                                                                                                i2 = i20;
                                                                                                                                i = i19;
                                                                                                                                frameSelectionRequest3 = frameSelectionRequest9;
                                                                                                                                templateImageItem2 = templateImageItem7;
                                                                                                                                listB = list11;
                                                                                                                                j = j6;
                                                                                                                                list2 = list13;
                                                                                                                                jF = j5;
                                                                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i21 = i24;
                                                                                                                        } catch (Throwable th20) {
                                                                                                                            th = th20;
                                                                                                                            list13 = list12;
                                                                                                                            i20 = i23;
                                                                                                                            i21 = i24;
                                                                                                                            obj8 = obj14;
                                                                                                                            frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                            j6 = j4;
                                                                                                                            obj = obj8;
                                                                                                                            templateFrameItem2 = templateFrameItem6;
                                                                                                                            templateFrameSelectionController2 = templateFrameSelectionController;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$13;
                                                                                                                            i3 = i14;
                                                                                                                            i4 = i21;
                                                                                                                            i2 = i20;
                                                                                                                            i = i19;
                                                                                                                            frameSelectionRequest3 = frameSelectionRequest9;
                                                                                                                            templateImageItem2 = templateImageItem7;
                                                                                                                            listB = list11;
                                                                                                                            j = j6;
                                                                                                                            list2 = list13;
                                                                                                                            jF = j5;
                                                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        i14 = i25;
                                                                                                                    }
                                                                                                                } catch (Throwable th21) {
                                                                                                                    th = th21;
                                                                                                                    templateFrameSelectionController = this;
                                                                                                                    obj8 = obj7;
                                                                                                                    frameSelectionRequest9 = frameSelectionRequest8;
                                                                                                                    i19 = i15;
                                                                                                                    j5 = jF;
                                                                                                                    list13 = list12;
                                                                                                                    i20 = i17;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable th22) {
                                                                                                            th = th22;
                                                                                                            frameSelectionRequest10 = frameSelectionRequest11;
                                                                                                            obj10 = obj11;
                                                                                                            templateFrameSelectionController2 = this;
                                                                                                            list2 = list12;
                                                                                                            templateFrameItem2 = templateFrameItem7;
                                                                                                            obj = obj10;
                                                                                                            frameSelectionRequest3 = frameSelectionRequest10;
                                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                                return obj;
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                        obj11 = obj7;
                                                                                                        list16 = list15;
                                                                                                        frameSelectionRequest11 = frameSelectionRequest10;
                                                                                                        templateImageItem10 = templateImageItem9;
                                                                                                        str11 = str10;
                                                                                                    } catch (Throwable th23) {
                                                                                                        th = th23;
                                                                                                        obj10 = obj7;
                                                                                                    }
                                                                                                    i27 = i12;
                                                                                                    str10 = rootDir;
                                                                                                    templateImageItem9 = templateImageItem5;
                                                                                                    i3 = i7;
                                                                                                    list12 = list8;
                                                                                                    frameSelectionRequest10 = frameSelectionRequest7;
                                                                                                    long j13 = j2;
                                                                                                    templateFrameItem7 = templateFrameItem5;
                                                                                                    j = j3;
                                                                                                    i = i6;
                                                                                                    list15 = list7;
                                                                                                    templateImageItem2 = templateImageItem4;
                                                                                                    listB = list9;
                                                                                                    jF = j13;
                                                                                                } catch (Throwable th24) {
                                                                                                    th = th24;
                                                                                                    templateFrameSelectionController2 = this;
                                                                                                    obj10 = obj11;
                                                                                                    list2 = list12;
                                                                                                    templateFrameItem2 = templateFrameItem7;
                                                                                                    obj = obj10;
                                                                                                    frameSelectionRequest3 = frameSelectionRequest10;
                                                                                                    VpLiveRecomposeTracker.a.c(j);
                                                                                                    nonCancellable = NonCancellable.INSTANCE;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                                    if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                                    }
                                                                                                }
                                                                                                frameSelectionRequest10 = frameSelectionRequest11;
                                                                                            }
                                                                                            return obj7;
                                                                                        } catch (Throwable th25) {
                                                                                            th = th25;
                                                                                            frameSelectionRequest3 = frameSelectionRequest6;
                                                                                            templateFrameItem2 = templateFrameItem4;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                            i4 = i10;
                                                                                            i3 = i7;
                                                                                            i2 = i8;
                                                                                            j = j3;
                                                                                            i = i6;
                                                                                            list2 = list18;
                                                                                            jF = j2;
                                                                                            obj = obj6;
                                                                                            templateFrameSelectionController2 = this;
                                                                                            VpLiveRecomposeTracker.a.c(j);
                                                                                            nonCancellable = NonCancellable.INSTANCE;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                            }
                                                                                        }
                                                                                        list18 = list6;
                                                                                    } catch (Throwable th26) {
                                                                                        th = th26;
                                                                                    }
                                                                                } catch (Throwable th27) {
                                                                                    th = th27;
                                                                                    j3 = j10;
                                                                                    list18 = list6;
                                                                                    frameSelectionRequest3 = frameSelectionRequest6;
                                                                                    templateFrameItem2 = templateFrameItem4;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                    i4 = i10;
                                                                                    i3 = i7;
                                                                                    i2 = i8;
                                                                                    j = j3;
                                                                                    i = i6;
                                                                                    list2 = list18;
                                                                                    jF = j2;
                                                                                    obj = obj6;
                                                                                    templateFrameSelectionController2 = this;
                                                                                    VpLiveRecomposeTracker.a.c(j);
                                                                                    nonCancellable = NonCancellable.INSTANCE;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                    if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                    }
                                                                                }
                                                                                j10 = j3;
                                                                            } catch (Throwable th28) {
                                                                                th = th28;
                                                                                List list21 = list6;
                                                                                obj5 = obj6;
                                                                                templateFrameSelectionController2 = this;
                                                                                frameSelectionRequest3 = frameSelectionRequest6;
                                                                                templateFrameItem2 = templateFrameItem4;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1 = templateFrameSelectionController$runFrameSelectionCycle$12;
                                                                                i4 = i10;
                                                                                i3 = i7;
                                                                                i2 = i8;
                                                                                j = j3;
                                                                                i = i6;
                                                                                list2 = list21;
                                                                                jF = j2;
                                                                                obj = obj5;
                                                                                VpLiveRecomposeTracker.a.c(j);
                                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Throwable th29) {
                                                                        th = th29;
                                                                        list17 = list6;
                                                                        frameSelectionRequest3 = frameSelectionRequest6;
                                                                        templateFrameItem8 = templateFrameItem4;
                                                                        j9 = j2;
                                                                        i3 = i7;
                                                                        i28 = i6;
                                                                        obj5 = obj6;
                                                                        templateFrameSelectionController2 = this;
                                                                    }
                                                                } catch (Throwable th30) {
                                                                    th = th30;
                                                                    obj5 = obj4;
                                                                    obj = obj5;
                                                                    VpLiveRecomposeTracker.a.c(j);
                                                                    nonCancellable = NonCancellable.INSTANCE;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                    templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                    if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                    }
                                                                }
                                                            } catch (Throwable th31) {
                                                                th = th31;
                                                                obj = obj4;
                                                                VpLiveRecomposeTracker.a.c(j);
                                                                nonCancellable = NonCancellable.INSTANCE;
                                                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                                }
                                                            }
                                                        } catch (Throwable th32) {
                                                            th = th32;
                                                            obj3 = obj2;
                                                            obj = obj3;
                                                            list2 = list4;
                                                            templateFrameItem2 = templateFrameItem3;
                                                            VpLiveRecomposeTracker.a.c(j);
                                                            nonCancellable = NonCancellable.INSTANCE;
                                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                                            }
                                                        }
                                                    } catch (Throwable th33) {
                                                        th = th33;
                                                        frameSelectionRequest3 = frameSelectionRequest5;
                                                    }
                                                } catch (Throwable th34) {
                                                    th = th34;
                                                    frameSelectionRequest3 = frameSelectionRequest5;
                                                    obj3 = obj2;
                                                    j = j11;
                                                }
                                            } else {
                                                frameSelectionRequest3 = frameSelectionRequest5;
                                                obj4 = obj2;
                                                j = j11;
                                                list2 = list4;
                                                templateFrameItem2 = templateFrameItem3;
                                                qnm template22 = templateFrameSelectionController2.callbacks.c().getTemplate();
                                                if (template22 != null) {
                                                }
                                                List listSortedWith2 = CollectionsKt.sortedWith(CollectionsKt.getIndices(list2), new d(i2));
                                                it = listSortedWith2.iterator();
                                                obj6 = obj4;
                                                str6 = str5;
                                                list5 = listSortedWith2;
                                                j2 = jF;
                                                list6 = list2;
                                                templateFrameItem4 = templateFrameItem2;
                                                i6 = i;
                                                j3 = j;
                                                i7 = i3;
                                                i8 = i2;
                                                i9 = 0;
                                                i10 = i4;
                                                templateFrameSelectionController$runFrameSelectionCycle$12 = templateFrameSelectionController$runFrameSelectionCycle$1;
                                                frameSelectionRequest6 = frameSelectionRequest3;
                                                if (!it.hasNext()) {
                                                }
                                            }
                                        } catch (Throwable th35) {
                                            th = th35;
                                            frameSelectionRequest3 = frameSelectionRequest5;
                                            j = j11;
                                            Object obj15 = obj2;
                                            list2 = list4;
                                            templateFrameItem2 = templateFrameItem3;
                                            obj = obj15;
                                            VpLiveRecomposeTracker.a.c(j);
                                            nonCancellable = NonCancellable.INSTANCE;
                                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                            }
                                        }
                                    } catch (Throwable th36) {
                                        th = th36;
                                        frameSelectionRequest3 = frameSelectionRequest5;
                                    }
                                }
                                TemplateFrameSelectionController$runFrameSelectionCycle$2 templateFrameSelectionController$runFrameSelectionCycle$22 = new TemplateFrameSelectionController$runFrameSelectionCycle$2(templateFrameSelectionController2, arrayList, frameItem, null);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = frameSelectionRequest;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = frameItem;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = arrayList;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = templateImageItem3;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = r10;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = iR;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = iCoerceIn;
                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = jB;
                                z = true;
                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 1;
                                objWithContext = BuildersKt.withContext(main, templateFrameSelectionController$runFrameSelectionCycle$22, templateFrameSelectionController$runFrameSelectionCycle$1);
                                obj = coroutine_suspended;
                                if (objWithContext != obj) {
                                }
                            } catch (Throwable th37) {
                                th = th37;
                                obj = coroutine_suspended;
                                int i42 = r10;
                                i2 = iCoerceIn;
                                i3 = i42;
                                frameSelectionRequest3 = frameSelectionRequest;
                                templateFrameItem2 = frameItem;
                                list2 = arrayList;
                                i4 = iR;
                                templateImageItem2 = templateImageItem3;
                                j = jB;
                                VpLiveRecomposeTracker.a.c(j);
                                nonCancellable = NonCancellable.INSTANCE;
                                templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                                templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                                templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                                templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                                templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                                templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                                if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                                }
                            }
                            MainCoroutineDispatcher main4 = Dispatchers.getMain();
                            str3 = " maskRev=";
                        } catch (Throwable th38) {
                            th = th38;
                            obj = coroutine_suspended;
                        }
                        g gVar3 = g.a;
                        iR = gVar3.r(arrayList.size(), r10);
                        if (iR != i5) {
                        }
                        jF = gVar3.f(arrayList, iCoerceIn, iR);
                        templateImageItem3 = (TemplateImageItem) CollectionsKt.getOrNull(arrayList, iCoerceIn);
                        if (templateImageItem3 == null) {
                        }
                        str = " id=";
                        str2 = "TemplateEditViewModel";
                        jB = VpLiveRecomposeTracker.a.b(iCoerceIn, jF);
                        break;
                    case 1:
                        j = templateFrameSelectionController$runFrameSelectionCycle$1.J$1;
                        i = templateFrameSelectionController$runFrameSelectionCycle$1.I$3;
                        jF = templateFrameSelectionController$runFrameSelectionCycle$1.J$0;
                        i2 = templateFrameSelectionController$runFrameSelectionCycle$1.I$2;
                        i4 = templateFrameSelectionController$runFrameSelectionCycle$1.I$1;
                        i3 = templateFrameSelectionController$runFrameSelectionCycle$1.I$0;
                        templateImageItem2 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$4;
                        List list22 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$3;
                        listB = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$2;
                        TemplateFrameItem templateFrameItem9 = (TemplateFrameItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$1;
                        frameSelectionRequest5 = (FrameSelectionRequest) templateFrameSelectionController$runFrameSelectionCycle$1.L$0;
                        ResultKt.throwOnFailure(obj12);
                        str3 = " maskRev=";
                        str = " id=";
                        str2 = "TemplateEditViewModel";
                        list4 = list22;
                        templateFrameItem3 = templateFrameItem9;
                        obj = coroutine_suspended;
                        z = true;
                        String id4 = templateFrameItem3.getId();
                        if (i == 0) {
                        }
                        if (templateImageItem2 == null) {
                        }
                        long j112 = j;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("applyFrameSelection preview published frameId=");
                        sb4.append(id4);
                        str4 = str3;
                        sb4.append(str4);
                        sb4.append(jF);
                        sb4.append(" visibleSlot=");
                        sb4.append(i2);
                        sb4.append(" needsLiveWait=");
                        sb4.append(z);
                        sb4.append(" videoSlot=");
                        sb4.append(boolBoxBoolean);
                        str5 = str2;
                        hnp.d(str5, sb4.toString());
                        if (i == 0) {
                        }
                        break;
                    case 2:
                        j = templateFrameSelectionController$runFrameSelectionCycle$1.J$1;
                        i = templateFrameSelectionController$runFrameSelectionCycle$1.I$3;
                        jF = templateFrameSelectionController$runFrameSelectionCycle$1.J$0;
                        i2 = templateFrameSelectionController$runFrameSelectionCycle$1.I$2;
                        i4 = templateFrameSelectionController$runFrameSelectionCycle$1.I$1;
                        i3 = templateFrameSelectionController$runFrameSelectionCycle$1.I$0;
                        templateImageItem2 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$4;
                        list2 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$3;
                        listB = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$2;
                        templateFrameItem2 = (TemplateFrameItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$1;
                        FrameSelectionRequest frameSelectionRequest12 = (FrameSelectionRequest) templateFrameSelectionController$runFrameSelectionCycle$1.L$0;
                        ResultKt.throwOnFailure(obj12);
                        frameSelectionRequest3 = frameSelectionRequest12;
                        str4 = " maskRev=";
                        str5 = "TemplateEditViewModel";
                        obj4 = coroutine_suspended;
                        objA = obj12;
                        str = " id=";
                        if (!((Boolean) objA).booleanValue()) {
                        }
                        qnm template222 = templateFrameSelectionController2.callbacks.c().getTemplate();
                        if (template222 != null) {
                        }
                        List listSortedWith22 = CollectionsKt.sortedWith(CollectionsKt.getIndices(list2), new d(i2));
                        it = listSortedWith22.iterator();
                        obj6 = obj4;
                        str6 = str5;
                        list5 = listSortedWith22;
                        j2 = jF;
                        list6 = list2;
                        templateFrameItem4 = templateFrameItem2;
                        i6 = i;
                        j3 = j;
                        i7 = i3;
                        i8 = i2;
                        i9 = 0;
                        i10 = i4;
                        templateFrameSelectionController$runFrameSelectionCycle$12 = templateFrameSelectionController$runFrameSelectionCycle$1;
                        frameSelectionRequest6 = frameSelectionRequest3;
                        if (!it.hasNext()) {
                        }
                        break;
                    case 3:
                        int i43 = templateFrameSelectionController$runFrameSelectionCycle$1.I$5;
                        i11 = templateFrameSelectionController$runFrameSelectionCycle$1.I$4;
                        long j14 = templateFrameSelectionController$runFrameSelectionCycle$1.J$1;
                        int i44 = templateFrameSelectionController$runFrameSelectionCycle$1.I$3;
                        long j15 = templateFrameSelectionController$runFrameSelectionCycle$1.J$0;
                        i2 = templateFrameSelectionController$runFrameSelectionCycle$1.I$2;
                        i4 = templateFrameSelectionController$runFrameSelectionCycle$1.I$1;
                        int i45 = templateFrameSelectionController$runFrameSelectionCycle$1.I$0;
                        i12 = i43;
                        TemplateImageItem templateImageItem11 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$8;
                        Iterator it4 = (Iterator) templateFrameSelectionController$runFrameSelectionCycle$1.L$7;
                        list7 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$6;
                        String str16 = (String) templateFrameSelectionController$runFrameSelectionCycle$1.L$5;
                        templateImageItem4 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$4;
                        list8 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$3;
                        list9 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$2;
                        TemplateFrameItem templateFrameItem10 = (TemplateFrameItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$1;
                        frameSelectionRequest7 = (FrameSelectionRequest) templateFrameSelectionController$runFrameSelectionCycle$1.L$0;
                        ResultKt.throwOnFailure(obj12);
                        str6 = "TemplateEditViewModel";
                        it = it4;
                        obj7 = coroutine_suspended;
                        str = " id=";
                        rootDir = str16;
                        templateImageItem5 = templateImageItem11;
                        str7 = " maskRev=";
                        j2 = j15;
                        i6 = i44;
                        j3 = j14;
                        templateFrameItem5 = templateFrameItem10;
                        i7 = i45;
                        i27 = i12;
                        str10 = rootDir;
                        templateImageItem9 = templateImageItem5;
                        i3 = i7;
                        list12 = list8;
                        frameSelectionRequest10 = frameSelectionRequest7;
                        long j132 = j2;
                        templateFrameItem7 = templateFrameItem5;
                        j = j3;
                        i = i6;
                        list15 = list7;
                        templateImageItem2 = templateImageItem4;
                        listB = list9;
                        jF = j132;
                        CoroutineDispatcher io222 = Dispatchers.getIO();
                        TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1 templateFrameSelectionController$runFrameSelectionCycle$rebaked$122 = new TemplateFrameSelectionController$runFrameSelectionCycle$rebaked$1(frameSelectionRequest10, templateImageItem9, i27, i3 != 0, str10, null);
                        obj11 = obj7;
                        list16 = list15;
                        frameSelectionRequest11 = frameSelectionRequest10;
                        templateImageItem10 = templateImageItem9;
                        str11 = str10;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = frameSelectionRequest11;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = templateFrameItem7;
                        frameSelectionRequest10 = frameSelectionRequest11;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = list12;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = str11;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = SpillingKt.nullOutSpilledVariable(list16);
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = it;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = templateImageItem10;
                        templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                        templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                        templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                        templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                        templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                        templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                        templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                        templateFrameSelectionController$runFrameSelectionCycle$1.I$4 = i11;
                        int i3622 = i27;
                        templateFrameSelectionController$runFrameSelectionCycle$1.I$5 = i3622;
                        templateFrameSelectionController$runFrameSelectionCycle$1.label = 4;
                        objWithContext2 = BuildersKt.withContext(io222, templateFrameSelectionController$runFrameSelectionCycle$rebaked$122, templateFrameSelectionController$runFrameSelectionCycle$1);
                        obj7 = obj11;
                        if (objWithContext2 != obj7) {
                        }
                        return obj7;
                    case 4:
                        int i46 = templateFrameSelectionController$runFrameSelectionCycle$1.I$5;
                        int i47 = templateFrameSelectionController$runFrameSelectionCycle$1.I$4;
                        long j16 = templateFrameSelectionController$runFrameSelectionCycle$1.J$1;
                        int i48 = templateFrameSelectionController$runFrameSelectionCycle$1.I$3;
                        jF = templateFrameSelectionController$runFrameSelectionCycle$1.J$0;
                        int i49 = templateFrameSelectionController$runFrameSelectionCycle$1.I$2;
                        int i50 = templateFrameSelectionController$runFrameSelectionCycle$1.I$1;
                        int i51 = templateFrameSelectionController$runFrameSelectionCycle$1.I$0;
                        templateImageItem6 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$8;
                        Iterator it5 = (Iterator) templateFrameSelectionController$runFrameSelectionCycle$1.L$7;
                        list10 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$6;
                        String str17 = (String) templateFrameSelectionController$runFrameSelectionCycle$1.L$5;
                        templateImageItem7 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$4;
                        List list23 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$3;
                        list11 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$2;
                        TemplateFrameItem templateFrameItem11 = (TemplateFrameItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$1;
                        FrameSelectionRequest frameSelectionRequest13 = (FrameSelectionRequest) templateFrameSelectionController$runFrameSelectionCycle$1.L$0;
                        ResultKt.throwOnFailure(obj12);
                        obj7 = coroutine_suspended;
                        j4 = j16;
                        objWithContext2 = obj12;
                        list12 = list23;
                        str = " id=";
                        i13 = i50;
                        i14 = i51;
                        i15 = i48;
                        it2 = it5;
                        i16 = i47;
                        str6 = "TemplateEditViewModel";
                        i17 = i49;
                        templateFrameItem6 = templateFrameItem11;
                        frameSelectionRequest8 = frameSelectionRequest13;
                        templateFrameSelectionController$runFrameSelectionCycle$13 = templateFrameSelectionController$runFrameSelectionCycle$1;
                        str7 = " maskRev=";
                        i18 = i46;
                        str8 = str17;
                        templateImageItem8 = (TemplateImageItem) objWithContext2;
                        Object obj142 = obj7;
                        if (templateImageItem8 != null) {
                        }
                        break;
                    case 5:
                        int i52 = templateFrameSelectionController$runFrameSelectionCycle$1.I$4;
                        j = templateFrameSelectionController$runFrameSelectionCycle$1.J$1;
                        i = templateFrameSelectionController$runFrameSelectionCycle$1.I$3;
                        jF = templateFrameSelectionController$runFrameSelectionCycle$1.J$0;
                        i2 = templateFrameSelectionController$runFrameSelectionCycle$1.I$2;
                        i4 = templateFrameSelectionController$runFrameSelectionCycle$1.I$1;
                        i3 = templateFrameSelectionController$runFrameSelectionCycle$1.I$0;
                        Iterator it6 = (Iterator) templateFrameSelectionController$runFrameSelectionCycle$1.L$7;
                        list14 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$6;
                        String str18 = (String) templateFrameSelectionController$runFrameSelectionCycle$1.L$5;
                        templateImageItem2 = (TemplateImageItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$4;
                        list2 = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$3;
                        listB = (List) templateFrameSelectionController$runFrameSelectionCycle$1.L$2;
                        templateFrameItem2 = (TemplateFrameItem) templateFrameSelectionController$runFrameSelectionCycle$1.L$1;
                        FrameSelectionRequest frameSelectionRequest14 = (FrameSelectionRequest) templateFrameSelectionController$runFrameSelectionCycle$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj12);
                            str7 = " maskRev=";
                            str = " id=";
                            str9 = "TemplateEditViewModel";
                            i26 = i;
                            j5 = jF;
                            it = it6;
                            i21 = i4;
                            j8 = j;
                            i7 = i3;
                            i8 = i2;
                            list6 = list2;
                            frameSelectionRequest9 = frameSelectionRequest14;
                            templateFrameSelectionController$runFrameSelectionCycle$13 = templateFrameSelectionController$runFrameSelectionCycle$1;
                            obj9 = coroutine_suspended;
                            i9 = i52;
                            rootDir = str18;
                            templateFrameItem4 = templateFrameItem2;
                            obj6 = obj9;
                            str6 = str9;
                            templateFrameSelectionController$runFrameSelectionCycle$12 = templateFrameSelectionController$runFrameSelectionCycle$13;
                            i10 = i21;
                            j3 = j8;
                            list5 = list14;
                            frameSelectionRequest6 = frameSelectionRequest9;
                            j2 = j5;
                            i6 = i26;
                            str4 = str7;
                            if (!it.hasNext()) {
                            }
                        } catch (Throwable th39) {
                            th = th39;
                            obj = coroutine_suspended;
                            frameSelectionRequest3 = frameSelectionRequest14;
                            VpLiveRecomposeTracker.a.c(j);
                            nonCancellable = NonCancellable.INSTANCE;
                            templateFrameSelectionController$runFrameSelectionCycle$5 = new TemplateFrameSelectionController$runFrameSelectionCycle$5(templateFrameSelectionController2, null);
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(frameSelectionRequest3);
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(listB);
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$5 = th;
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$6 = null;
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$7 = null;
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$8 = null;
                            templateFrameSelectionController$runFrameSelectionCycle$1.L$9 = null;
                            templateFrameSelectionController$runFrameSelectionCycle$1.I$0 = i3;
                            templateFrameSelectionController$runFrameSelectionCycle$1.I$1 = i4;
                            templateFrameSelectionController$runFrameSelectionCycle$1.I$2 = i2;
                            templateFrameSelectionController$runFrameSelectionCycle$1.J$0 = jF;
                            templateFrameSelectionController$runFrameSelectionCycle$1.I$3 = i;
                            templateFrameSelectionController$runFrameSelectionCycle$1.J$1 = j;
                            templateFrameSelectionController$runFrameSelectionCycle$1.label = 7;
                            if (BuildersKt.withContext(nonCancellable, templateFrameSelectionController$runFrameSelectionCycle$5, templateFrameSelectionController$runFrameSelectionCycle$1) != obj) {
                            }
                        }
                        break;
                    case 6:
                        ResultKt.throwOnFailure(obj12);
                        return Unit.INSTANCE;
                    case 7:
                        Throwable th40 = (Throwable) templateFrameSelectionController$runFrameSelectionCycle$1.L$5;
                        ResultKt.throwOnFailure(obj12);
                        throw th40;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th41) {
                th = th41;
                obj = coroutine_suspended;
                frameSelectionRequest4 = i31;
            }
        } catch (Throwable th42) {
            th = th42;
            obj = coroutine_suspended;
            templateImageItem2 = templateImageItem;
            list2 = list;
            listB = list3;
            templateFrameItem2 = templateFrameItem;
            frameSelectionRequest3 = frameSelectionRequest2;
        }
    }

    public final void f(@NotNull TemplateFrameItem frameItem, boolean rebakeStatic) {
        Intrinsics.checkNotNullParameter(frameItem, "frameItem");
        List<TemplateImageItem> listB = this.callbacks.c().getImage().b();
        if (listB.isEmpty()) {
            return;
        }
        List<TemplateImageItem> list = listB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(c(i, (TemplateImageItem) obj, frameItem, true));
            i = i2;
        }
        List<Pair> listZip = CollectionsKt.zip(arrayList, list);
        if ((listZip instanceof Collection) && listZip.isEmpty()) {
            return;
        }
        for (Pair pair : listZip) {
            TemplateImageItem templateImageItem = (TemplateImageItem) pair.component1();
            TemplateImageItem templateImageItem2 = (TemplateImageItem) pair.component2();
            if (templateImageItem.getBgMask() != templateImageItem2.getBgMask() || templateImageItem.getFgMask() != templateImageItem2.getFgMask() || templateImageItem.getVideoFgMask() != templateImageItem2.getVideoFgMask() || templateImageItem.getBorder() != templateImageItem2.getBorder() || !Intrinsics.areEqual(templateImageItem.getBgShadeMask(), templateImageItem2.getBgShadeMask()) || templateImageItem.getBgShadeNotTint() != templateImageItem2.getBgShadeNotTint() || !Intrinsics.areEqual(templateImageItem.getBgMaskPath(), templateImageItem2.getBgMaskPath()) || !Intrinsics.areEqual(templateImageItem.getFgMaskPath(), templateImageItem2.getFgMaskPath()) || !Intrinsics.areEqual(templateImageItem.getVideoFgMaskPath(), templateImageItem2.getVideoFgMaskPath()) || !Intrinsics.areEqual(templateImageItem.getBorderPath(), templateImageItem2.getBorderPath()) || !Intrinsics.areEqual(templateImageItem.getGuideLines(), templateImageItem2.getGuideLines())) {
                this.callbacks.e(arrayList);
                hnp.d("TemplateEditViewModel", "syncSelectedFrameToImageItems frameId=" + frameItem.getId() + " count=" + arrayList.size() + " rebakeStatic=" + rebakeStatic);
                return;
            }
        }
    }
}
