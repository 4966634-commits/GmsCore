package com.oplus.vfxsdk.common;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Log;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.Param;
import com.oplus.aiunit.vision.q7e;
import com.oplus.aiunit.vision.qp9;
import com.oplus.aiunit.vision.r7e;
import com.oplus.aiunit.vision.ru9;
import com.oplus.aiunit.vision.rx9;
import com.oplus.aiunit.vision.szn;
import com.oplus.aiunit.vision.w7e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001e\b&\u0018\u0000 X2\u00020\u0001:\u0001/B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJc\u0010\u0010\u001aX\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b0\u000bj6\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000f`\u000f¢\u0006\u0004\b\u0010\u0010\u0011Ja\u0010\u001c\u001a6\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\u0018\u00010\u0018j\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\u0018\u0001`\u001b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010!\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020 \u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020 \u0018\u0001`\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020 \u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020 \u0018\u0001`\u000fH\u0016¢\u0006\u0004\b&\u0010\u0011J;\u0010)\u001a.\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'\u0018\u00010\u000bj\u0016\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b)\u0010\u0011J1\u0010/\u001a\u00020\b2\u0006\u0010*\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0010\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010A\u001a\u00020;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@RB\u0010F\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020 \u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020 \u0018\u0001`\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010B\u001a\u0004\bC\u0010\u0011\"\u0004\bD\u0010ER\u0082\u0001\u0010G\u001an\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000f0\u000bj6\u0012\u0004\u0012\u00020\u0004\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000f`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010BRV\u0010N\u001a6\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\u0018\u00010\u0018j\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\u0018\u0001`\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010S\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00108\u001a\u0004\bP\u0010:\"\u0004\bQ\u0010RR\"\u0010W\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u00108\u001a\u0004\bU\u0010:\"\u0004\bV\u0010R¨\u0006Y"}, d2 = {"Lcom/oplus/vfxsdk/common/AbsAnimator;", "Lcom/oplus/vfxsdk/common/a;", "Lcom/oplus/vfxsdk/common/COEData;", "coeData", "", "layerIndex", "<init>", "(Lcom/oplus/vfxsdk/common/COEData;I)V", "", "k", "()V", "Ljava/util/HashMap;", "", "Lcom/oplus/aiunit/vision/szn;", "", "Lkotlin/collections/HashMap;", "g", "()Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/qp9;", "cb", "Landroid/animation/TimeInterpolator;", "interpolator", "", "duration", "Ljava/util/ArrayList;", "", "Lcom/oplus/aiunit/vision/ru9;", "Lkotlin/collections/ArrayList;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/qp9;Landroid/animation/TimeInterpolator;J)Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/rx9;", "update", "Lcom/oplus/vfxsdk/common/Animator;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/rx9;)Ljava/util/HashMap;", "key", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", "d", "", "Lcom/oplus/vfxsdk/common/PassParams;", "b", "stateKey", "", "isSeekMode", "Lkotlin/Function0;", "endCb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "uniformName", "f", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/szn;", "Lcom/oplus/vfxsdk/common/COEData;", "e", "()Lcom/oplus/vfxsdk/common/COEData;", "j", "I", "getLayerIndex", "()I", "Lcom/oplus/vfxsdk/common/AnimatorType;", "Lcom/oplus/vfxsdk/common/AnimatorType;", "c", "()Lcom/oplus/vfxsdk/common/AnimatorType;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/vfxsdk/common/AnimatorType;)V", "animatorType", "Ljava/util/HashMap;", "getAnimatorMap", "setAnimatorMap", "(Ljava/util/HashMap;)V", "animatorMap", "uniformMapList", "n", "Ljava/util/ArrayList;", "getDefaultPassParam", "()Ljava/util/ArrayList;", "setDefaultPassParam", "(Ljava/util/ArrayList;)V", "defaultPassParam", "o", "getParameterCount", "setParameterCount", "(I)V", "parameterCount", TtmlNode.TAG_P, "getStateAnimatorStartedCount", "setStateAnimatorStartedCount", "stateAnimatorStartedCount", "q", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbsAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsAnimator.kt\ncom/oplus/vfxsdk/common/AbsAnimator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n13374#2,2:438\n13376#2:442\n13309#2:444\n11065#2:445\n11400#2,3:446\n13310#2:449\n13309#2,2:452\n13309#2:456\n11065#2:457\n11400#2,3:458\n11065#2:461\n11400#2,3:462\n11065#2:465\n11400#2,3:466\n13310#2:469\n1855#3,2:440\n1855#3:443\n1856#3:450\n1855#3:455\n1856#3:470\n1855#3,2:471\n215#4:451\n216#4:454\n215#4:473\n216#4:475\n1#5:474\n*S KotlinDebug\n*F\n+ 1 AbsAnimator.kt\ncom/oplus/vfxsdk/common/AbsAnimator\n*L\n48#1:438,2\n48#1:442\n100#1:444\n117#1:445\n117#1:446,3\n100#1:449\n140#1:452,2\n327#1:456\n349#1:457\n349#1:458,3\n380#1:461\n380#1:462,3\n389#1:465\n389#1:466,3\n327#1:469\n52#1:440,2\n93#1:443\n93#1:450\n324#1:455\n324#1:470\n414#1:471,2\n139#1:451\n139#1:454\n425#1:473\n425#1:475\n*E\n"})
/* loaded from: classes12.dex */
public abstract class AbsAnimator implements a {

