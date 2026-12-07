package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.video.model.PlayerPresentationShape;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.business.view.OStickerView;
import com.heytap.health.watch.watchface.business.view.WfPreviewImageView;
import com.heytap.health.watch.watchface.business.view.a;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.j1p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001XB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\u000eH\u0014¢\u0006\u0004\b$\u0010\u0010J7\u0010+\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020&H\u0014¢\u0006\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00102R\u0016\u0010<\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010@\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u001d\u0010F\u001a\u0004\u0018\u00010A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010RR\u0016\u0010W\u001a\u0004\u0018\u00010T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/oplus/aiunit/vision/hfl;", "snapshots", "", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;)Ljava/lang/String;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "", "B", "()F", "Landroid/view/View;", "v", "()Landroid/view/View;", TypedValues.AttributesType.S_TARGET, "Landroid/graphics/RectF;", "out", "", "w", "(Landroid/view/View;Landroid/graphics/RectF;)Z", "t", "u", CmcdData.STREAMING_FORMAT_SS, "C", "(Lcom/oplus/aiunit/vision/hfl;)Lcom/oplus/aiunit/vision/hfl;", "D", "x", "onAttachedToWindow", "changed", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "Lcom/heytap/health/watch/watchface/business/view/OStickerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/view/OStickerView;", "stickerView", "j", "Landroid/graphics/RectF;", "guideRect", "Landroid/graphics/Path;", "k", "Landroid/graphics/Path;", "guidePath", CmcdData.STREAM_TYPE_LIVE, "guideBounds", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "hasGuideRect", "n", "initialStickerRestored", "o", "restoringFromViewModel", "Lkotlinx/coroutines/CoroutineScope;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "getObserveScope", "()Lkotlinx/coroutines/CoroutineScope;", "observeScope", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel;", "q", "getStickerTabViewModel", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel;", "stickerTabViewModel", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "r", "getTemplateEditViewModel", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "templateEditViewModel", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "guidePaint", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n200#2:290\n1563#3:291\n1634#3,3:292\n*S KotlinDebug\n*F\n+ 1 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout\n*L\n49#1:290\n74#1:291\n74#1:292,3\n*E\n"})
/* loaded from: classes2.dex */
public final class StickerLayout extends FrameLayout {
    public static final int u = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OStickerView stickerView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final RectF guideRect;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Path guidePath;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final RectF guideBounds;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean hasGuideRect;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean initialStickerRestored;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean restoringFromViewModel;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy observeScope;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy stickerTabViewModel;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy templateEditViewModel;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Paint guidePaint;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$1", f = "StickerLayout.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$1$a */
        public static final class a<T> implements FlowCollector {
            public final /* synthetic */ StickerLayout i;

