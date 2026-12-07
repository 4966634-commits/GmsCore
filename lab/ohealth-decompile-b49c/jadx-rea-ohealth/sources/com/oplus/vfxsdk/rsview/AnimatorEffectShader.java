package com.oplus.vfxsdk.rsview;

import android.graphics.RuntimeShader;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.fitness.zzie;
import com.oplus.aiunit.vision.RuntimeShaderOptions;
import com.oplus.aiunit.vision.ceh;
import com.oplus.aiunit.vision.szn;
import com.oplus.vfxsdk.common.AnimatorType;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.RendPass;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(33)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J_\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001cj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001d\"\u0004\b\u0000\u0010\u0018\"\u000e\b\u0001\u0010\u001b*\b\u0012\u0004\u0012\u00020\u001a0\u0019*\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001cj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0017¢\u0006\u0004\b \u0010\fJ\u001f\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\fR>\u0010'\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u001cj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019`\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010(R\"\u0010/\u001a\u00020\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.RC\u00103\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u001cj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019`\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/oplus/vfxsdk/rsview/AnimatorEffectShader;", "Lcom/oplus/aiunit/vision/ceh;", "Lcom/oplus/vfxsdk/common/COEData;", "coeData", "", "layerIndex", "Lcom/oplus/aiunit/vision/deh;", "options", "<init>", "(Lcom/oplus/vfxsdk/common/COEData;ILcom/oplus/aiunit/vision/deh;)V", "", "r", "()V", "Landroid/graphics/RuntimeShader;", "x", "()Landroid/graphics/RuntimeShader;", "", "stateKey", "", "isSeekMode", "Lkotlin/Function0;", "endCb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "K", "Lcom/oplus/aiunit/vision/szn;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "v", "(Ljava/util/HashMap;)Ljava/util/HashMap;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "uniformName", "f", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/szn;", "z", "u", "Ljava/util/HashMap;", "uniformsMapSync", "Landroid/graphics/RuntimeShader;", "mEffectShader", "w", "Lcom/oplus/vfxsdk/rsview/AnimatorEffectShader;", "()Lcom/oplus/vfxsdk/rsview/AnimatorEffectShader;", "setAnimator", "(Lcom/oplus/vfxsdk/rsview/AnimatorEffectShader;)V", "animator", "Lkotlin/Lazy;", "y", "()Ljava/util/HashMap;", "uniformsMap", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatorEffectShader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatorEffectShader.kt\ncom/oplus/vfxsdk/rsview/AnimatorEffectShader\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,172:1\n13309#2,2:173\n215#3,2:175\n*S KotlinDebug\n*F\n+ 1 AnimatorEffectShader.kt\ncom/oplus/vfxsdk/rsview/AnimatorEffectShader\n*L\n39#1:173,2\n67#1:175,2\n*E\n"})
/* loaded from: classes12.dex */
public final class AnimatorEffectShader extends ceh {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public HashMap<String, szn<Object>> uniformsMapSync;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public RuntimeShader mEffectShader;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public AnimatorEffectShader animator;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy uniformsMap;

    public /* synthetic */ AnimatorEffectShader(COEData cOEData, int i, RuntimeShaderOptions runtimeShaderOptions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cOEData, (i2 & 2) != 0 ? 0 : i, runtimeShaderOptions);
    }

    @RequiresApi(33)
    public void A() {
        u(getMEffectShader(), y());
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.a
    public void a(@NotNull String stateKey, boolean isSeekMode, @Nullable Function0<Unit> endCb) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        super.a(stateKey, isSeekMode, endCb);
        if (getAnimatorType() == AnimatorType.Animator) {
            z();
        }
        m(AnimatorType.Slot);
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator
    @Nullable
    public szn<Object> f(@NotNull String uniformName) {
        Intrinsics.checkNotNullParameter(uniformName, "uniformName");
        return y().get(uniformName);
    }

    @Override // com.oplus.aiunit.vision.ceh
    @RequiresApi(33)
    public void r() {
        Layer layer;
        RendPass[] render;
        Layer layer2;
        RendPass[] render2;
        Log.i("COE_LOGGER", getTAG() + "=>load start");
        COEData coeData = getCoeData();
        Intrinsics.checkNotNull(coeData);
        Layer[] layers = coeData.getLayers();
        Integer numValueOf = (layers == null || (layer2 = (Layer) ArraysKt.getOrNull(layers, 0)) == null || (render2 = layer2.getRender()) == null) ? null : Integer.valueOf(render2.length);
        if (numValueOf != null) {
            numValueOf.intValue();
        }
        COEData coeData2 = getCoeData();
        Intrinsics.checkNotNull(coeData2);
        Layer[] layers2 = coeData2.getLayers();
        if (layers2 == null || (layer = (Layer) ArraysKt.getOrNull(layers2, 0)) == null || (render = layer.getRender()) == null) {
            return;
        }
        for (RendPass rendPass : render) {
            Log.i("COE_LOGGER", getTAG() + "=>translate start");
            Log.d(getTAG(), "haitest options:" + getOptions());
            this.mEffectShader = n(rendPass, getOptions());
        }
    }

    @NotNull
    public final <K, V extends szn<Object>> HashMap<K, V> v(@NotNull HashMap<K, V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        zzie zzieVar = (HashMap<K, V>) new HashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            szn sznVarA = entry.getValue().a();
            Intrinsics.checkNotNull(sznVarA, "null cannot be cast to non-null type V of com.oplus.vfxsdk.rsview.AnimatorEffectShader.deepCopy$lambda$2$lambda$1");
            zzieVar.put(key, sznVarA);
        }
        return zzieVar;
    }

    @Override // com.oplus.vfxsdk.common.a
    @NotNull
    /* renamed from: w, reason: from getter */
    public AnimatorEffectShader getAnimator() {
        return this.animator;
    }

    @RequiresApi(33)
    @Nullable
    /* renamed from: x, reason: from getter */
    public final RuntimeShader getMEffectShader() {
        return this.mEffectShader;
    }

    public final HashMap<String, szn<Object>> y() {
        return (HashMap) this.uniformsMap.getValue();
    }

    public final void z() {
        this.uniformsMapSync = v(y());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatorEffectShader(@NotNull COEData coeData, int i, @NotNull RuntimeShaderOptions options) {
        super(coeData, i, options);
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        Intrinsics.checkNotNullParameter(options, "options");
        this.uniformsMapSync = new HashMap<>();
        this.animator = this;
        this.uniformsMap = LazyKt.lazy(new Function0<HashMap<String, szn<Object>>>() { // from class: com.oplus.vfxsdk.rsview.AnimatorEffectShader$uniformsMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<String, szn<Object>> invoke() {
                HashMap<String, szn<Object>> map = this.this$0.g().get(0);
                Intrinsics.checkNotNull(map);
                return map;
            }
        });
        o();
    }
}
