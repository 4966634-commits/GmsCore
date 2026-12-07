package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ContourRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.client.MattingClient;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.q1;
import com.oplus.aiunit.vision.r1;
import com.oplus.aiunit.vision.result.picture.ContourPoint;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
import com.oplus.aiunit.vision.result.picture.MattingBoxInfo;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import com.oplus.aiunit.vision.yr6;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002:8B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ(\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0016\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJK\u0010$\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0#\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\b2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J)\u00101\u001a\u0004\u0018\u00010\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102J%\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0016\u0018\u00010\u00162\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b3\u00104J%\u0010\u001c\u001a\u0004\u0018\u0001062\u0012\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00160\u0016H\u0002¢\u0006\u0004\b\u001c\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource;", "", "Landroid/app/Application;", zzfjs.zzaA, "<init>", "(Landroid/app/Application;)V", "Lcom/oplus/aiunit/vision/f74;", "request", "Lcom/oplus/aiunit/vision/bp5;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/f74;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "dofBitmap", "", "originWidth", "originHeight", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "o", "()V", "dof", "", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;II)Ljava/util/List;", "", "mask", "w", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource$b;", CmcdData.OBJECT_TYPE_MANIFEST, "([ZII)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource$b;", "", "labels", "label", "Lkotlin/Pair;", "q", "([Z[IIII)Ljava/util/List;", "imageWidth", "imageHeight", "j", "(II)Lcom/oplus/aiunit/vision/bp5;", "Lcom/oplus/aiunit/vision/client/MattingClient;", "k", "()Lcom/oplus/aiunit/vision/client/MattingClient;", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "result", "originW", "originH", "n", "(Lcom/oplus/aiunit/vision/result/picture/MattingResult;II)Landroid/graphics/Bitmap;", "g", "(Lcom/oplus/aiunit/vision/result/picture/MattingResult;)Ljava/util/List;", "points", "Landroid/graphics/Path;", "(Ljava/util/List;)Landroid/graphics/Path;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/Application;", "b", "Lcom/oplus/aiunit/vision/client/MattingClient;", "mattingClient", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMattingContourDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingContourDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,446:1\n1563#2:447\n1634#2,3:448\n1563#2:452\n1634#2,3:453\n1#3:451\n*S KotlinDebug\n*F\n+ 1 MattingContourDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource\n*L\n182#1:447\n182#1:448,3\n372#1:452\n372#1:453,3\n*E\n"})
/* loaded from: classes2.dex */
public final class MattingContourDataSource {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Application app;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public MattingClient mattingClient;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource$a;", "", "<init>", "()V", "Landroid/app/Application;", zzfjs.zzaA, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Application;)Z", "", "TAG", "Ljava/lang/String;", "", "ALPHA_OPAQUE_THRESHOLD", "I", "", "MAX_TRACE_SIDE", UserInfo.SEX_FEMALE, "MAX_FOREGROUND_PERCENT", "MIN_GRID_STEP", "MIN_CONTOUR_POINTS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull Application app) {
            Object objM4889constructorimpl;
            Intrinsics.checkNotNullParameter(app, "app");
            try {
                Result.Companion companion = Result.INSTANCE;
                boolean z = false;
                if (q1.g(app)) {
                    boolean zL = r1.INSTANCE.l(app);
                    boolean isSupport = q1.d(app, "image_matting", null, 4, null).getIsSupport();
                    if (zL && isSupport) {
                        z = true;
                    }
                    yr6.a.d("MattingContourDataSource", "isPersonMattingSupported supported=" + z + " deviceSupported=" + zL + " unitSupported=" + isSupport);
                } else {
                    yr6.a.d("MattingContourDataSource", "isPersonMattingSupported privacy unavailable");
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                yr6.a.c("MattingContourDataSource", "isPersonMattingSupported failed err=" + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = Boolean.FALSE;
            }
            return ((Boolean) objM4889constructorimpl).booleanValue();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource$b;", "", "", "labels", "", "label", "<init>", "([II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[I", "b", "()[I", "I", "()I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final int[] labels;

        /* renamed from: b, reason: from kotlin metadata */
        public final int label;

        public b(@NotNull int[] labels, int i) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.labels = labels;
            this.label = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final int[] getLabels() {
            return this.labels;
        }
    }

    public MattingContourDataSource(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
    }

    public static final boolean r(int i, int i2, boolean[] zArr, int[] iArr, int i3, int i4, int i5) {
        if (i4 < 0 || i4 >= i || i5 < 0 || i5 >= i2) {
            return false;
        }
        int i6 = (i5 * i) + i4;
        return zArr[i6] && iArr[i6] == i3;
    }

    public final List<List<Integer>> g(MattingResult result) {
        ContourPointList contourPointList = result.getContourPointList();
        List contourPointList2 = contourPointList != null ? contourPointList.getContourPointList() : null;
        if (contourPointList2 == null) {
            contourPointList2 = CollectionsKt.emptyList();
        }
        if (contourPointList2.isEmpty()) {
            return null;
        }
        MattingBoxInfo boxInfo = result.getBoxInfo();
        float x = boxInfo.getX();
        float y = boxInfo.getY();
        List<ContourPoint> list = contourPointList2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ContourPoint contourPoint : list) {
            arrayList.add(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) (contourPoint.getX() + x)), Integer.valueOf((int) (contourPoint.getY() + y))}));
        }
        return arrayList;
    }

    public final Path h(List<? extends List<Integer>> points) {
        if (points.isEmpty()) {
            return null;
        }
        if (((List) CollectionsKt.first((List) points)).size() < 2) {
            return null;
        }
        Path path = new Path();
        path.moveTo(((Number) r7.get(0)).intValue(), ((Number) r7.get(1)).intValue());
        int size = points.size();
        for (int i = 1; i < size; i++) {
            if (points.get(i).size() >= 2) {
                path.lineTo(r5.get(0).intValue(), r5.get(1).intValue());
            }
        }
        path.close();
        return path;
    }

    @Nullable
    public final Object i(@NotNull ContourRequest contourRequest, @NotNull Continuation<? super DetectResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MattingContourDataSource$detectContour$2(contourRequest, this, null), continuation);
    }

    public final DetectResult j(int imageWidth, int imageHeight) {
        return new DetectResult(null, null, null, new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1, 3, null), null, null, null, imageWidth, imageHeight, null, null, null, 3703, null);
    }

    public final MattingClient k() {
        Object objM4889constructorimpl;
        MattingClient mattingClient = this.mattingClient;
        if (mattingClient != null) {
            return mattingClient;
        }
        Object obj = null;
        if (!INSTANCE.a(this.app)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            o1.g(this.app, true);
            MattingClient mattingClient2 = new MattingClient(this.app);
            this.mattingClient = mattingClient2;
            objM4889constructorimpl = Result.m4889constructorimpl(mattingClient2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            yr6.a.c("MattingContourDataSource", "ensureClient failed err=" + thM4892exceptionOrNullimpl.getMessage());
        }
        return (MattingClient) obj;
    }

    @Nullable
    public final Object l(@NotNull Bitmap bitmap, int i, int i2, @NotNull Continuation<? super DetectResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MattingContourDataSource$extractContourFromDof$2(i, i2, bitmap, this, null), continuation);
    }

    public final b m(boolean[] mask, int w, int h) {
        int i = w * h;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            if (mask[i5] && iArr[i5] == 0) {
                i3++;
                iArr2[0] = i5;
                iArr[i5] = i3;
                int i6 = 1;
                int i7 = 0;
                int i8 = 0;
                while (i7 < i6) {
                    int i9 = i7 + 1;
                    int i10 = iArr2[i7];
                    i8++;
                    int i11 = i10 % w;
                    int i12 = i10 / w;
                    if (i11 > 0) {
                        int i13 = i10 - 1;
                        if (mask[i13] && iArr[i13] == 0) {
                            iArr[i13] = i3;
                            iArr2[i6] = i13;
                            i6++;
                        }
                    }
                    if (i11 + 1 < w) {
                        int i14 = i10 + 1;
                        if (mask[i14] && iArr[i14] == 0) {
                            iArr[i14] = i3;
                            iArr2[i6] = i14;
                            i6++;
                        }
                    }
                    if (i12 > 0) {
                        int i15 = i10 - w;
                        if (mask[i15] && iArr[i15] == 0) {
                            iArr[i15] = i3;
                            iArr2[i6] = i15;
                            i6++;
                        }
                    }
                    if (i12 + 1 < h) {
                        int i16 = i10 + w;
                        if (mask[i16] && iArr[i16] == 0) {
                            iArr[i16] = i3;
                            iArr2[i6] = i16;
                            i7 = i9;
                            i6++;
                        }
                    }
                    i7 = i9;
                }
                if (i8 > i4) {
                    i2 = i3;
                    i4 = i8;
                }
            }
        }
        if (i2 == 0) {
            return null;
        }
        return new b(iArr, i2);
    }

    public final Bitmap n(MattingResult result, int originW, int originH) {
        Bitmap bitmap = result.getBitmap();
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                if (bitmap.getWidth() == originW && bitmap.getHeight() == originH) {
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    if (bitmapCopy == null) {
                        return null;
                    }
                    return in1.r(bitmapCopy);
                }
                MattingBoxInfo boxInfo = result.getBoxInfo();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(originW, originH, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, boxInfo.getX(), boxInfo.getY(), (Paint) null);
                return in1.r(bitmapCreateBitmap);
            }
        }
        return null;
    }

    public final void o() throws InterruptedException {
        MattingClient mattingClient = this.mattingClient;
        if (mattingClient == null) {
            return;
        }
        this.mattingClient = null;
        BuildersKt.runBlocking(Dispatchers.getIO(), new MattingContourDataSource$release$1(mattingClient, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0241 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024e A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<List<Integer>> p(Bitmap dof, int originWidth, int originHeight) throws Throwable {
        List<List<Integer>> list;
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmap;
        Bitmap bitmapCopy;
        Bitmap bitmap2;
        Bitmap bitmap3 = null;
        try {
            if (dof.getConfig() == Bitmap.Config.HARDWARE) {
                try {
                    bitmapCopy = dof.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmapCopy == null) {
                        return null;
                    }
                    bitmap = bitmapCopy;
                } catch (Exception e) {
                    e = e;
                    bitmapCreateScaledBitmap = null;
                    bitmap = null;
                    list = null;
                    yr6 yr6Var = yr6.a;
                    yr6Var.c("MattingContourDataSource", "traceLargestContour failed dof=" + yr6Var.a(dof) + " err=" + e.getMessage());
                    if (bitmapCreateScaledBitmap != null) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    return list;
                } catch (Throwable th) {
                    th = th;
                    bitmap = null;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    throw th;
                }
            } else {
                bitmapCopy = dof;
                bitmap = null;
            }
            try {
                boolean z = true;
                int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(Math.max(bitmapCopy.getWidth(), bitmapCopy.getHeight()) / 512.0f), 1);
                if (iCoerceAtLeast > 1) {
                    try {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCopy, RangesKt.coerceAtLeast(bitmapCopy.getWidth() / iCoerceAtLeast, 1), RangesKt.coerceAtLeast(bitmapCopy.getHeight() / iCoerceAtLeast, 1), false);
                        bitmap2 = bitmapCreateScaledBitmap;
                    } catch (Exception e2) {
                        e = e2;
                        bitmapCreateScaledBitmap = null;
                        list = null;
                        yr6 yr6Var2 = yr6.a;
                        yr6Var2.c("MattingContourDataSource", "traceLargestContour failed dof=" + yr6Var2.a(dof) + " err=" + e.getMessage());
                        if (bitmapCreateScaledBitmap != null) {
                        }
                        if (bitmap != null) {
                        }
                        return list;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bitmap3 != null) {
                        }
                        if (bitmap != null) {
                        }
                        throw th;
                    }
                } else {
                    bitmap2 = bitmapCopy;
                    bitmapCreateScaledBitmap = null;
                }
                try {
                    try {
                        int width = bitmap2.getWidth();
                        int height = bitmap2.getHeight();
                        if (width <= 0 || height <= 0) {
                            if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                bitmapCreateScaledBitmap.recycle();
                            }
                            if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            return null;
                        }
                        int i = width * height;
                        int[] iArr = new int[i];
                        list = null;
                        try {
                            bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
                            boolean[] zArr = new boolean[i];
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < i) {
                                boolean z2 = z;
                                if ((iArr[i2] >>> 24) > 128) {
                                    zArr[i2] = z2;
                                    i3++;
                                }
                                i2++;
                                z = z2;
                            }
                            if (i3 == 0) {
                                if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                                return null;
                            }
                            if (i3 * 100 > i * 99) {
                                if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                                return null;
                            }
                            b bVarM = m(zArr, width, height);
                            if (bVarM == null) {
                                if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                                return null;
                            }
                            List<Pair<Integer, Integer>> listQ = q(zArr, bVarM.getLabels(), bVarM.getLabel(), width, height);
                            if (listQ == null) {
                                if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                                return null;
                            }
                            float width2 = originWidth / dof.getWidth();
                            float height2 = originHeight / dof.getHeight();
                            int i4 = originWidth - 1;
                            int i5 = originHeight - 1;
                            List<Pair<Integer, Integer>> list2 = listQ;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                float f = iCoerceAtLeast;
                                arrayList.add(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RangesKt.coerceIn(MathKt.roundToInt(((Number) pair.component1()).intValue() * f * width2), 0, i4)), Integer.valueOf(RangesKt.coerceIn(MathKt.roundToInt(((Number) pair.component2()).intValue() * f * height2), 0, i5))}));
                            }
                            if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                bitmapCreateScaledBitmap.recycle();
                            }
                            if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            return arrayList;
                        } catch (Exception e3) {
                            e = e3;
                            yr6 yr6Var22 = yr6.a;
                            yr6Var22.c("MattingContourDataSource", "traceLargestContour failed dof=" + yr6Var22.a(dof) + " err=" + e.getMessage());
                            if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != dof && !bitmapCreateScaledBitmap.isRecycled()) {
                                bitmapCreateScaledBitmap.recycle();
                            }
                            if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            return list;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bitmap3 = bitmapCreateScaledBitmap;
                        if (bitmap3 != null && bitmap3 != dof && !bitmap3.isRecycled()) {
                            bitmap3.recycle();
                        }
                        if (bitmap != null && bitmap != dof && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    list = null;
                }
            } catch (Exception e5) {
                e = e5;
                list = null;
                bitmapCreateScaledBitmap = null;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e6) {
            e = e6;
            list = null;
            bitmapCreateScaledBitmap = null;
            bitmap = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final List<Pair<Integer, Integer>> q(boolean[] mask, int[] labels, int label, int w, int h) {
        int i;
        int i2;
        List<Pair<Integer, Integer>> list;
        HashSet hashSet;
        int i3;
        int i4;
        int i5;
        int i6 = w;
        char c = '\b';
        int i7 = 0;
        loop0: while (true) {
            int i8 = h;
            if (i7 >= i8) {
                i = -1;
                i2 = -1;
                break;
            }
            int i9 = 0;
            while (i9 < i6) {
                if (r(i6, i8, mask, labels, label, i9, i7)) {
                    i = i9;
                    i2 = i7;
                    break loop0;
                }
                i9++;
                i8 = h;
            }
            i7++;
        }
        List<Pair<Integer, Integer>> list2 = null;
        if (i < 0) {
            return null;
        }
        int[] iArr = {0, 1, 1, 1, 0, -1, -1, -1};
        int[] iArr2 = {-1, -1, 0, 1, 1, 1, 0, -1};
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        HashSet hashSet2 = new HashSet();
        int i10 = 6;
        int i11 = i;
        int i12 = i2;
        while (true) {
            char c2 = c;
            list = list2;
            int[] iArr3 = iArr;
            if (!hashSet2.add(Long.valueOf((((i12 * i6) + i11) << 3) | i10))) {
                break;
            }
            int i13 = 1;
            while (true) {
                if (i13 >= 9) {
                    hashSet = hashSet2;
                    i3 = i12;
                    i4 = i11;
                    i5 = -1;
                    break;
                }
                i5 = (i10 + i13) % 8;
                hashSet = hashSet2;
                int i14 = i10;
                i3 = i12;
                i4 = i11;
                if (r(i6, h, mask, labels, label, iArr3[i5] + i11, iArr2[i5] + i12)) {
                    break;
                }
                i13++;
                i6 = w;
                hashSet2 = hashSet;
                i12 = i3;
                i11 = i4;
                i10 = i14;
            }
            if (i5 < 0) {
                break;
            }
            i11 = i4 + iArr3[i5];
            i12 = i3 + iArr2[i5];
            i10 = (i5 + 4) % 8;
            if (i11 == i && i12 == i2) {
                break;
            }
            Pair pair = (Pair) CollectionsKt.last((List) arrayList);
            if (Math.abs(i11 - ((Number) pair.getFirst()).intValue()) >= 2 || Math.abs(i12 - ((Number) pair.getSecond()).intValue()) >= 2) {
                arrayList.add(TuplesKt.to(Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            c = c2;
            i6 = w;
            list2 = list;
            iArr = iArr3;
            hashSet2 = hashSet;
        }
        return arrayList.size() >= 3 ? arrayList : list;
    }
}