            public a(StickerLayout stickerLayout) {
                this.i = stickerLayout;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(StickerSnapshot stickerSnapshot, Continuation<? super Unit> continuation) {
                this.i.A();
                this.i.initialStickerRestored = true;
                this.i.stickerView.f(stickerSnapshot);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StickerLayout.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFilterNotNull = FlowKt.filterNotNull(StickerLayout.this.getStickerTabViewModel().x());
                a aVar = new a(StickerLayout.this);
                this.label = 1;
                if (flowFilterNotNull.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2", f = "StickerLayout.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nStickerLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout$onAttachedToWindow$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,289:1\n49#2:290\n51#2:294\n46#3:291\n51#3:293\n105#4:292\n*S KotlinDebug\n*F\n+ 1 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout$onAttachedToWindow$2\n*L\n112#1:290\n112#1:294\n112#1:291\n112#1:293\n112#1:292\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nStickerLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout$onAttachedToWindow$2$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n1563#2:290\n1634#2,3:291\n1563#2:294\n1634#2,3:295\n*S KotlinDebug\n*F\n+ 1 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout$onAttachedToWindow$2$3\n*L\n121#1:290\n121#1:291,3\n126#1:294\n126#1:295,3\n*E\n"})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2$a */
        public static final class a<T> implements FlowCollector {
            public final /* synthetic */ StickerLayout i;

            public a(StickerLayout stickerLayout) {
                this.i = stickerLayout;
            }

            public static final void c(StickerLayout stickerLayout, List list) {
                stickerLayout.A();
                stickerLayout.restoringFromViewModel = true;
                try {
                    OStickerView oStickerView = stickerLayout.stickerView;
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(stickerLayout.C((StickerSnapshot) it.next()));
                    }
                    oStickerView.B(arrayList);
                    Bitmap bitmapD = stickerLayout.stickerView.D();
                    if (bitmapD != null) {
                        List<StickerSnapshot> listI = stickerLayout.stickerView.i();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listI, 10));
                        Iterator<T> it2 = listI.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(stickerLayout.D((StickerSnapshot) it2.next()));
                        }
                        stickerLayout.getTemplateEditViewModel().j2(new TemplateStickerLayer(bitmapD, arrayList2));
                    }
                    stickerLayout.getTemplateEditViewModel().F1();
                    stickerLayout.restoringFromViewModel = false;
                } catch (Throwable th) {
                    stickerLayout.restoringFromViewModel = false;
                    throw th;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(final List<StickerSnapshot> list, Continuation<? super Unit> continuation) {
                if (this.i.initialStickerRestored || list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                this.i.initialStickerRestored = true;
                final StickerLayout stickerLayout = this.i;
                stickerLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.zel
                    @Override // java.lang.Runnable
                    public final void run() {
                        StickerLayout.AnonymousClass2.a.c(stickerLayout, list);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(StickerLayout stickerLayout, List list, List list2) {
            return Intrinsics.areEqual(stickerLayout.E(list), stickerLayout.E(list2));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StickerLayout.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final StateFlow<TemplateUiState> stateFlowG1 = StickerLayout.this.getTemplateEditViewModel().g1();
                Flow<List<? extends StickerSnapshot>> flow = new Flow<List<? extends StickerSnapshot>>() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2$invokeSuspend$$inlined$map$1

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 StickerLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerLayout$onAttachedToWindow$2\n*L\n1#1,49:1\n50#2:50\n112#3:51\n*E\n"})
                    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2$invokeSuspend$$inlined$map$1$2", f = "StickerLayout.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerLayout$onAttachedToWindow$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.i = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.i;
                                TemplateStickerLayer sticker = ((TemplateUiState) obj).getSticker();
                                List<StickerSnapshot> listB = sticker != null ? sticker.b() : null;
                                if (listB == null) {
                                    listB = CollectionsKt.emptyList();
                                }
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(listB, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super List<? extends StickerSnapshot>> flowCollector, Continuation continuation) {
                        Object objCollect = stateFlowG1.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final StickerLayout stickerLayout = StickerLayout.this;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flow, new Function2() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Boolean.valueOf(StickerLayout.AnonymousClass2.invokeSuspend$lambda$1(stickerLayout, (List) obj2, (List) obj3));
                    }
                });
                a aVar = new a(StickerLayout.this);
                this.label = 1;
                if (flowDistinctUntilChanged.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public StickerLayout(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final CharSequence F(StickerSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        return snapshot.getId() + Consistents.CONTACT_DOS + snapshot.getPath() + Consistents.CONTACT_DOS + snapshot.getScale() + Consistents.CONTACT_DOS + snapshot.getRotation() + Consistents.CONTACT_DOS + snapshot.getCenterX() + Consistents.CONTACT_DOS + snapshot.getCenterY();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final StickerTabViewModel G(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        return (StickerTabViewModel) new ViewModelProvider((ViewModelStoreOwner) context).get(StickerTabViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final TemplateEditViewModel H(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        return (TemplateEditViewModel) new ViewModelProvider((ViewModelStoreOwner) context).get(TemplateEditViewModel.class);
    }

    public static void g(StickerLayout stickerLayout) {
        stickerLayout.A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Proto.DeviceInfo getDeviceInfo() {
        TemplateEditPresenter templateEditPresenter;
        Context context = getContext();
        TemplateEditActivity templateEditActivity = context instanceof TemplateEditActivity ? (TemplateEditActivity) context : null;
        if (templateEditActivity == null || (templateEditPresenter = (TemplateEditPresenter) templateEditActivity.pa()) == null) {
            return null;
        }
        return templateEditPresenter.s();
    }

    private final CoroutineScope getObserveScope() {
        return (CoroutineScope) this.observeScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StickerTabViewModel getStickerTabViewModel() {
        return (StickerTabViewModel) this.stickerTabViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemplateEditViewModel getTemplateEditViewModel() {
        return (TemplateEditViewModel) this.templateEditViewModel.getValue();
    }

    public static final Unit h(final StickerLayout stickerLayout, OStickerView.d dVar) {
        stickerLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.yel
            @Override // java.lang.Runnable
            public final void run() {
                StickerLayout.g(this.i);
            }
        });
        if (stickerLayout.restoringFromViewModel) {
            return Unit.INSTANCE;
        }
        List<StickerSnapshot> listI = stickerLayout.stickerView.i();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listI, 10));
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(stickerLayout.D((StickerSnapshot) it.next()));
        }
        if (dVar == null) {
            Bitmap bitmapD = stickerLayout.stickerView.D();
            if (bitmapD != null) {
                stickerLayout.getTemplateEditViewModel().j2(new TemplateStickerLayer(bitmapD, arrayList));
            } else {
                stickerLayout.getTemplateEditViewModel().j2(null);
            }
        } else {
            Bitmap bitmapE = stickerLayout.stickerView.E();
            if (bitmapE != null) {
                stickerLayout.getTemplateEditViewModel().j2(new TemplateStickerLayer(bitmapE, arrayList));
            } else {
                stickerLayout.getTemplateEditViewModel().j2(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final LifecycleCoroutineScope y(Context context) {
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        if (appCompatActivity != null) {
            return LifecycleOwnerKt.getLifecycleScope(appCompatActivity);
        }
        return null;
    }

    public static final void z(StickerLayout stickerLayout) {
        stickerLayout.A();
    }

    public final void A() {
        if (this.stickerView.getBoundaryPath() == null) {
            View viewV = v();
            boolean z = viewV != null && w(viewV, this.guideRect);
            this.hasGuideRect = z;
            if (z) {
                float fB = B();
                this.guidePath.reset();
                this.guidePath.addRoundRect(this.guideRect, fB, fB, Path.Direction.CW);
                this.stickerView.setBoundaryPath(this.guidePath);
                s();
            }
        }
    }

    public final float B() {
        j1p j1pVar = j1p.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PlayerPresentationShapeSpec playerPresentationShapeSpecC = j1pVar.c(context, getDeviceInfo(), this.guideRect.width());
        return playerPresentationShapeSpecC.getShape() == PlayerPresentationShape.CIRCLE ? Math.min(this.guideRect.width(), this.guideRect.height()) / 2.0f : playerPresentationShapeSpecC.getCornerRadiusPx();
    }

    public final StickerSnapshot C(StickerSnapshot s) {
        return (s.getCenterX() == -1.0f && s.getCenterY() == -1.0f) ? s : StickerSnapshot.b(s, null, null, null, 0.0f, 0.0f, s.getCenterX() * t(), s.getCenterY() * u(), 31, null);
    }

    public final StickerSnapshot D(StickerSnapshot s) {
        return StickerSnapshot.b(s, null, null, null, 0.0f, 0.0f, s.getCenterX() / t(), s.getCenterY() / u(), 31, null);
    }

    public final String E(List<StickerSnapshot> snapshots) {
        return CollectionsKt.joinToString$default(snapshots, "|", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.sel
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StickerLayout.F((StickerSnapshot) obj);
            }
        }, 30, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        CoroutineScope observeScope = getObserveScope();
        if (observeScope != null) {
            BuildersKt__Builders_commonKt.launch$default(observeScope, null, null, new AnonymousClass1(null), 3, null);
        }
        CoroutineScope observeScope2 = getObserveScope();
        if (observeScope2 != null) {
            BuildersKt__Builders_commonKt.launch$default(observeScope2, null, null, new AnonymousClass2(null), 3, null);
        }
        post(new Runnable() { // from class: com.oplus.aiunit.vision.tel
            @Override // java.lang.Runnable
            public final void run() {
                StickerLayout.z(this.i);
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            A();
        }
    }

    public final void s() {
        float fT = t();
        if (fT <= 0.0f) {
            return;
        }
        OStickerView oStickerView = this.stickerView;
        oStickerView.setConfig(OStickerView.Config.b(oStickerView.getConfig(), 0.0f, 0.0f, fT * 90.0f, 0.0f, 0.0f, 0.0f, 59, null));
    }

    public final float t() {
        int screenWidth;
        Path boundaryPath = this.stickerView.getBoundaryPath();
        if (boundaryPath == null) {
            return 1.0f;
        }
        boundaryPath.computeBounds(this.guideBounds, true);
        Proto.DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo == null || (screenWidth = deviceInfo.getScreenWidth()) <= 0 || this.guideBounds.width() <= 0.0f) {
            return 1.0f;
        }
        return this.guideBounds.width() / screenWidth;
    }

    public final float u() {
        int screenHeight;
        Path boundaryPath = this.stickerView.getBoundaryPath();
        if (boundaryPath == null) {
            return 1.0f;
        }
        boundaryPath.computeBounds(this.guideBounds, true);
        Proto.DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo == null || (screenHeight = deviceInfo.getScreenHeight()) <= 0 || this.guideBounds.height() <= 0.0f) {
            return 1.0f;
        }
        return this.guideBounds.height() / screenHeight;
    }

    public final View v() {
        ViewPager2 viewPager2;
        View view;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (viewPager2 = (ViewPager2) activity.findViewById(R$id.vp_preview)) != null) {
            View childAt = viewPager2.getChildAt(0);
            RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
            if (recyclerView == null) {
                return null;
            }
            if (recyclerView.getChildCount() != 0 && recyclerView.getWidth() != 0) {
                float width = recyclerView.getWidth() / 2.0f;
                int childCount = recyclerView.getChildCount();
                float f = Float.MAX_VALUE;
                View view2 = null;
                for (int i = 0; i < childCount; i++) {
                    View childAt2 = recyclerView.getChildAt(i);
                    float fAbs = Math.abs(((childAt2.getLeft() + childAt2.getRight()) / 2.0f) - width);
                    if (fAbs < f) {
                        view2 = childAt2;
                        f = fAbs;
                    }
                }
                if (view2 != null) {
                    return view2.findViewById(R$id.iv_template_preview);
                }
                return null;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(viewPager2.getCurrentItem());
            if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                return view.findViewById(R$id.iv_template_preview);
            }
        }
        return null;
    }

    public final boolean w(View target, RectF out) {
        int i;
        int i2;
        if (getWidth() != 0 && getHeight() != 0 && target.getWidth() != 0 && target.getHeight() != 0) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            target.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            if (target instanceof WfPreviewImageView) {
                WfPreviewImageView wfPreviewImageView = (WfPreviewImageView) target;
                a.C0424a c0424aK = wfPreviewImageView.k(RangesKt.coerceAtLeast(wfPreviewImageView.getWidth(), 1));
                i = c0424aK.c;
                i2 = c0424aK.d;
            } else {
                int width = target.getWidth();
                int height = target.getHeight();
                i = width;
                i2 = height;
            }
            if (i > 0 && i2 > 0) {
                float f = iArr[0] - iArr2[0];
                float f2 = iArr[1] - iArr2[1];
                out.set(f, f2, i + f, i2 + f2);
                return true;
            }
        }
        return false;
    }

    public final void x() {
        this.stickerView.r();
    }

    public /* synthetic */ StickerLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickerLayout(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.guideRect = new RectF();
        this.guidePath = new Path();
        this.guideBounds = new RectF();
        this.observeScope = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uel
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StickerLayout.y(context);
            }
        });
        this.stickerTabViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vel
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StickerLayout.G(context);
            }
        });
        this.templateEditViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wel
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StickerLayout.H(context);
            }
        });
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(getResources().getDisplayMetrics().density * 2.0f);
        this.guidePaint = paint;
        setWillNotDraw(false);
        OStickerView oStickerView = new OStickerView(context, null, 0, 6, null);
        addView(oStickerView, -1, -1);
        this.stickerView = oStickerView;
        oStickerView.setOnStickerFocusChanged(new Function1() { // from class: com.oplus.aiunit.vision.xel
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StickerLayout.h(this.i, (OStickerView.d) obj);
            }
        });
    }
}
