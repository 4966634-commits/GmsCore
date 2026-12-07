package com.heytap.sports.track;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.track.TrackAniViewModel;
import com.heytap.sports.track.a;
import com.heytap.sports.track.b;
import com.heytap.sports.track.data.TraceStyle;
import com.oplus.aiunit.vision.DataStyle;
import com.oplus.aiunit.vision.MapStyle;
import com.oplus.aiunit.vision.SoundStyle;
import com.oplus.aiunit.vision.StyleConfig;
import com.oplus.aiunit.vision.StyleData;
import com.oplus.aiunit.vision.TimeStyle;
import com.oplus.aiunit.vision.arl;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.uw4;
import com.oplus.aiunit.vision.vmn;
import com.oplus.aiunit.vision.wen;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.xyk;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\tJ`\u0010!\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00190\u000b2E\u0010 \u001aA\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001e0\u001e0\u001aH\u0002¢\u0006\u0004\b!\u0010\"J`\u0010#\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00190\u000b2E\u0010 \u001aA\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001e0\u001e0\u001aH\u0002¢\u0006\u0004\b#\u0010\"JI\u0010&\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000620\u0010 \u001a,\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001e0\u001e0%H\u0002¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010)JA\u0010,\u001a.\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001e0\u001e\u0018\u00010+2\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u0010)J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010)J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010)J\u0015\u00107\u001a\u00020\u00142\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020\u00142\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u00142\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u001b\u0010B\u001a\u00020\u00142\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00142\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u0006¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0014H\u0014¢\u0006\u0004\bK\u0010)R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020M0Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020.0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020.0[8\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020a0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010OR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020a0Q8\u0006¢\u0006\f\n\u0004\bd\u0010S\u001a\u0004\be\u0010URJ\u0010j\u001a8\u0012\u0004\u0012\u00020\u0006\u0012.\u0012,\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001e0\u001e0+0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iRL\u0010n\u001a8\u0012\u0004\u0012\u00020\u0006\u0012.\u0012,\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001e0\u001e0+0k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0011\u0010t\u001a\u00020=8F¢\u0006\u0006\u001a\u0004\br\u0010sR\u0011\u0010v\u001a\u00020=8F¢\u0006\u0006\u001a\u0004\bu\u0010s¨\u0006w"}, d2 = {"Lcom/heytap/sports/track/TrackAniViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "", "y0", "(F)Ljava/lang/String;", "z0", "", "Lcom/oplus/aiunit/vision/uw4;", "n0", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/gsl;", "w0", "()Lcom/oplus/aiunit/vision/gsl;", "Lcom/oplus/aiunit/vision/vmn;", "trackData", "", ExifInterface.LONGITUDE_WEST, "(Lcom/oplus/aiunit/vision/vmn;)V", "it", "A0", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "y", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "inflate", "e0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "g0", "index", "Lkotlin/Function0;", "m0", "(FLkotlin/jvm/functions/Function0;)V", "M", "()V", "progress", "", "U", "(F)Ljava/util/List;", "Lcom/heytap/sports/track/a;", "editStyle", "x0", "(Lcom/heytap/sports/track/a;)V", ExifInterface.LONGITUDE_EAST, "N", "v0", "Lcom/oplus/aiunit/vision/y8b;", "mapStyle", "Q", "(Lcom/oplus/aiunit/vision/y8b;)V", "", "time", "S", "(I)V", "", DebugKt.DEBUG_PROPERTY_VALUE_ON, "R", "(Z)V", "dataStyles", UserInfo.SEX_OTHER, "(Ljava/util/List;)V", "Lcom/heytap/sports/track/data/TraceStyle;", "traceStyle", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/heytap/sports/track/data/TraceStyle;)V", "value", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(F)F", "onCleared", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/heytap/sports/track/b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_styleFlow", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "l0", "()Lkotlinx/coroutines/flow/StateFlow;", "styleFlow", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "_editFlow", "Landroidx/lifecycle/LiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/LiveData;", "i0", "()Landroidx/lifecycle/LiveData;", "editFlow", "Lcom/oplus/aiunit/vision/isl;", CmcdData.OBJECT_TYPE_MANIFEST, "_styleDataFlow", "n", "k0", "styleDataFlow", "", "o", "Ljava/util/Map;", "resultBest", "Ljava/util/TreeMap;", TtmlNode.TAG_P, "Ljava/util/TreeMap;", "resultBestTemp", "q", "Ljava/util/List;", "curveDatas", "j0", "()Z", "soundOn", "u0", "isFixTime", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackAniViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniViewModel.kt\ncom/heytap/sports/track/TrackAniViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,414:1\n46#2,4:415\n774#3:419\n865#3,2:420\n1563#3:422\n1634#3,3:423\n1869#3,2:426\n1999#3,14:428\n2423#3,14:442\n*S KotlinDebug\n*F\n+ 1 TrackAniViewModel.kt\ncom/heytap/sports/track/TrackAniViewModel\n*L\n119#1:415,4\n189#1:419\n189#1:420,2\n191#1:422\n191#1:423,3\n341#1:426,2\n358#1:428,14\n388#1:442,14\n*E\n"})
/* loaded from: classes7.dex */
public final class TrackAniViewModel extends AndroidViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<b> _styleFlow;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<b> styleFlow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<com.heytap.sports.track.a> _editFlow;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LiveData<com.heytap.sports.track.a> editFlow;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<StyleData> _styleDataFlow;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<StyleData> styleDataFlow;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Map<Float, List<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>>> resultBest;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public TreeMap<Float, List<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>>> resultBestTemp;

    /* renamed from: q, reason: from kotlin metadata */
    public List<uw4> curveDatas;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.track.TrackAniViewModel$1", f = "TrackAniViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTrackAniViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniViewModel.kt\ncom/heytap/sports/track/TrackAniViewModel$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,414:1\n774#2:415\n865#2,2:416\n*S KotlinDebug\n*F\n+ 1 TrackAniViewModel.kt\ncom/heytap/sports/track/TrackAniViewModel$1\n*L\n115#1:415\n115#1:416,2\n*E\n"})
    /* renamed from: com.heytap.sports.track.TrackAniViewModel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TrackAniViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TrackAniViewModel trackAniViewModel = TrackAniViewModel.this;
            trackAniViewModel.curveDatas = trackAniViewModel.n0();
            List list = TrackAniViewModel.this.curveDatas;
            List list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curveDatas");
                list = null;
            }
            if (!list.isEmpty()) {
                List list3 = TrackAniViewModel.this.curveDatas;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curveDatas");
                    list3 = null;
                }
                ((uw4) CollectionsKt.first(list3)).g(true);
            }
            MutableStateFlow mutableStateFlow = TrackAniViewModel.this._styleFlow;
            StyleConfig styleConfigW0 = TrackAniViewModel.this.w0();
            List list4 = TrackAniViewModel.this.curveDatas;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curveDatas");
            } else {
                list2 = list4;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (((uw4) obj2).getSelected()) {
                    arrayList.add(obj2);
                }
            }
            styleConfigW0.h(new DataStyle(CollectionsKt.toList(arrayList)));
            TrackAniViewModelKt.c(styleConfigW0);
            mutableStateFlow.setValue(new b.Change(styleConfigW0));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.track.TrackAniViewModel$2", f = "TrackAniViewModel.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.track.TrackAniViewModel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TrackAniViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow2 = TrackAniViewModel.this._styleDataFlow;
                Repository repository = new Repository(ViewModelKt.getViewModelScope(TrackAniViewModel.this), null, 2, null);
                this.L$0 = mutableStateFlow2;
                this.label = 1;
                Object objB = repository.b(this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objB;
                mutableStateFlow = mutableStateFlow2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableStateFlow = (MutableStateFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableStateFlow.setValue(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 TrackAniViewModel.kt\ncom/heytap/sports/track/TrackAniViewModel\n*L\n1#1,48:1\n120#2,2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.f("Caught " + exception);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableStateFlow<b> MutableStateFlow = StateFlowKt.MutableStateFlow(b.C0496b.a);
        this._styleFlow = MutableStateFlow;
        this.styleFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableLiveData<com.heytap.sports.track.a> mutableLiveData = new MutableLiveData<>(a.d.a);
        this._editFlow = mutableLiveData;
        this.editFlow = mutableLiveData;
        MutableStateFlow<StyleData> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new StyleData(null, null, 3, null));
        this._styleDataFlow = MutableStateFlow2;
        this.styleDataFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.resultBest = new LinkedHashMap();
        this.resultBestTemp = new TreeMap<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(new a(CoroutineExceptionHandler.INSTANCE)), null, new AnonymousClass2(null), 2, null);
        W(e.a());
    }

    public static final CharSequence P(uw4 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getName());
    }

    public static final Unit X(vmn vmnVar, final TrackAniViewModel trackAniViewModel) {
        final int iK = oth.k(36);
        List<TimeStampedData> listL = vmnVar.l();
        if (listL != null) {
            trackAniViewModel.e0(listL, new Function1() { // from class: com.oplus.aiunit.vision.won
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TrackAniViewModel.Y(iK, trackAniViewModel, ((Float) obj).floatValue());
                }
            });
        }
        List<TimeStampedData> listJ = vmnVar.j();
        if (listJ != null) {
            trackAniViewModel.g0(listJ, new Function1() { // from class: com.oplus.aiunit.vision.xon
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TrackAniViewModel.Z(iK, ((Float) obj).floatValue());
                }
            });
        }
        List<TimeStampedData> listF = vmnVar.f();
        if (listF != null) {
            trackAniViewModel.e0(listF, new Function1() { // from class: com.oplus.aiunit.vision.jon
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TrackAniViewModel.a0(iK, ((Float) obj).floatValue());
                }
            });
        }
        List<TimeStampedData> listA = vmnVar.a();
        if (listA != null) {
            trackAniViewModel.e0(listA, new Function1() { // from class: com.oplus.aiunit.vision.kon
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TrackAniViewModel.b0(iK, trackAniViewModel, ((Float) obj).floatValue());
                }
            });
        }
        List<TimeStampedData> listO = vmnVar.o();
        if (listO != null) {
            trackAniViewModel.e0(listO, new Function1() { // from class: com.oplus.aiunit.vision.lon
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TrackAniViewModel.c0(iK, ((Float) obj).floatValue());
                }
            });
        }
        List<TimeStampedData> listP = vmnVar.p();
        if (listP != null) {
            trackAniViewModel.e0(listP, new Function1() { // from class: com.oplus.aiunit.vision.mon
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TrackAniViewModel.d0(iK, trackAniViewModel, ((Float) obj).floatValue());
                }
            });
        }
        f2b.c("track_diy", "bestScoreData == > " + trackAniViewModel.resultBest);
        return Unit.INSTANCE;
    }

    public static final Pair Y(int i, TrackAniViewModel trackAniViewModel, float f) {
        Bitmap bitmapH = ln1.h(R$drawable.ic_line_pace, i);
        Bitmap bitmapH2 = ln1.h(R$drawable.ic_score_pace, i);
        String strA0 = trackAniViewModel.A0(f);
        return TuplesKt.to(TuplesKt.to(bitmapH, bitmapH2), TuplesKt.to(xt7.f(R$string.sports_ski_detail_fastest_speed), strA0 + xt7.f(R$string.sports_health_record_speed_unit)));
    }

    public static final Pair Z(int i, float f) {
        Pair pair = TuplesKt.to(ln1.h(R$drawable.ic_line_pace, i), ln1.h(R$drawable.ic_score_pace, i));
        String strF = xt7.f(R$string.sports_max_pace);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s%s", Arrays.copyOf(new Object[]{yyk.p((long) f), cwk.INSTANCE.f()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return TuplesKt.to(pair, TuplesKt.to(strF, str));
    }

    public static final Pair a0(int i, float f) {
        return TuplesKt.to(TuplesKt.to(ln1.h(R$drawable.ic_line_heart, i), ln1.h(R$drawable.ic_score_heart, i)), TuplesKt.to(xt7.f(R$string.sports_running_highest_hr), ((int) f) + xt7.f(R$string.sports_running_avg_hr_unit)));
    }

    public static final Pair b0(int i, TrackAniViewModel trackAniViewModel, float f) {
        return TuplesKt.to(TuplesKt.to(ln1.h(R$drawable.ic_line_altitude, i), ln1.h(R$drawable.ic_score_altitude, i)), TuplesKt.to(xt7.f(R$string.sports_track_record_altitude_best), trackAniViewModel.y0(f)));
    }

    public static final Pair c0(int i, float f) {
        return TuplesKt.to(TuplesKt.to(ln1.h(R$drawable.ic_line_step, i), ln1.h(R$drawable.ic_score_step, i)), TuplesKt.to(xt7.f(R$string.sports_running_fast_steps_frequency), ((int) f) + xt7.f(R$string.sports_running_steps_fre_unit)));
    }

    public static final Pair d0(int i, TrackAniViewModel trackAniViewModel, float f) {
        return TuplesKt.to(TuplesKt.to(ln1.h(R$drawable.ic_line_stide, i), ln1.h(R$drawable.ic_score_stide, i)), TuplesKt.to(xt7.f(R$string.sports_max_stride), trackAniViewModel.z0(f)));
    }

    public static final Pair f0(Function1 function1, TimeStampedData timeStampedData) {
        return (Pair) function1.invoke(Float.valueOf(timeStampedData.getY()));
    }

    public static final Pair h0(Function1 function1, TrackAniViewModel trackAniViewModel, TimeStampedData timeStampedData) {
        return (Pair) function1.invoke(Float.valueOf(trackAniViewModel.V(timeStampedData.getY()) * (-1)));
    }

    public static final String o0(TrackAniViewModel trackAniViewModel, float f) throws Resources.NotFoundException {
        return xt7.f(R$string.sports_elevation_Label) + trackAniViewModel.y0(f);
    }

    public static final String p0(float f) {
        return xt7.g(R$string.sports_track_ani_unit_heart_rate, Integer.valueOf((int) f));
    }

    public static final String q0(float f) {
        return xt7.g(R$string.sports_track_ani_unit_step_rate, Integer.valueOf((int) f));
    }

    public static final String r0(TrackAniViewModel trackAniViewModel, float f) throws Resources.NotFoundException {
        return xt7.f(R$string.sports_stride_Label) + trackAniViewModel.z0(f);
    }

    public static final String s0(float f) {
        return xt7.g(R$string.sports_track_ani_unit_pace, yyk.p((long) f));
    }

    public static final String t0(TrackAniViewModel trackAniViewModel, float f) {
        return xt7.f(com.heytap.health.sport.R$string.sport_record_card_speed_card) + ": " + trackAniViewModel.A0(f) + " " + StringsKt.trim((CharSequence) cwk.INSTANCE.h((int) f)).toString();
    }

    public final String A0(float it) {
        return e.a().getSportMode() == 705 ? xyk.b(xyk.c(it)) : xyk.e(xyk.d(it));
    }

    public final void E() {
        DataStyle dataStyle = TrackAniViewModelKt.a().getDataStyle();
        TrackAniViewModelKt.c(w0());
        TrackAniViewModelKt.a().h(dataStyle);
        this._styleFlow.setValue(new b.Change(TrackAniViewModelKt.a()));
        this._editFlow.setValue(a.d.a);
    }

    public final void M() {
        if (this.resultBestTemp.size() == this.resultBest.size()) {
            return;
        }
        this.resultBestTemp = new TreeMap<>(this.resultBest);
    }

    public final void N() {
        this._editFlow.setValue(a.d.a);
    }

    public final void O(@NotNull List<uw4> dataStyles) {
        Intrinsics.checkNotNullParameter(dataStyles, "dataStyles");
        String strJoinToString$default = CollectionsKt.joinToString$default(dataStyles, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.von
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.P((uw4) obj);
            }
        }, 31, null);
        List<uw4> list = this.curveDatas;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curveDatas");
            list = null;
        }
        for (uw4 uw4Var : list) {
            uw4Var.g(StringsKt.contains$default((CharSequence) strJoinToString$default, (CharSequence) String.valueOf(uw4Var.getName()), false, 2, (Object) null));
        }
        MutableStateFlow<b> mutableStateFlow = this._styleFlow;
        StyleConfig styleConfigB = StyleConfig.b(TrackAniViewModelKt.a(), null, null, new DataStyle(dataStyles), null, null, 27, null);
        TrackAniViewModelKt.c(styleConfigB);
        mutableStateFlow.setValue(new b.Change(styleConfigB));
        this._editFlow.setValue(a.d.a);
    }

    public final void Q(@NotNull MapStyle mapStyle) {
        Intrinsics.checkNotNullParameter(mapStyle, "mapStyle");
        MutableStateFlow<b> mutableStateFlow = this._styleFlow;
        StyleConfig styleConfigB = StyleConfig.b(TrackAniViewModelKt.a(), mapStyle, null, null, null, null, 30, null);
        TrackAniViewModelKt.c(styleConfigB);
        mutableStateFlow.setValue(new b.Change(styleConfigB));
    }

    public final void R(boolean on) {
        MutableStateFlow<b> mutableStateFlow = this._styleFlow;
        StyleConfig styleConfigB = StyleConfig.b(TrackAniViewModelKt.a(), null, null, null, null, new SoundStyle(on), 15, null);
        TrackAniViewModelKt.c(styleConfigB);
        mutableStateFlow.setValue(new b.Change(styleConfigB));
        arl.a.c(TrackAniViewModelKt.a());
    }

    public final void S(int time) {
        MutableStateFlow<b> mutableStateFlow = this._styleFlow;
        StyleConfig styleConfigB = StyleConfig.b(TrackAniViewModelKt.a(), null, null, null, new TimeStyle(time), null, 23, null);
        TrackAniViewModelKt.c(styleConfigB);
        mutableStateFlow.setValue(new b.Change(styleConfigB));
        this._editFlow.setValue(a.d.a);
        arl.a.c(TrackAniViewModelKt.a());
    }

    public final void T(@NotNull TraceStyle traceStyle) {
        Intrinsics.checkNotNullParameter(traceStyle, "traceStyle");
        MutableStateFlow<b> mutableStateFlow = this._styleFlow;
        StyleConfig styleConfigB = StyleConfig.b(TrackAniViewModelKt.a(), null, traceStyle, null, null, null, 29, null);
        TrackAniViewModelKt.c(styleConfigB);
        mutableStateFlow.setValue(new b.Change(styleConfigB));
    }

    @Nullable
    public final List<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>> U(float progress) {
        if (this.resultBestTemp.isEmpty()) {
            return null;
        }
        Set<Map.Entry<Float, List<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>>>> setEntrySet = this.resultBestTemp.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Object objFirst = CollectionsKt.first(setEntrySet);
        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        Map.Entry entry = (Map.Entry) objFirst;
        if (progress >= ((Number) entry.getKey()).floatValue()) {
            return this.resultBestTemp.remove(entry.getKey());
        }
        return null;
    }

    public final float V(float value) {
        float f = (-1) * value;
        if (f < 120.0f) {
            return -120.0f;
        }
        if (f >= 3000.0f) {
            return -3000.0f;
        }
        return value;
    }

    public final void W(final vmn trackData) {
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0() { // from class: com.oplus.aiunit.vision.ion
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniViewModel.X(trackData, this);
            }
        }, 31, null);
    }

    public final void e0(List<? extends TimeStampedData> list, final Function1<? super Float, Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>> function1) {
        Object obj;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float y = ((TimeStampedData) next).getY();
                do {
                    Object next2 = it.next();
                    float y2 = ((TimeStampedData) next2).getY();
                    if (Float.compare(y, y2) < 0) {
                        next = next2;
                        y = y2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        final TimeStampedData timeStampedData = (TimeStampedData) obj;
        if (timeStampedData != null) {
            m0(list.indexOf(timeStampedData) / list.size(), new Function0() { // from class: com.oplus.aiunit.vision.non
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrackAniViewModel.f0(function1, timeStampedData);
                }
            });
        }
    }

    public final void g0(List<? extends TimeStampedData> list, final Function1<? super Float, Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>> function1) {
        Object obj;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float f = -1;
                float fV = V(((TimeStampedData) next).getY()) * f;
                do {
                    Object next2 = it.next();
                    float fV2 = V(((TimeStampedData) next2).getY()) * f;
                    if (Float.compare(fV, fV2) > 0) {
                        next = next2;
                        fV = fV2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        final TimeStampedData timeStampedData = (TimeStampedData) obj;
        if (timeStampedData != null) {
            m0(list.indexOf(timeStampedData) / list.size(), new Function0() { // from class: com.oplus.aiunit.vision.oon
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrackAniViewModel.h0(function1, this, timeStampedData);
                }
            });
        }
    }

    @NotNull
    public final LiveData<com.heytap.sports.track.a> i0() {
        return this.editFlow;
    }

    public final boolean j0() {
        return TrackAniViewModelKt.a().getSoundStyle().getOn();
    }

    @NotNull
    public final StateFlow<StyleData> k0() {
        return this.styleDataFlow;
    }

    @NotNull
    public final StateFlow<b> l0() {
        return this.styleFlow;
    }

    public final void m0(float index, Function0<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>> inflate) {
        List<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>> list = this.resultBest.get(Float.valueOf(index));
        if (list == null) {
            this.resultBest.put(Float.valueOf(index), CollectionsKt.mutableListOf(inflate.invoke()));
        } else {
            list.add(inflate.invoke());
        }
    }

    public final List<uw4> n0() {
        ArrayList arrayList = new ArrayList();
        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.pon
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.o0(this.i, ((Float) obj).floatValue());
            }
        };
        Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.qon
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.p0(((Float) obj).floatValue());
            }
        };
        Function1 function13 = new Function1() { // from class: com.oplus.aiunit.vision.ron
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.q0(((Float) obj).floatValue());
            }
        };
        Function1 function14 = new Function1() { // from class: com.oplus.aiunit.vision.son
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.r0(this.i, ((Float) obj).floatValue());
            }
        };
        Function1 function15 = new Function1() { // from class: com.oplus.aiunit.vision.ton
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.s0(((Float) obj).floatValue());
            }
        };
        Function1 function16 = new Function1() { // from class: com.oplus.aiunit.vision.uon
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniViewModel.t0(this.i, ((Float) obj).floatValue());
            }
        };
        if (e.a().getSportMode() == 705) {
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_health_record_altitude), e.a().a(), function1));
            arrayList.add(new Triple(Integer.valueOf(com.heytap.health.sport.R$string.sport_record_card_speed_card), e.a().l(), function16));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_detail_heart_rate), e.a().f(), function12));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_step_rate_card_title), e.a().o(), function13));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_stride_card_title), e.a().p(), function14));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_device_treadmill_running_duration_tip_text), CollectionsKt.emptyList(), null));
        } else if (e.a().getSportMode() == 3) {
            arrayList.add(new Triple(Integer.valueOf(com.heytap.health.sport.R$string.sport_record_card_speed_card), e.a().l(), function16));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_detail_heart_rate), e.a().f(), function12));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_health_record_altitude), e.a().a(), function1));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_step_rate_card_title), e.a().o(), function13));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_stride_card_title), e.a().p(), function14));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_device_treadmill_running_duration_tip_text), CollectionsKt.emptyList(), null));
        } else if (e.a().getSportMode() == 36) {
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_health_record_altitude), e.a().a(), function1));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_pace), e.a().j(), function15));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_detail_heart_rate), e.a().f(), function12));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_step_rate_card_title), e.a().o(), function13));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_stride_card_title), e.a().p(), function14));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_device_treadmill_running_duration_tip_text), CollectionsKt.emptyList(), null));
        } else {
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_pace), e.a().j(), function15));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_detail_heart_rate), e.a().f(), function12));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_record_step_rate_card_title), e.a().o(), function13));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_health_record_altitude), e.a().a(), function1));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_stride_card_title), e.a().p(), function14));
            arrayList.add(new Triple(Integer.valueOf(R$string.sports_device_treadmill_running_duration_tip_text), CollectionsKt.emptyList(), null));
        }
        ArrayList<Triple> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Triple) obj).getSecond() != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Triple triple : arrayList2) {
            int iIntValue = ((Number) triple.getFirst()).intValue();
            Object second = triple.getSecond();
            Intrinsics.checkNotNull(second);
            arrayList3.add(new uw4(false, iIntValue, (List) second, (Function1) triple.getThird()));
        }
        return arrayList3;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        e.b(new vmn(0L, null, null, null, null, 0.0f, 0.0f, null, null, null, 0, null, null, null, null, null, null, null, null, 524287, null));
    }

    public final boolean u0() {
        return TrackAniViewModelKt.a().getTimeStyle().getTime() != 0;
    }

    public final void v0() {
        this._editFlow.setValue(a.d.a);
        arl.a.c(TrackAniViewModelKt.a());
    }

    public final StyleConfig w0() {
        Context contextA = jf8.a();
        String string = contextA.getString(R$string.sports_map_satellite);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MapStyle mapStyle = new MapStyle(2, null, null, false, null, string, 30, null);
        StyleConfig styleConfigB = arl.a.b(new StyleConfig(mapStyle, null, null, null, null, 30, null));
        if (!Intrinsics.areEqual(styleConfigB.getMapStyle().getName(), contextA.getString(R$string.sports_map_hide)) && !Intrinsics.areEqual(styleConfigB.getMapStyle().getName(), contextA.getString(R$string.sports_map_default))) {
            return styleConfigB;
        }
        styleConfigB.i(mapStyle);
        return styleConfigB;
    }

    public final void x0(@NotNull com.heytap.sports.track.a editStyle) {
        Intrinsics.checkNotNullParameter(editStyle, "editStyle");
        f2b.o("track_diy", "showCustomUI  --> " + editStyle);
        if (editStyle instanceof a.EditingData) {
            MutableLiveData<com.heytap.sports.track.a> mutableLiveData = this._editFlow;
            List<uw4> list = this.curveDatas;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curveDatas");
                list = null;
            }
            mutableLiveData.setValue(new a.EditingData(list));
            return;
        }
        if (editStyle instanceof a.EditingTime) {
            this._editFlow.setValue(new a.EditingTime(CollectionsKt.listOf((Object[]) new wen[]{new wen(TrackAniViewModelKt.a().getTimeStyle().getTime() == 0, R$string.sports_track_ani_change_time_normal, 0), new wen(TrackAniViewModelKt.a().getTimeStyle().getTime() == 15, R$string.sports_track_ani_change_time_15, 15)})));
            return;
        }
        if (editStyle instanceof a.EditingMap) {
            this._editFlow.setValue(new a.EditingMap(TrackAniViewModelKt.a()));
            return;
        }
        a.d dVar = a.d.a;
        if (!Intrinsics.areEqual(editStyle, dVar)) {
            throw new NoWhenBranchMatchedException();
        }
        this._editFlow.setValue(dVar);
    }

    public final String y0(float f) throws Resources.NotFoundException {
        double d = f / 10.0d;
        return fwk.h((int) Math.floor(d)) + cwk.INSTANCE.d((int) Math.floor(d));
    }

    public final String z0(float f) throws Resources.NotFoundException {
        double d = f / 100.0d;
        return d3d.a(2, fwk.g(d)) + cwk.INSTANCE.d((int) d);
    }
}
