package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.SubjectDetectDataSource;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.a;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.b;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.FaceQuadrant;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.chj;
import com.oplus.aiunit.vision.r80;
import com.oplus.aiunit.vision.s80;
import com.oplus.aiunit.vision.xd7;
import com.oplus.aiunit.vision.yr6;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u0012B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013JQ\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00107¨\u00069"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutEngine;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource;", "subjectDetectDataSource", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "containerWidth", "containerHeight", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Landroid/graphics/RectF;", "timeRect", "Lcom/oplus/aiunit/vision/phj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;FFLcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c;Lcom/oplus/aiunit/vision/v9b;Landroid/graphics/RectF;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "blankTimeSide", "", "hasBgMask", "maskMappedRect", "validTimeRect", "Lkotlin/Pair;", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;FFZLandroid/graphics/RectF;Landroid/graphics/RectF;)Lkotlin/Pair;", "c", "(Landroid/graphics/RectF;FF)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "Landroid/graphics/Rect;", "face", TtmlNode.TAG_BODY, "f", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;", "rect", "d", "(Landroid/graphics/RectF;)Z", "e", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a;", "analyzePersonBlankLayoutUseCase", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/b;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/b;", "computeLayoutRectUseCase", "Lcom/oplus/aiunit/vision/r80;", "Lcom/oplus/aiunit/vision/r80;", "alignFaceToTargetUseCase", "Lcom/oplus/aiunit/vision/s80;", "Lcom/oplus/aiunit/vision/s80;", "alignSubjectToAreaUseCase", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSmartLayoutEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartLayoutEngine.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,249:1\n1#2:250\n1788#3,4:251\n295#3,2:255\n295#3,2:257\n*S KotlinDebug\n*F\n+ 1 SmartLayoutEngine.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutEngine\n*L\n69#1:251,4\n71#1:255,2\n125#1:257,2\n*E\n"})
/* loaded from: classes2.dex */
public final class SmartLayoutEngine {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SubjectDetectDataSource subjectDetectDataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final a analyzePersonBlankLayoutUseCase;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.b computeLayoutRectUseCase;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final r80 alignFaceToTargetUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final s80 alignSubjectToAreaUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeSide.values().length];
            try {
                iArr[TimeSide.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeSide.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeSide.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeSide.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SmartLayoutEngine(@NotNull SubjectDetectDataSource subjectDetectDataSource) {
        Intrinsics.checkNotNullParameter(subjectDetectDataSource, "subjectDetectDataSource");
        this.subjectDetectDataSource = subjectDetectDataSource;
        this.analyzePersonBlankLayoutUseCase = new a();
        this.computeLayoutRectUseCase = new com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.b();
        this.alignFaceToTargetUseCase = new r80();
        this.alignSubjectToAreaUseCase = new s80();
    }

    public static /* synthetic */ Object b(SmartLayoutEngine smartLayoutEngine, Bitmap bitmap, float f, float f2, SmartLayoutConfig smartLayoutConfig, MaskOpaqueBounds maskOpaqueBounds, RectF rectF, Continuation continuation, int i, Object obj) {
        RectF rectF2;
        SmartLayoutEngine smartLayoutEngine2;
        Bitmap bitmap2;
        float f3;
        float f4;
        Continuation continuation2;
        if ((i & 8) != 0) {
            smartLayoutConfig = SmartLayoutConfig.INSTANCE.a();
        }
        SmartLayoutConfig smartLayoutConfig2 = smartLayoutConfig;
        MaskOpaqueBounds maskOpaqueBounds2 = (i & 16) != 0 ? null : maskOpaqueBounds;
        if ((i & 32) != 0) {
            rectF2 = null;
            bitmap2 = bitmap;
            f3 = f;
            f4 = f2;
            continuation2 = continuation;
            smartLayoutEngine2 = smartLayoutEngine;
        } else {
            rectF2 = rectF;
            smartLayoutEngine2 = smartLayoutEngine;
            bitmap2 = bitmap;
            f3 = f;
            f4 = f2;
            continuation2 = continuation;
        }
        return smartLayoutEngine2.a(bitmap2, f3, f4, smartLayoutConfig2, maskOpaqueBounds2, rectF2, continuation2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01dc  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull Bitmap bitmap, float f, float f2, @NotNull SmartLayoutConfig smartLayoutConfig, @Nullable MaskOpaqueBounds maskOpaqueBounds, @Nullable RectF rectF, @NotNull Continuation<? super SmartTransform> continuation) {
        SmartLayoutEngine$compute$1 smartLayoutEngine$compute$1;
        RectF rectF2;
        int width;
        int height;
        int i;
        RectF rectF3;
        Rect rectJ;
        String str;
        MaskOpaqueBounds maskOpaqueBounds2;
        a.PersonBlankLayoutResult personBlankLayoutResult;
        SubjectDetectDataSource.Result result;
        int i2;
        Rect contourBounds;
        int i3;
        Rect rect;
        RectF rectFC;
        String strComponent2;
        String str2;
        Rect rect2;
        Rect rect3;
        SubjectDetectDataSource.Result result2;
        int i4;
        int i5;
        Pair pair;
        boolean z;
        b.LayoutArea layoutArea;
        RectF rectF4;
        int i6;
        Rect rect4;
        String str3;
        Rect rect5;
        SmartTransform smartTransformB;
        TimeSide timeSide;
        Rect rect6;
        List<Pair<Rect, Rect>> listC;
        Object next;
        List<Pair<Rect, Rect>> listC2;
        Object next2;
        List<Pair<Rect, Rect>> listC3;
        float f3 = f;
        float f4 = f2;
        if (continuation instanceof SmartLayoutEngine$compute$1) {
            smartLayoutEngine$compute$1 = (SmartLayoutEngine$compute$1) continuation;
            int i7 = smartLayoutEngine$compute$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                smartLayoutEngine$compute$1.label = i7 - Integer.MIN_VALUE;
            } else {
                smartLayoutEngine$compute$1 = new SmartLayoutEngine$compute$1(this, continuation);
            }
        }
        Object objE = smartLayoutEngine$compute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = smartLayoutEngine$compute$1.label;
        if (i8 == 0) {
            rectF2 = null;
            ResultKt.throwOnFailure(objE);
            yr6 yr6Var = yr6.a;
            yr6Var.d("smartSLE", "compute begin input=" + yr6Var.a(bitmap) + " container=" + ((int) f3) + "x" + ((int) f4) + " hasBgMask=" + (maskOpaqueBounds != null));
            if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                yr6Var.c("smartSLE", "compute invalid bitmap");
                return null;
            }
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            i = maskOpaqueBounds != null ? 1 : 0;
            rectF3 = (rectF == null || !e(rectF)) ? null : rectF;
            int i9 = (i == 0 && rectF3 == null) ? 1 : 0;
            a.PersonBlankLayoutResult personBlankLayoutResultG = i9 != 0 ? this.analyzePersonBlankLayoutUseCase.g(bitmap) : null;
            rectJ = (personBlankLayoutResultG == null || (contourBounds = personBlankLayoutResultG.getContourBounds()) == null) ? this.analyzePersonBlankLayoutUseCase.j(bitmap) : contourBounds;
            if (rectJ == null || rectJ.width() <= 0 || rectJ.height() <= 0) {
                yr6Var.c("smartSLE", "compute no contourBounds from cutout");
                return null;
            }
            if (i == 0) {
                str = "x";
                a.PersonBlankLayoutResult personBlankLayoutResult2 = personBlankLayoutResultG;
                maskOpaqueBounds2 = maskOpaqueBounds;
                personBlankLayoutResult = personBlankLayoutResult2;
                result = null;
                if (result != null || (listC3 = result.c()) == null) {
                    i3 = 0;
                } else {
                    List<Pair<Rect, Rect>> list = listC3;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        i3 = 0;
                        while (it.hasNext()) {
                            if (((Pair) it.next()).getFirst() != null && (i3 = i3 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                if (i3 == 1 || result == null || (listC2 = result.c()) == null) {
                    rect = rectF2;
                } else {
                    Iterator<T> it2 = listC2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = rectF2;
                            break;
                        }
                        next2 = it2.next();
                        if (((Pair) next2).getFirst() != null) {
                            break;
                        }
                    }
                    Pair pair2 = (Pair) next2;
                    if (pair2 != null) {
                        rect = (Rect) pair2.getFirst();
                    }
                }
                if (maskOpaqueBounds2 != null || (rectFC = chj.c(maskOpaqueBounds2, f3, f4)) == null || !d(rectFC)) {
                    rectFC = rectF2;
                }
                float f5 = f3;
                float f6 = f4;
                RectF rectF5 = rectFC;
                Pair<TimeSide, String> pairH = h(personBlankLayoutResult == null ? personBlankLayoutResult.getTimeSide() : rectF2, f5, f6, i == 0, rectF5, rectF3);
                TimeSide timeSideComponent1 = pairH.component1();
                strComponent2 = pairH.component2();
                if (i != 0 || rectF5 == null) {
                    str2 = strComponent2;
                    rect2 = rect;
                    rect3 = rectJ;
                    result2 = result;
                    i4 = i3;
                    i5 = i;
                    if (i5 == 0) {
                        yr6.a.f("smartSLE", "displayArea bgMask mapped invalid, fallback grid timeSide=" + timeSideComponent1);
                        pair = TuplesKt.to(this.computeLayoutRectUseCase.a(timeSideComponent1, f5, f6), "GRID_FALLBACK");
                    } else {
                        yr6.a.d("smartSLE", "displayArea decided by=grid timeSide=" + timeSideComponent1);
                        pair = TuplesKt.to(this.computeLayoutRectUseCase.a(timeSideComponent1, f5, f6), "GRID");
                    }
                } else {
                    yr6 yr6Var2 = yr6.a;
                    result2 = result;
                    float f7 = rectF5.left;
                    i5 = i;
                    float f8 = rectF5.top;
                    str2 = strComponent2;
                    float f9 = rectF5.right;
                    rect3 = rectJ;
                    float f10 = rectF5.bottom;
                    rect2 = rect;
                    StringBuilder sb = new StringBuilder();
                    i4 = i3;
                    sb.append("displayArea decided by=bgMask rect=(");
                    sb.append(f7);
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append(f8);
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append(f9);
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append(f10);
                    sb.append(")");
                    yr6Var2.d("smartSLE", sb.toString());
                    pair = TuplesKt.to(new b.LayoutArea(rectF5), "BG_MASK");
                }
                b.LayoutArea layoutArea2 = (b.LayoutArea) pair.component1();
                String str4 = (String) pair.component2();
                RectF areaRect = layoutArea2.getAreaRect();
                RectF rectF6 = rectF5 != null ? new RectF(0.0f, 0.0f, f5, f6) : rectF5;
                z = i5 != 0 && ((float) width) / ((float) height) == f5 / f6;
                if (z) {
                    if (i5 != 0) {
                        i6 = i4;
                        if (i6 != 1 || rect2 == null) {
                            layoutArea = layoutArea2;
                            rectF4 = areaRect;
                        } else {
                            if (result2 == null || (listC = result2.c()) == null) {
                                layoutArea = layoutArea2;
                                rect4 = rect2;
                            } else {
                                Iterator<T> it3 = listC.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        layoutArea = layoutArea2;
                                        rect4 = rect2;
                                        next = rectF2;
                                        break;
                                    }
                                    next = it3.next();
                                    layoutArea = layoutArea2;
                                    rect4 = rect2;
                                    if (Intrinsics.areEqual(((Pair) next).getFirst(), rect4)) {
                                        break;
                                    }
                                    rect2 = rect4;
                                    layoutArea2 = layoutArea;
                                }
                                Pair pair3 = (Pair) next;
                                if (pair3 != null) {
                                    rect6 = (Rect) pair3.getSecond();
                                }
                                Rect rectF7 = f(rect4, rect6);
                                rectF7.intersect(new Rect(0, 0, width, height));
                                yr6.a.d("smartSLE", "align strategy=face faceCount=1 primaryFace=" + rect4);
                                smartTransformB = this.alignFaceToTargetUseCase.b(width, height, timeSideComponent1, areaRect, rect4, rectF7, rectF6);
                                timeSide = timeSideComponent1;
                                rect5 = rect3;
                            }
                            rect6 = rectF2;
                            Rect rectF72 = f(rect4, rect6);
                            rectF72.intersect(new Rect(0, 0, width, height));
                            yr6.a.d("smartSLE", "align strategy=face faceCount=1 primaryFace=" + rect4);
                            smartTransformB = this.alignFaceToTargetUseCase.b(width, height, timeSideComponent1, areaRect, rect4, rectF72, rectF6);
                            timeSide = timeSideComponent1;
                            rect5 = rect3;
                        }
                    } else {
                        layoutArea = layoutArea2;
                        rectF4 = areaRect;
                        i6 = i4;
                    }
                    rect4 = rect2;
                    if (z) {
                        str3 = "subject_scaleOnly";
                    } else if (i5 != 0) {
                        str3 = "subject_multiOrNoFace faceCount=" + i6;
                    } else {
                        str3 = "subject_noBgMask";
                    }
                    yr6 yr6Var3 = yr6.a;
                    StringBuilder sb2 = new StringBuilder();
                    RectF rectF8 = rectF4;
                    sb2.append("align strategy=");
                    sb2.append(str3);
                    sb2.append(" contour=");
                    rect5 = rect3;
                    sb2.append(rect5);
                    yr6Var3.d("smartSLE", sb2.toString());
                    smartTransformB = this.alignSubjectToAreaUseCase.b(width, height, timeSideComponent1, rectF8, rect5, rectF6);
                    timeSide = timeSideComponent1;
                } else {
                    float f11 = f5 / width;
                    yr6.a.d("smartSLE", "align scaleOnly timeSide=" + timeSideComponent1 + " scale=" + f11 + " ");
                    smartTransformB = new SmartTransform(f11, 0.0f, 0.0f, timeSideComponent1, areaRect.width(), areaRect.height(), new RectF(areaRect), null, null, null, null, null, null, 8064, null);
                    layoutArea = layoutArea2;
                    timeSide = timeSideComponent1;
                    rect5 = rect3;
                    i6 = i4;
                    rect4 = rect2;
                }
                FaceQuadrant faceQuadrantA = rect4 == null ? xd7.a.a(rect4, width, height) : rectF2;
                RectF areaRect2 = layoutArea.getAreaRect();
                Rect rect7 = rect4;
                SmartTransform smartTransformB2 = SmartTransform.b(smartTransformB, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, new RectF(areaRect2), rect7, faceQuadrantA, null, null, null, null, 7743, null);
                Object obj = faceQuadrantA;
                String str5 = rectF5 == null ? "bgMask" : TtmlNode.RUBY_CONTAINER;
                yr6.a.d("smartSLE", "compute done timeSide=" + timeSide + " decidedBy_layout=" + str2 + " decidedBy_area=" + str4 + " clampRect=" + str5 + " area=(" + areaRect2.left + Consistents.CONTACT_DOS + areaRect2.top + Consistents.CONTACT_DOS + areaRect2.right + Consistents.CONTACT_DOS + areaRect2.bottom + ") faceCount=" + i6 + " faceQuadrant=" + obj + " face=" + rect7 + " contour=" + rect5 + " scale=" + smartTransformB2.getScale() + " translate=(" + smartTransformB2.getOffsetX() + Consistents.CONTACT_DOS + smartTransformB2.getOffsetY() + ") display=" + smartTransformB2.getDisplayW() + str + smartTransformB2.getDisplayH());
                return smartTransformB2;
            }
            SubjectDetectDataSource subjectDetectDataSource = this.subjectDetectDataSource;
            str = "x";
            smartLayoutEngine$compute$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            smartLayoutEngine$compute$1.L$1 = SpillingKt.nullOutSpilledVariable(smartLayoutConfig);
            smartLayoutEngine$compute$1.L$2 = maskOpaqueBounds;
            smartLayoutEngine$compute$1.L$3 = SpillingKt.nullOutSpilledVariable(rectF);
            smartLayoutEngine$compute$1.L$4 = rectF3;
            smartLayoutEngine$compute$1.L$5 = personBlankLayoutResultG;
            smartLayoutEngine$compute$1.L$6 = rectJ;
            smartLayoutEngine$compute$1.F$0 = f3;
            smartLayoutEngine$compute$1.F$1 = f4;
            smartLayoutEngine$compute$1.I$0 = width;
            smartLayoutEngine$compute$1.I$1 = height;
            smartLayoutEngine$compute$1.I$2 = i;
            smartLayoutEngine$compute$1.I$3 = i9;
            smartLayoutEngine$compute$1.label = 1;
            objE = subjectDetectDataSource.e(bitmap, smartLayoutEngine$compute$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            a.PersonBlankLayoutResult personBlankLayoutResult3 = personBlankLayoutResultG;
            maskOpaqueBounds2 = maskOpaqueBounds;
            personBlankLayoutResult = personBlankLayoutResult3;
            i2 = i;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = smartLayoutEngine$compute$1.I$2;
            int i10 = smartLayoutEngine$compute$1.I$1;
            int i11 = smartLayoutEngine$compute$1.I$0;
            float f12 = smartLayoutEngine$compute$1.F$1;
            float f13 = smartLayoutEngine$compute$1.F$0;
            Rect rect8 = (Rect) smartLayoutEngine$compute$1.L$6;
            a.PersonBlankLayoutResult personBlankLayoutResult4 = (a.PersonBlankLayoutResult) smartLayoutEngine$compute$1.L$5;
            rectF3 = (RectF) smartLayoutEngine$compute$1.L$4;
            rectF2 = null;
            maskOpaqueBounds2 = (MaskOpaqueBounds) smartLayoutEngine$compute$1.L$2;
            ResultKt.throwOnFailure(objE);
            height = i10;
            f3 = f13;
            rectJ = rect8;
            width = i11;
            f4 = f12;
            personBlankLayoutResult = personBlankLayoutResult4;
            str = "x";
        }
        result = (SubjectDetectDataSource.Result) objE;
        i = i2;
        if (result != null) {
            i3 = 0;
        }
        if (i3 == 1) {
            rect = rectF2;
        }
        if (maskOpaqueBounds2 != null) {
            rectFC = rectF2;
        }
        float f52 = f3;
        float f62 = f4;
        RectF rectF52 = rectFC;
        Pair<TimeSide, String> pairH2 = h(personBlankLayoutResult == null ? personBlankLayoutResult.getTimeSide() : rectF2, f52, f62, i == 0, rectF52, rectF3);
        TimeSide timeSideComponent12 = pairH2.component1();
        strComponent2 = pairH2.component2();
        if (i != 0) {
            str2 = strComponent2;
            rect2 = rect;
            rect3 = rectJ;
            result2 = result;
            i4 = i3;
            i5 = i;
            if (i5 == 0) {
            }
        }
        b.LayoutArea layoutArea22 = (b.LayoutArea) pair.component1();
        String str42 = (String) pair.component2();
        RectF areaRect3 = layoutArea22.getAreaRect();
        if (rectF52 != null) {
        }
        if (i5 != 0) {
        }
        if (z) {
        }
        if (rect4 == null) {
        }
        RectF areaRect22 = layoutArea.getAreaRect();
        Rect rect72 = rect4;
        SmartTransform smartTransformB22 = SmartTransform.b(smartTransformB, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, new RectF(areaRect22), rect72, faceQuadrantA, null, null, null, null, 7743, null);
        Object obj2 = faceQuadrantA;
        if (rectF52 == null) {
        }
        yr6.a.d("smartSLE", "compute done timeSide=" + timeSide + " decidedBy_layout=" + str2 + " decidedBy_area=" + str42 + " clampRect=" + str5 + " area=(" + areaRect22.left + Consistents.CONTACT_DOS + areaRect22.top + Consistents.CONTACT_DOS + areaRect22.right + Consistents.CONTACT_DOS + areaRect22.bottom + ") faceCount=" + i6 + " faceQuadrant=" + obj2 + " face=" + rect72 + " contour=" + rect5 + " scale=" + smartTransformB22.getScale() + " translate=(" + smartTransformB22.getOffsetX() + Consistents.CONTACT_DOS + smartTransformB22.getOffsetY() + ") display=" + smartTransformB22.getDisplayW() + str + smartTransformB22.getDisplayH());
        return smartTransformB22;
    }

    public final TimeSide c(RectF timeRect, float containerWidth, float containerHeight) {
        float fCenterX = timeRect.centerX() - (containerWidth / 2.0f);
        float fCenterY = timeRect.centerY() - (containerHeight / 2.0f);
        return Math.abs(fCenterX) >= Math.abs(fCenterY) ? fCenterX >= 0.0f ? TimeSide.RIGHT : TimeSide.LEFT : fCenterY >= 0.0f ? TimeSide.BOTTOM : TimeSide.TOP;
    }

    public final boolean d(RectF rect) {
        return Math.abs(rect.width()) <= Float.MAX_VALUE && Math.abs(rect.height()) <= Float.MAX_VALUE && rect.width() > 0.0f && rect.height() > 0.0f;
    }

    public final boolean e(RectF rect) {
        return Math.abs(rect.width()) <= Float.MAX_VALUE && Math.abs(rect.height()) <= Float.MAX_VALUE && rect.width() > 0.0f && rect.height() > 0.0f;
    }

    public final Rect f(Rect face, Rect body) {
        if (body == null) {
            return new Rect(face);
        }
        Rect rect = new Rect(face);
        rect.union(body);
        return rect;
    }

    public final TimeSide g(TimeSide timeSide) {
        int i = b.$EnumSwitchMapping$0[timeSide.ordinal()];
        if (i == 1) {
            return TimeSide.RIGHT;
        }
        if (i == 2) {
            return TimeSide.LEFT;
        }
        if (i == 3) {
            return TimeSide.BOTTOM;
        }
        if (i == 4) {
            return TimeSide.TOP;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Pair<TimeSide, String> h(TimeSide blankTimeSide, float containerWidth, float containerHeight, boolean hasBgMask, RectF maskMappedRect, RectF validTimeRect) {
        TimeSide timeSideG;
        if (hasBgMask) {
            if (maskMappedRect == null || (timeSideG = g(c(maskMappedRect, containerWidth, containerHeight))) == null) {
                timeSideG = TimeSide.TOP;
            }
            yr6.a.d("smartSLE", "layout decided by=bgMask timeSide=" + timeSideG);
            return TuplesKt.to(timeSideG, "bgMask");
        }
        if (validTimeRect == null) {
            if (blankTimeSide == null) {
                blankTimeSide = TimeSide.TOP;
            }
            yr6.a.d("smartSLE", "layout decided by=blank timeSide=" + blankTimeSide);
            return TuplesKt.to(blankTimeSide, "blank");
        }
        TimeSide timeSideC = c(validTimeRect, containerWidth, containerHeight);
        yr6.a.d("smartSLE", "layout decided by=timeRect timeRect=(" + validTimeRect.left + Consistents.CONTACT_DOS + validTimeRect.top + Consistents.CONTACT_DOS + validTimeRect.right + Consistents.CONTACT_DOS + validTimeRect.bottom + ") timeSide=" + timeSideC);
        return TuplesKt.to(timeSideC, "timeRect");
    }

    public /* synthetic */ SmartLayoutEngine(SubjectDetectDataSource subjectDetectDataSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new SubjectDetectDataSource() : subjectDetectDataSource);
    }
}