    @NotNull
    public static final String r = "AbsAnimator";

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final COEData coeData;

    /* renamed from: j, reason: from kotlin metadata */
    public final int layerIndex;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public AnimatorType animatorType;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public HashMap<String, Animator> animatorMap;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public HashMap<Integer, HashMap<String, szn<Object>>> uniformMapList;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ArrayList<Map<String, ru9<?>>> defaultPassParam;

    /* renamed from: o, reason: from kotlin metadata */
    public int parameterCount;

    /* renamed from: p, reason: from kotlin metadata */
    public int stateAnimatorStartedCount;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/vfxsdk/common/AbsAnimator$b", "Lcom/oplus/aiunit/vision/rx9;", "", "key", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Object;)V", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements rx9 {
        public final /* synthetic */ ru9<?> a;

        public b(ru9<?> ru9Var) {
            this.a = ru9Var;
        }

        @Override // com.oplus.aiunit.vision.rx9
        public void a(@NotNull String key, @NotNull Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ru9<?> ru9Var = this.a;
            if (ru9Var instanceof q7e) {
                ((q7e) ru9Var).j((Float) value);
            } else if (ru9Var instanceof w7e) {
                ((w7e) ru9Var).j((Integer) value);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/vfxsdk/common/AbsAnimator$c", "Lcom/oplus/aiunit/vision/rx9;", "", "key", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Object;)V", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c implements rx9 {
        public final /* synthetic */ qp9 a;
        public final /* synthetic */ int b;

        public c(qp9 qp9Var, int i) {
            this.a = qp9Var;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.rx9
        public void a(@NotNull String key, @NotNull Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            qp9 qp9Var = this.a;
            if (qp9Var != null) {
                qp9Var.a(Integer.valueOf(this.b), key, value);
            }
        }
    }

    public AbsAnimator(@NotNull COEData coeData, int i) {
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        this.coeData = coeData;
        this.layerIndex = i;
        this.animatorType = AnimatorType.Animator;
        this.uniformMapList = new HashMap<>();
    }

    public static /* synthetic */ ArrayList j(AbsAnimator absAnimator, qp9 qp9Var, TimeInterpolator timeInterpolator, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initStateParams");
        }
        if ((i & 1) != 0) {
            qp9Var = null;
        }
        if ((i & 2) != 0) {
            timeInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        }
        if ((i & 4) != 0) {
            j = 400;
        }
        return absAnimator.i(qp9Var, timeInterpolator, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    @Override // com.oplus.vfxsdk.common.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(@NotNull String stateKey, boolean isSeekMode, @Nullable Function0<Unit> endCb) {
        Layer[] layers;
        Layer layer;
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        Iterator it;
        int i;
        Map map;
        ru9 ru9Var;
        ObjectAnimator objectAnimator;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        final Function0<Unit> function0 = endCb;
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        Log.i("COE_LOGGER", "onTriger: " + stateKey + ", seekMode: " + isSeekMode);
        ArrayList<Map<String, ru9<?>>> arrayList = this.defaultPassParam;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (!arrayList.isEmpty()) {
                HashMap<String, Animator> mapD = d();
                if (mapD != null) {
                    Iterator<Map.Entry<String, Animator>> it2 = mapD.entrySet().iterator();
                    while (it2.hasNext()) {
                        it2.next().getValue().stop();
                    }
                }
                COEData cOEData = this.coeData;
                if (cOEData == null || (layers = cOEData.getLayers()) == null || (layer = (Layer) ArraysKt.getOrNull(layers, this.layerIndex)) == null || (params = layer.getParams()) == null || (passParamsArr = params.get(stateKey)) == null) {
                    return;
                }
                int i2 = 0;
                this.stateAnimatorStartedCount = 0;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = ArraysKt.withIndex(passParamsArr).iterator();
                while (it3.hasNext()) {
                    IndexedValue indexedValue = (IndexedValue) it3.next();
                    int index = indexedValue.getIndex();
                    PassParams passParams = (PassParams) indexedValue.component2();
                    final Ref.IntRef intRef = new Ref.IntRef();
                    final Ref.IntRef intRef2 = new Ref.IntRef();
                    UniformValue[] uniformPrams = passParams.getUniformPrams();
                    int length = uniformPrams.length;
                    int i3 = i2;
                    while (i3 < length) {
                        UniformValue uniformValue = uniformPrams[i3];
                        ArrayList<Map<String, ru9<?>>> arrayList3 = this.defaultPassParam;
                        if (arrayList3 == null || (map = (Map) CollectionsKt.getOrNull(arrayList3, index)) == null || (ru9Var = (ru9) map.get(uniformValue.getName())) == null) {
                            it = it3;
                            i = i2;
                        } else {
                            if (function0 != null) {
                                ru9Var.b(new Function0<Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$onTriger$2$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        Ref.IntRef intRef3 = intRef2;
                                        int i4 = intRef3.element + 1;
                                        intRef3.element = i4;
                                        if (i4 == intRef.element) {
                                            function0.invoke();
                                        }
                                    }
                                });
                            }
                            i = i2;
                            it = it3;
                            if (uniformValue.getDuration() < 10) {
                                if (ru9Var instanceof q7e) {
                                    Object obj = uniformValue.getValues()[i];
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                                    ((q7e) ru9Var).j((Float) obj);
                                } else if (ru9Var instanceof w7e) {
                                    Object obj2 = uniformValue.getValues()[i];
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    ((w7e) ru9Var).j((Integer) obj2);
                                } else if (ru9Var instanceof r7e) {
                                    r7e r7eVar = (r7e) ru9Var;
                                    Object[] values = uniformValue.getValues();
                                    ArrayList arrayList4 = new ArrayList(values.length);
                                    int length2 = values.length;
                                    int i4 = i;
                                    while (i4 < length2) {
                                        Object[] objArr = values;
                                        Object obj3 = objArr[i4];
                                        if (obj3 instanceof Integer) {
                                            fFloatValue3 = ((Number) obj3).intValue();
                                        } else {
                                            if (!(obj3 instanceof Float)) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue3 = ((Number) obj3).floatValue();
                                        }
                                        arrayList4.add(Float.valueOf(fFloatValue3));
                                        i4++;
                                        values = objArr;
                                    }
                                    r7eVar.j(CollectionsKt.toFloatArray(arrayList4));
                                } else {
                                    continue;
                                }
                            } else if (ru9Var instanceof q7e) {
                                if (isSeekMode) {
                                    Object obj4 = uniformValue.getValues()[i];
                                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                                    ((q7e) ru9Var).j((Float) obj4);
                                } else {
                                    Object obj5 = uniformValue.getValues()[i];
                                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Float");
                                    objectAnimator = ((q7e) ru9Var).e((Float) obj5).getObjectAnimator();
                                    if (objectAnimator != null) {
                                        intRef.element++;
                                        this.stateAnimatorStartedCount++;
                                        objectAnimator.setInterpolator(new PathInterpolator(uniformValue.getBezier()[i].floatValue(), uniformValue.getBezier()[1].floatValue(), uniformValue.getBezier()[2].floatValue(), uniformValue.getBezier()[3].floatValue()));
                                        objectAnimator.setDuration(uniformValue.getDuration());
                                        objectAnimator.setStartDelay(uniformValue.getDelay());
                                        arrayList2.add(objectAnimator);
                                    }
                                }
                            } else if (!(ru9Var instanceof w7e)) {
                                if (!(ru9Var instanceof r7e)) {
                                    objectAnimator = null;
                                } else if (isSeekMode) {
                                    r7e r7eVar2 = (r7e) ru9Var;
                                    Object[] values2 = uniformValue.getValues();
                                    ArrayList arrayList5 = new ArrayList(values2.length);
                                    int length3 = values2.length;
                                    int i5 = i;
                                    while (i5 < length3) {
                                        Object obj6 = values2[i5];
                                        Object[] objArr2 = values2;
                                        if (obj6 instanceof Integer) {
                                            fFloatValue2 = ((Number) obj6).intValue();
                                        } else {
                                            if (!(obj6 instanceof Float)) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue2 = ((Number) obj6).floatValue();
                                        }
                                        arrayList5.add(Float.valueOf(fFloatValue2));
                                        i5++;
                                        values2 = objArr2;
                                    }
                                    r7eVar2.j(CollectionsKt.toFloatArray(arrayList5));
                                } else {
                                    r7e r7eVar3 = (r7e) ru9Var;
                                    Object[] values3 = uniformValue.getValues();
                                    ArrayList arrayList6 = new ArrayList(values3.length);
                                    int length4 = values3.length;
                                    int i6 = i;
                                    while (i6 < length4) {
                                        Object[] objArr3 = values3;
                                        Object obj7 = objArr3[i6];
                                        if (obj7 instanceof Integer) {
                                            fFloatValue = ((Number) obj7).intValue();
                                        } else {
                                            if (!(obj7 instanceof Float)) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue = ((Number) obj7).floatValue();
                                        }
                                        arrayList6.add(Float.valueOf(fFloatValue));
                                        i6++;
                                        values3 = objArr3;
                                    }
                                    objectAnimator = r7eVar3.e(CollectionsKt.toFloatArray(arrayList6)).getObjectAnimator();
                                }
                                if (objectAnimator != null) {
                                }
                            } else if (isSeekMode) {
                                Object obj8 = uniformValue.getValues()[i];
                                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
                                ((w7e) ru9Var).j((Integer) obj8);
                            } else {
                                Object obj9 = uniformValue.getValues()[i];
                                Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Int");
                                objectAnimator = ((w7e) ru9Var).e((Integer) obj9).getObjectAnimator();
                                if (objectAnimator != null) {
                                }
                            }
                        }
                        i3++;
                        i2 = i;
                        function0 = endCb;
                        it3 = it;
                    }
                    function0 = endCb;
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    ((ObjectAnimator) it4.next()).start();
                }
                if (!isSeekMode || endCb == null) {
                    return;
                }
                endCb.invoke();
                return;
            }
        }
        Log.w("COE_LOGGER", "onTriger defaultPassParam is null");
    }

    @Nullable
    public HashMap<String, PassParams[]> b() {
        Layer[] layers;
        Layer layer;
        COEData cOEData = this.coeData;
        if (cOEData == null || (layers = cOEData.getLayers()) == null || (layer = (Layer) ArraysKt.getOrNull(layers, this.layerIndex)) == null) {
            return null;
        }
        return layer.getParams();
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AnimatorType getAnimatorType() {
        return this.animatorType;
    }

    @Nullable
    public HashMap<String, Animator> d() {
        return this.animatorMap;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final COEData getCoeData() {
        return this.coeData;
    }

    @Nullable
    public szn<Object> f(@NotNull String uniformName) {
        Intrinsics.checkNotNullParameter(uniformName, "uniformName");
        for (Map.Entry<Integer, HashMap<String, szn<Object>>> entry : this.uniformMapList.entrySet()) {
            entry.getKey().intValue();
            szn<Object> sznVar = entry.getValue().get(uniformName);
            if (sznVar != null) {
                return sznVar;
            }
        }
        return null;
    }

    @NotNull
    public final HashMap<Integer, HashMap<String, szn<Object>>> g() {
        return this.uniformMapList;
    }

    @Nullable
    public HashMap<String, Animator> h(@Nullable rx9 update) {
        Layer layer;
        HashMap<String, AnimatorValue> animParams;
        this.animatorMap = new HashMap<>();
        Layer[] layers = this.coeData.getLayers();
        if (layers != null && (layer = (Layer) ArraysKt.getOrNull(layers, this.layerIndex)) != null && (animParams = layer.getAnimParams()) != null) {
            for (Map.Entry<String, AnimatorValue> entry : animParams.entrySet()) {
                for (AnimLine animLine : entry.getValue().getAnimLines()) {
                    String name = animLine.getName();
                    ArrayList<Map<String, ru9<?>>> arrayList = this.defaultPassParam;
                    Iterable<IndexedValue> iterableWithIndex = arrayList != null ? CollectionsKt.withIndex(arrayList) : null;
                    Intrinsics.checkNotNull(iterableWithIndex);
                    boolean z = false;
                    for (IndexedValue indexedValue : iterableWithIndex) {
                        indexedValue.getIndex();
                        Iterator it = ((Map) indexedValue.component2()).entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            String str = (String) entry2.getKey();
                            ru9 ru9Var = (ru9) entry2.getValue();
                            if (Intrinsics.areEqual(str, name)) {
                                animLine.setUpdate(new b(ru9Var));
                                z = true;
                                break;
                            }
                        }
                        if (z) {
                            break;
                        }
                    }
                    Log.i("COE_LOGGER", r + "=>" + name + ", updatedFind " + z);
                    if (!z) {
                        animLine.setUpdate(update);
                    }
                }
                Animator animator = new Animator(entry.getValue());
                HashMap<String, Animator> map = this.animatorMap;
                Intrinsics.checkNotNull(map);
                map.put(entry.getKey(), animator);
            }
        }
        return this.animatorMap;
    }

    @Nullable
    public final ArrayList<Map<String, ru9<?>>> i(@Nullable qp9 cb, @NotNull TimeInterpolator interpolator, long duration) {
        Layer layer;
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        Iterator it;
        int i;
        int i2;
        float fFloatValue;
        TimeInterpolator interpolator2 = interpolator;
        Intrinsics.checkNotNullParameter(interpolator2, "interpolator");
        this.defaultPassParam = new ArrayList<>();
        Layer[] layers = this.coeData.getLayers();
        if (layers != null && (layer = (Layer) ArraysKt.getOrNull(layers, this.layerIndex)) != null && (params = layer.getParams()) != null && (passParamsArr = params.get("default")) != null) {
            Iterator it2 = ArraysKt.withIndex(passParamsArr).iterator();
            while (it2.hasNext()) {
                IndexedValue indexedValue = (IndexedValue) it2.next();
                int index = indexedValue.getIndex();
                PassParams passParams = (PassParams) indexedValue.component2();
                c cVar = new c(cb, index);
                HashMap map = new HashMap();
                UniformValue[] uniformPrams = passParams.getUniformPrams();
                int length = uniformPrams.length;
                int i3 = 0;
                while (i3 < length) {
                    UniformValue uniformValue = uniformPrams[i3];
                    if (Intrinsics.areEqual(uniformValue.getType(), TypedValues.Custom.S_FLOAT)) {
                        int i4 = i3;
                        String name = uniformValue.getName();
                        Object obj = uniformValue.getValues()[0];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                        it = it2;
                        i2 = i4;
                        i = length;
                        new Param(name, (Float) obj, interpolator2, duration, 0L, 16, null);
                        String name2 = uniformValue.getName();
                        String name3 = uniformValue.getName();
                        Object obj2 = uniformValue.getValues()[0];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                        map.put(name2, new q7e(new Param(name3, (Float) obj2, new PathInterpolator(uniformValue.getBezier()[0].floatValue(), uniformValue.getBezier()[1].floatValue(), uniformValue.getBezier()[2].floatValue(), uniformValue.getBezier()[3].floatValue()), uniformValue.getDuration(), 0L, 16, null), cVar));
                    } else {
                        it = it2;
                        i = length;
                        i2 = i3;
                        if (Intrinsics.areEqual(uniformValue.getType(), "int")) {
                            String name4 = uniformValue.getName();
                            Object obj3 = uniformValue.getValues()[0];
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                            new Param(name4, (Integer) obj3, interpolator, duration, 0L, 16, null);
                            String name5 = uniformValue.getName();
                            String name6 = uniformValue.getName();
                            Object obj4 = uniformValue.getValues()[0];
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                            map.put(name5, new w7e(new Param(name6, (Integer) obj4, interpolator, duration, 0L, 16, null), cVar));
                        } else if (Intrinsics.areEqual(uniformValue.getType(), "Vec2") || Intrinsics.areEqual(uniformValue.getType(), "Vec3") || Intrinsics.areEqual(uniformValue.getType(), "Vec4") || Intrinsics.areEqual(uniformValue.getType(), "Color")) {
                            Log.i("COE_LOGGER", "animator: " + uniformValue.getName() + ": " + uniformValue.getValues());
                            String name7 = uniformValue.getName();
                            Object[] values = uniformValue.getValues();
                            ArrayList arrayList = new ArrayList(values.length);
                            int length2 = values.length;
                            for (int i5 = 0; i5 < length2; i5++) {
                                Object obj5 = values[i5];
                                if (obj5 instanceof Integer) {
                                    fFloatValue = ((Number) obj5).intValue();
                                } else {
                                    if (!(obj5 instanceof Float)) {
                                        throw new IllegalArgumentException("cannot convert");
                                    }
                                    fFloatValue = ((Number) obj5).floatValue();
                                }
                                arrayList.add(Float.valueOf(fFloatValue));
                            }
                            map.put(uniformValue.getName(), new r7e(new Param(name7, CollectionsKt.toFloatArray(arrayList), new PathInterpolator(uniformValue.getBezier()[0].floatValue(), uniformValue.getBezier()[1].floatValue(), uniformValue.getBezier()[2].floatValue(), uniformValue.getBezier()[3].floatValue()), duration, 0L, 16, null), cVar));
                        }
                    }
                    i3 = i2 + 1;
                    interpolator2 = interpolator;
                    length = i;
                    it2 = it;
                }
                Iterator it3 = it2;
                this.parameterCount += map.size();
                ArrayList<Map<String, ru9<?>>> arrayList2 = this.defaultPassParam;
                if (arrayList2 != null) {
                    arrayList2.add(map);
                }
                interpolator2 = interpolator;
                it2 = it3;
            }
        }
        return this.defaultPassParam;
    }

    public void k() {
        RendPass[] render;
        int i;
        boolean z;
        int i2 = 3;
        boolean z2 = true;
        Layer[] layers = this.coeData.getLayers();
        Layer layer = layers != null ? (Layer) ArraysKt.getOrNull(layers, this.layerIndex) : null;
        if (layer == null || (render = layer.getRender()) == null) {
            return;
        }
        int length = render.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            RendPass rendPass = render[i3];
            int i5 = i4 + 1;
            Log.d(r, "initUniformMap id:" + i4);
            HashMap<String, szn<Object>> map = new HashMap<>();
            this.uniformMapList.put(Integer.valueOf(i4), map);
            Set<String> setKeySet = rendPass.getUniforms().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                Uniform uniform = rendPass.getUniforms().get((String) it.next());
                if (uniform != null) {
                    szn<Object> sznVar = new szn<>();
                    sznVar.g(uniform.getName());
                    sznVar.i(uniform.getType());
                    sznVar.h(i4);
                    if (Intrinsics.areEqual(uniform.getName(), "iResolution") || Intrinsics.areEqual(uniform.getType(), "UseFBO") || Intrinsics.areEqual(uniform.getType(), "FBO") || Intrinsics.areEqual(uniform.getType(), "Texture")) {
                        i = i2;
                        z = z2;
                    } else if (Intrinsics.areEqual(uniform.getType(), "Color") || Intrinsics.areEqual(uniform.getType(), "Vec4")) {
                        z = z2;
                        float x = uniform.getX();
                        float y = uniform.getY();
                        float z3 = uniform.getZ();
                        float w = uniform.getW();
                        i = i2;
                        float[] fArr = new float[4];
                        fArr[0] = x;
                        fArr[z ? 1 : 0] = y;
                        fArr[2] = z3;
                        fArr[i] = w;
                        sznVar.l(fArr);
                    } else {
                        if (Intrinsics.areEqual(uniform.getType(), "Vec3")) {
                            float x2 = uniform.getX();
                            float y2 = uniform.getY();
                            float z4 = uniform.getZ();
                            z = z2;
                            float[] fArr2 = new float[i2];
                            fArr2[0] = x2;
                            fArr2[z ? 1 : 0] = y2;
                            fArr2[2] = z4;
                            sznVar.l(fArr2);
                        } else {
                            z = z2;
                            if (Intrinsics.areEqual(uniform.getType(), "Vec2")) {
                                float x3 = uniform.getX();
                                float y3 = uniform.getY();
                                float[] fArr3 = new float[2];
                                fArr3[0] = x3;
                                fArr3[z ? 1 : 0] = y3;
                                sznVar.l(fArr3);
                            } else if (Intrinsics.areEqual(uniform.getType(), "Range")) {
                                Object value = uniform.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Float");
                                sznVar.l((Float) value);
                            } else if (Intrinsics.areEqual(uniform.getType(), TypedValues.Custom.S_FLOAT)) {
                                Object value2 = uniform.getValue();
                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                                sznVar.l((Float) value2);
                            } else if (Intrinsics.areEqual(uniform.getType(), "int")) {
                                Object value3 = uniform.getValue();
                                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Int");
                                sznVar.l((Integer) value3);
                            }
                        }
                        i = i2;
                    }
                    map.put(uniform.getName(), sznVar);
                } else {
                    i = i2;
                    z = z2;
                }
                z2 = z;
                i2 = i;
            }
            i3++;
            i4 = i5;
        }
    }

    public void l(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.animatorType = AnimatorType.Animator;
        HashMap<String, Animator> mapD = d();
        if (mapD != null) {
            for (Map.Entry<String, Animator> entry : mapD.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), key)) {
                    entry.getValue().play();
                    return;
                }
            }
        }
    }

    public final void m(@NotNull AnimatorType animatorType) {
        Intrinsics.checkNotNullParameter(animatorType, "<set-?>");
        this.animatorType = animatorType;
    }
}
