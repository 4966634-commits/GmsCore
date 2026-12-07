package com.oplus.aiunit.vision;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.vfxsdk.common.AnimatorType;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.RendPass;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(33)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u0013J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001d\u0010\u001aR\"\u0010$\u001a\u00020\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R2\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070%j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007`&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/skc;", "Lcom/oplus/aiunit/vision/ceh;", "", "r", "()V", "", "passId", "Landroid/graphics/RuntimeShader;", "y", "(I)Landroid/graphics/RuntimeShader;", "", "z", "()Ljava/util/List;", "", "stateKey", "", "isSeekMode", "Lkotlin/Function0;", "endCb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "B", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/graphics/RenderEffect;", "x", "(II)Landroid/graphics/RenderEffect;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "v", "u", "Lcom/oplus/aiunit/vision/skc;", "w", "()Lcom/oplus/aiunit/vision/skc;", "setAnimator", "(Lcom/oplus/aiunit/vision/skc;)V", "animator", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "runtimeShaderMap", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiPassShader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPassShader.kt\ncom/oplus/vfxsdk/rsview/MultiPassShader\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n13374#2,3:108\n215#3,2:111\n215#3:113\n216#3:116\n288#4,2:114\n*S KotlinDebug\n*F\n+ 1 MultiPassShader.kt\ncom/oplus/vfxsdk/rsview/MultiPassShader\n*L\n31#1:108,3\n55#1:111,2\n65#1:113\n65#1:116\n68#1:114,2\n*E\n"})
/* loaded from: classes12.dex */
public final class skc extends ceh {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public skc animator;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public HashMap<Integer, RuntimeShader> runtimeShaderMap;

    public final boolean A() {
        return this.runtimeShaderMap.size() > 1;
    }

    public void B() {
        for (Map.Entry<Integer, HashMap<String, szn<Object>>> entry : g().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            u(e92.a(this.runtimeShaderMap.get(Integer.valueOf(iIntValue))), entry.getValue());
        }
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.a
    public void a(@NotNull String stateKey, boolean isSeekMode, @Nullable Function0<Unit> endCb) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        super.a(stateKey, isSeekMode, endCb);
        m(AnimatorType.Slot);
    }

    @Override // com.oplus.aiunit.vision.ceh
    @RequiresApi(33)
    public void r() {
        RendPass[] render;
        Log.i("COE_LOGGER", getTAG() + "=>load start");
        COEData coeData = getCoeData();
        Intrinsics.checkNotNull(coeData);
        Layer[] layers = coeData.getLayers();
        if (layers != null) {
            int i = 0;
            Layer layer = (Layer) ArraysKt.getOrNull(layers, 0);
            if (layer == null || (render = layer.getRender()) == null) {
                return;
            }
            int length = render.length;
            int i2 = 0;
            while (i < length) {
                RendPass rendPass = render[i];
                Log.i("COE_LOGGER", getTAG() + "=>translate start");
                this.runtimeShaderMap.put(Integer.valueOf(i2), n(rendPass, getOptions()));
                i++;
                i2++;
            }
        }
    }

    @RequiresApi(33)
    public final RenderEffect v(int width, int height) {
        szn sznVar;
        Collection<szn<Object>> collectionValues;
        Object next;
        ArrayList arrayList = new ArrayList();
        HashMap<Integer, HashMap<String, szn<Object>>> mapG = g();
        if (this.runtimeShaderMap.size() > 1 && this.runtimeShaderMap.size() == mapG.size()) {
            for (Map.Entry<Integer, RuntimeShader> entry : this.runtimeShaderMap.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                RuntimeShader runtimeShaderA = e92.a(entry.getValue());
                if (iIntValue > 0) {
                    HashMap<String, szn<Object>> map = mapG.get(Integer.valueOf(iIntValue));
                    if (map == null || (collectionValues = map.values()) == null) {
                        sznVar = null;
                    } else {
                        Intrinsics.checkNotNull(collectionValues);
                        Iterator<T> it = collectionValues.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (Intrinsics.areEqual("UseFBO", ((szn) next).getType())) {
                                break;
                            }
                        }
                        sznVar = (szn) next;
                    }
                    if (sznVar != null && sznVar.getName() != null) {
                        runtimeShaderA.setFloatUniform(sznVar.getName() + "_size", width, height);
                        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderA, sznVar.getName());
                        Intrinsics.checkNotNullExpressionValue(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                        arrayList.add(renderEffectCreateRuntimeShaderEffect);
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        RenderEffect renderEffectA = qkc.a(arrayList.get(0));
        for (int i = 1; i < arrayList.size(); i++) {
            renderEffectA = RenderEffect.createChainEffect(qkc.a(arrayList.get(i)), renderEffectA);
            Intrinsics.checkNotNullExpressionValue(renderEffectA, "createChainEffect(...)");
            Log.d(getTAG(), "createChainEffect");
        }
        return renderEffectA;
    }

    @Override // com.oplus.vfxsdk.common.a
    @NotNull
    /* renamed from: w, reason: from getter */
    public skc getAnimator() {
        return this.animator;
    }

    @RequiresApi(33)
    @Nullable
    public final RenderEffect x(int width, int height) {
        return v(width, height);
    }

    @RequiresApi(33)
    @Nullable
    public final RuntimeShader y(int passId) {
        return e92.a(this.runtimeShaderMap.get(Integer.valueOf(passId)));
    }

    @RequiresApi(33)
    @NotNull
    public final List<RuntimeShader> z() {
        Collection<RuntimeShader> collectionValues = this.runtimeShaderMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }
}
