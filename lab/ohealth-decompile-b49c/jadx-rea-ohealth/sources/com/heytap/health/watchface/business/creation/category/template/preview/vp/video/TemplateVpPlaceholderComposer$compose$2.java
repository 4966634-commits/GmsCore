package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.heytap.health.video.api.PreviewComposeBand;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer;
import com.oplus.aiunit.vision.ChromeDecision;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.TaggedOverlayExportLayer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.km5;
import com.oplus.aiunit.vision.myd;
import com.oplus.aiunit.vision.pyd;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.vyd;
import com.oplus.aiunit.vision.yin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer$compose$2", f = "TemplateVpPlaceholderComposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateVpPlaceholderComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$compose$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,250:1\n1#2:251\n1869#3,2:252\n1869#3,2:254\n1869#3,2:256\n1869#3,2:258\n*S KotlinDebug\n*F\n+ 1 TemplateVpPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$compose$2\n*L\n110#1:252,2\n133#1:254,2\n138#1:256,2\n141#1:258,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPlaceholderComposer$compose$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateVpPlaceholderComposer.b>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $hostHeight;
    final /* synthetic */ int $hostWidth;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPlaceholderComposer$compose$2(TemplatePreviewFrame templatePreviewFrame, int i, int i2, Context context, Continuation<? super TemplateVpPlaceholderComposer$compose$2> continuation) {
        super(2, continuation);
        this.$frame = templatePreviewFrame;
        this.$hostWidth = i;
        this.$hostHeight = i2;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable invokeSuspend$lambda$7(TemplateVpPlaceholderComposer.a aVar) {
        return Integer.valueOf(aVar.getLayerZ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable invokeSuspend$lambda$8(TemplateVpPlaceholderComposer.a aVar) {
        return Integer.valueOf(aVar.getOrder());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPlaceholderComposer$compose$2(this.$frame, this.$hostWidth, this.$hostHeight, this.$context, continuation);
    }

    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0329: IF  (r16 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:130:0x0339, block:B:123:0x0329 */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0146 A[Catch: all -> 0x00ca, CancellationException -> 0x00cd, TryCatch #6 {CancellationException -> 0x00cd, all -> 0x00ca, blocks: (B:24:0x00ac, B:26:0x00be, B:28:0x00c4, B:34:0x00d1, B:36:0x00f1, B:38:0x00f7, B:43:0x0104, B:45:0x0136, B:46:0x0140, B:48:0x0146, B:50:0x0154, B:54:0x015f, B:56:0x01b1, B:57:0x01dd, B:59:0x01e3, B:60:0x020f, B:61:0x0232, B:63:0x0238, B:64:0x024a, B:65:0x024e, B:67:0x0254, B:69:0x0260, B:71:0x026a, B:72:0x0272, B:74:0x027d), top: B:145:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e3 A[Catch: all -> 0x00ca, CancellationException -> 0x00cd, LOOP:1: B:57:0x01dd->B:59:0x01e3, LOOP_END, TryCatch #6 {CancellationException -> 0x00cd, all -> 0x00ca, blocks: (B:24:0x00ac, B:26:0x00be, B:28:0x00c4, B:34:0x00d1, B:36:0x00f1, B:38:0x00f7, B:43:0x0104, B:45:0x0136, B:46:0x0140, B:48:0x0146, B:50:0x0154, B:54:0x015f, B:56:0x01b1, B:57:0x01dd, B:59:0x01e3, B:60:0x020f, B:61:0x0232, B:63:0x0238, B:64:0x024a, B:65:0x024e, B:67:0x0254, B:69:0x0260, B:71:0x026a, B:72:0x0272, B:74:0x027d), top: B:145:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0238 A[Catch: all -> 0x00ca, CancellationException -> 0x00cd, LOOP:2: B:61:0x0232->B:63:0x0238, LOOP_END, TryCatch #6 {CancellationException -> 0x00cd, all -> 0x00ca, blocks: (B:24:0x00ac, B:26:0x00be, B:28:0x00c4, B:34:0x00d1, B:36:0x00f1, B:38:0x00f7, B:43:0x0104, B:45:0x0136, B:46:0x0140, B:48:0x0146, B:50:0x0154, B:54:0x015f, B:56:0x01b1, B:57:0x01dd, B:59:0x01e3, B:60:0x020f, B:61:0x0232, B:63:0x0238, B:64:0x024a, B:65:0x024e, B:67:0x0254, B:69:0x0260, B:71:0x026a, B:72:0x0272, B:74:0x027d), top: B:145:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0254 A[Catch: all -> 0x00ca, CancellationException -> 0x00cd, TryCatch #6 {CancellationException -> 0x00cd, all -> 0x00ca, blocks: (B:24:0x00ac, B:26:0x00be, B:28:0x00c4, B:34:0x00d1, B:36:0x00f1, B:38:0x00f7, B:43:0x0104, B:45:0x0136, B:46:0x0140, B:48:0x0146, B:50:0x0154, B:54:0x015f, B:56:0x01b1, B:57:0x01dd, B:59:0x01e3, B:60:0x020f, B:61:0x0232, B:63:0x0238, B:64:0x024a, B:65:0x024e, B:67:0x0254, B:69:0x0260, B:71:0x026a, B:72:0x0272, B:74:0x027d), top: B:145:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x027d A[Catch: all -> 0x00ca, CancellationException -> 0x00cd, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x00cd, all -> 0x00ca, blocks: (B:24:0x00ac, B:26:0x00be, B:28:0x00c4, B:34:0x00d1, B:36:0x00f1, B:38:0x00f7, B:43:0x0104, B:45:0x0136, B:46:0x0140, B:48:0x0146, B:50:0x0154, B:54:0x015f, B:56:0x01b1, B:57:0x01dd, B:59:0x01e3, B:60:0x020f, B:61:0x0232, B:63:0x0238, B:64:0x024a, B:65:0x024e, B:67:0x0254, B:69:0x0260, B:71:0x026a, B:72:0x0272, B:74:0x027d), top: B:145:0x00ac }] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.graphics.Bitmap, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapK;
        Canvas canvas;
        Paint paint;
        PackLayerAssignment packLayerAssignmentC;
        char c;
        Iterator<T> it;
        boolean z;
        int i;
        TemplateImageItem templateImageItemA;
        boolean z2 = false;
        int i2 = 2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ?? I = TemplateVpPlaceholderComposer.a.i(this.$frame, this.$hostWidth, this.$hostHeight);
        try {
            if (I != 0) {
                return new TemplateVpPlaceholderComposer.b.Failure(I, null, 2, null);
            }
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(this.$hostWidth, this.$hostHeight, Bitmap.Config.ARGB_8888);
                try {
                    canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
                    paint = new Paint(3);
                    packLayerAssignmentC = myd.a.c(this.$frame);
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    bitmapK = null;
                }
            } catch (CancellationException e2) {
                throw e2;
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap = null;
                bitmapK = null;
            }
            if (packLayerAssignmentC == null) {
                TemplateVpPlaceholderComposer.b.Failure failure = new TemplateVpPlaceholderComposer.b.Failure("placeholder assignment missing page=" + this.$frame.getPageId(), null, 2, null);
                bitmapCreateBitmap.recycle();
                return failure;
            }
            TemplateSlotPreviewPipeline templateSlotPreviewPipeline = TemplateSlotPreviewPipeline.a;
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) this.$frame.e());
            bitmapK = templateSlotPreviewPipeline.k((templateImageItem == null || this.$frame.getIsMultiImage()) ? null : templateImageItem, this.$frame.getScreenWidth(), this.$frame.getScreenHeight(), true, this.$frame.getIsMultiImage(), this.$frame.d());
            try {
                pyd pydVar = pyd.a;
                OverlayScene overlayScene = OverlayScene.PREVIEW_COVER;
                TemplatePreviewFrame templatePreviewFrame = this.$frame;
                TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e());
                OverlayBuildContext overlayBuildContextE = pydVar.e(overlayScene, templatePreviewFrame, packLayerAssignmentC, (templateImageItem2 == null || (templateImageItemA = rtm.a(templateImageItem2)) == null) ? null : templateImageItemA.getBorder(), bitmapK);
                vyd vydVarC = pydVar.c(overlayBuildContextE, this.$hostWidth, this.$hostHeight);
                ArrayList arrayList = new ArrayList();
                Ref.IntRef intRef = new Ref.IntRef();
                ChromeDecision chromeDecisionH0 = jym.a.H0(PackLayerComponentId.BIZ_SHADE_BG, overlayBuildContextE);
                if (bitmapK == null) {
                    c = 1;
                    it = vydVarC.f().iterator();
                    while (it.hasNext()) {
                        yin layer = ((TaggedOverlayExportLayer) it.next()).getLayer();
                        yin.Rasterized rasterized = layer instanceof yin.Rasterized ? (yin.Rasterized) layer : null;
                        if (rasterized == null) {
                            z = z2;
                            i = i2;
                        } else {
                            PreviewComposeBand previewComposeBandA = km5.a.a(rasterized.getLayerZ());
                            int layerZ = rasterized.getLayerZ();
                            int i3 = intRef.element;
                            intRef.element = i3 + 1;
                            z = z2;
                            i = i2;
                            arrayList.add(new TemplateVpPlaceholderComposer.a(previewComposeBandA, layerZ, i3, rasterized.getBitmap(), new Rect(rasterized.getChildLeftPx(), rasterized.getChildTopPx(), rasterized.getChildLeftPx() + rasterized.getChildWidthPx(), rasterized.getChildTopPx() + rasterized.getChildHeightPx()), false));
                        }
                        z2 = z;
                        i2 = i;
                    }
                    boolean z3 = z2;
                    int i4 = i2;
                    List<Pair> listE = k1n.e(k1n.a, this.$frame, this.$hostWidth, this.$hostHeight, this.$context, false, null, false, 112, null);
                    Context context = this.$context;
                    for (Pair pair : listE) {
                        Context context2 = context;
                        ArrayList arrayList2 = arrayList;
                        intRef.element = TemplateVpPlaceholderComposer.a.d(arrayList2, context2, (TemplateImageItem) pair.component1(), (dzd) pair.component2(), intRef.element);
                        arrayList = arrayList2;
                        context = context2;
                    }
                    ArrayList<TemplateVpPlaceholderComposer.a> arrayList3 = arrayList;
                    Function1 function1 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((TemplateVpPlaceholderComposer.a) obj2).getBand();
                        }
                    };
                    Function1 function12 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateVpPlaceholderComposer$compose$2.invokeSuspend$lambda$7((TemplateVpPlaceholderComposer.a) obj2);
                        }
                    };
                    Function1 function13 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateVpPlaceholderComposer$compose$2.invokeSuspend$lambda$8((TemplateVpPlaceholderComposer.a) obj2);
                        }
                    };
                    Function1[] function1Arr = new Function1[3];
                    function1Arr[z3 ? 1 : 0] = function1;
                    function1Arr[c] = function12;
                    function1Arr[i4] = function13;
                    CollectionsKt.sortWith(arrayList3, ComparisonsKt.compareBy(function1Arr));
                    for (TemplateVpPlaceholderComposer.a aVar : arrayList3) {
                        canvas.drawBitmap(aVar.getBitmap(), (Rect) null, aVar.getDest(), paint);
                    }
                    for (TemplateVpPlaceholderComposer.a aVar2 : arrayList3) {
                        if (aVar2.getRecycle() && !aVar2.getBitmap().isRecycled()) {
                            aVar2.getBitmap().recycle();
                        }
                    }
                    TemplateVpPlaceholderComposer.a.h(vydVarC.e());
                    if (bitmapCreateBitmap != null) {
                        TemplateVpPlaceholderComposer.b.Failure failure2 = new TemplateVpPlaceholderComposer.b.Failure("placeholder output missing page=" + this.$frame.getPageId(), null, i4, null);
                        if (bitmapK != null) {
                            if (bitmapK.isRecycled()) {
                                bitmapK = null;
                            }
                            if (bitmapK != null) {
                                bitmapK.recycle();
                            }
                        }
                        if (bitmapCreateBitmap != null) {
                            bitmap2 = bitmapCreateBitmap.isRecycled() ? null : bitmapCreateBitmap;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        return failure2;
                    }
                    try {
                        TemplateVpPlaceholderComposer.b.Success success = new TemplateVpPlaceholderComposer.b.Success(bitmapCreateBitmap);
                        if (bitmapK != null) {
                            bitmap2 = bitmapK.isRecycled() ? null : bitmapK;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        return success;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Throwable th3) {
                        th = th3;
                        bitmapCreateBitmap = null;
                    }
                } else {
                    Bitmap bitmap3 = (bitmapK.isRecycled() || !chromeDecisionH0.getPresent()) ? null : bitmapK;
                    if (bitmap3 != null) {
                        int i5 = this.$hostWidth;
                        int i6 = this.$hostHeight;
                        c = 1;
                        PreviewComposeBand previewComposeBandA2 = km5.a.a(chromeDecisionH0.getLayerZ());
                        int layerZ2 = chromeDecisionH0.getLayerZ();
                        int i7 = intRef.element;
                        intRef.element = i7 + 1;
                        arrayList.add(new TemplateVpPlaceholderComposer.a(previewComposeBandA2, layerZ2, i7, bitmap3, new Rect(0, 0, i5, i6), false));
                    }
                    it = vydVarC.f().iterator();
                    while (it.hasNext()) {
                    }
                    boolean z32 = z2;
                    int i42 = i2;
                    List<Pair> listE2 = k1n.e(k1n.a, this.$frame, this.$hostWidth, this.$hostHeight, this.$context, false, null, false, 112, null);
                    Context context3 = this.$context;
                    while (r0.hasNext()) {
                    }
                    ArrayList<TemplateVpPlaceholderComposer.a> arrayList32 = arrayList;
                    Function1 function14 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((TemplateVpPlaceholderComposer.a) obj2).getBand();
                        }
                    };
                    Function1 function122 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateVpPlaceholderComposer$compose$2.invokeSuspend$lambda$7((TemplateVpPlaceholderComposer.a) obj2);
                        }
                    };
                    Function1 function132 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateVpPlaceholderComposer$compose$2.invokeSuspend$lambda$8((TemplateVpPlaceholderComposer.a) obj2);
                        }
                    };
                    Function1[] function1Arr2 = new Function1[3];
                    function1Arr2[z32 ? 1 : 0] = function14;
                    function1Arr2[c] = function122;
                    function1Arr2[i42] = function132;
                    CollectionsKt.sortWith(arrayList32, ComparisonsKt.compareBy(function1Arr2));
                    while (r0.hasNext()) {
                    }
                    while (r0.hasNext()) {
                    }
                    TemplateVpPlaceholderComposer.a.h(vydVarC.e());
                    if (bitmapCreateBitmap != null) {
                    }
                }
            } catch (CancellationException e4) {
                throw e4;
            } catch (Throwable th4) {
                th = th4;
            }
            TemplateVpPlaceholderComposer.b.Failure failure3 = new TemplateVpPlaceholderComposer.b.Failure("placeholder compose failed page=" + this.$frame.getPageId() + ": " + th.getMessage(), th);
            if (bitmapK != null) {
                if (bitmapK.isRecycled()) {
                    bitmapK = null;
                }
                if (bitmapK != null) {
                    bitmapK.recycle();
                }
            }
            if (bitmapCreateBitmap != null) {
                bitmap2 = bitmapCreateBitmap.isRecycled() ? null : bitmapCreateBitmap;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
            }
            return failure3;
        } catch (Throwable th5) {
            if (bitmap != null) {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
            if (I != 0) {
                bitmap2 = I.isRecycled() ? null : I;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
            }
            throw th5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateVpPlaceholderComposer.b> continuation) {
        return ((TemplateVpPlaceholderComposer$compose$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
