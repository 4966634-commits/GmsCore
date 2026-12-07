package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.vfxsdk.common.AbsAnimator;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.Uniform;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(33)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0005¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\rJ3\u0010\u0014\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0012\"\u00028\u0000H\u0017¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162.\u0010\u001b\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00190\u0018j\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0019`\u001aH\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002H\u0004¢\u0006\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010+\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/ceh;", "Lcom/oplus/vfxsdk/common/AbsAnimator;", "", "Lcom/oplus/vfxsdk/common/COEData;", "coeData", "", "layerIndex", "Lcom/oplus/aiunit/vision/deh;", "options", "<init>", "(Lcom/oplus/vfxsdk/common/COEData;ILcom/oplus/aiunit/vision/deh;)V", "", "o", "()V", "r", ExifInterface.GPS_DIRECTION_TRUE, "", "paraName", "", "value", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;[Ljava/lang/Object;)V", "Landroid/graphics/RuntimeShader;", "shader", "Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/szn;", "Lkotlin/collections/HashMap;", "uniformsMap", "u", "(Landroid/graphics/RuntimeShader;Ljava/util/HashMap;)V", "Lcom/oplus/vfxsdk/common/RendPass;", "passData", "n", "(Lcom/oplus/vfxsdk/common/RendPass;Lcom/oplus/aiunit/vision/deh;)Landroid/graphics/RuntimeShader;", "key", "t", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/oplus/aiunit/vision/deh;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/deh;", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "TAG", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRuntimeShaderAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,273:1\n215#2:274\n215#2,2:275\n216#2:277\n1855#3:278\n731#3,9:279\n1856#3:290\n37#4,2:288\n*S KotlinDebug\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator\n*L\n32#1:274\n33#1:275,2\n32#1:277\n143#1:278\n169#1:279,9\n143#1:290\n169#1:288,2\n*E\n"})
/* loaded from: classes12.dex */
public abstract class ceh extends AbsAnimator {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final RuntimeShaderOptions options;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/ceh$a", "Lcom/oplus/aiunit/vision/rx9;", "", "key", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Object;)V", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRuntimeShaderAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator$doInit$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,273:1\n11115#2:274\n11450#2,3:275\n37#3,2:278\n*S KotlinDebug\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator$doInit$1$1$1\n*L\n41#1:274\n41#1:275,3\n41#1:278,2\n*E\n"})
    public static final class a implements rx9 {
        public final /* synthetic */ szn<Object> a;
        public final /* synthetic */ ceh b;

        public a(szn<Object> sznVar, ceh cehVar) {
            this.a = sznVar;
            this.b = cehVar;
        }

        @Override // com.oplus.aiunit.vision.rx9
        @RequiresApi(33)
        public void a(@NotNull String key, @NotNull Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            if (!Intrinsics.areEqual(this.a.getType(), "Vec2") && !Intrinsics.areEqual(this.a.getType(), "Vec3") && !Intrinsics.areEqual(this.a.getType(), "Vec4") && !Intrinsics.areEqual(this.a.getType(), "Color")) {
                this.b.s(key, Boolean.TRUE, value);
                return;
            }
            ceh cehVar = this.b;
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(Boolean.TRUE);
            float[] fArr = (float[]) value;
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f : fArr) {
                Intrinsics.checkNotNull(Float.valueOf(f), "null cannot be cast to non-null type kotlin.Any");
                arrayList.add(Float.valueOf(f));
            }
            spreadBuilder.addSpread(arrayList.toArray(new Object[0]));
            cehVar.s(key, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/ceh$b", "Lcom/oplus/aiunit/vision/qp9;", "", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Ljava/lang/Object;)V", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements qp9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.qp9
        public void a(@NotNull Object... value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Object obj = value[2];
            if ((obj instanceof Float) || (obj instanceof Integer)) {
                ceh cehVar = ceh.this;
                Object obj2 = value[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                cehVar.s((String) obj2, value[2]);
                return;
            }
            if (obj instanceof float[]) {
                ceh cehVar2 = ceh.this;
                Object obj3 = value[1];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = value[2];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.FloatArray");
                Float[] typedArray = ArraysKt.toTypedArray((float[]) obj4);
                cehVar2.s((String) obj3, Arrays.copyOf(typedArray, typedArray.length));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/ceh$c", "Lcom/oplus/aiunit/vision/rx9;", "", "key", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Object;)V", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c implements rx9 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.rx9
        @RequiresApi(33)
        public void a(@NotNull String key, @NotNull Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ceh.this.t(key, value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ceh(@NotNull COEData coeData, int i, @NotNull RuntimeShaderOptions options) {
        super(coeData, i);
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
    }

    @RequiresApi(33)
    @NotNull
    public final RuntimeShader n(@NotNull RendPass passData, @NotNull RuntimeShaderOptions options) {
        Bitmap bitmapDecodeByteArray;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(passData, "passData");
        Intrinsics.checkNotNullParameter(options, "options");
        Log.i(getTAG(), getTAG() + "=>translate start");
        mj8.a();
        RuntimeShader runtimeShaderA = lj8.a(c92.INSTANCE.c(passData.getFs(), options.getAlphaPreMultiplied()));
        Log.i(getTAG(), getTAG() + "=>translate end");
        Set<String> setKeySet = passData.getUniforms().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            Uniform uniform = passData.getUniforms().get((String) it.next());
            if (uniform != null) {
                Log.i(getTAG(), "Uniform name:" + uniform.getName() + ", type:" + uniform.getType() + ", value:" + uniform.getValue() + ", x:" + uniform.getX() + ", y:" + uniform.getY());
                if (!Intrinsics.areEqual(uniform.getName(), "u_resolution")) {
                    if (Intrinsics.areEqual(uniform.getType(), "Texture")) {
                        if (uniform.getValue() != null) {
                            Integer wrapMode = uniform.getWrapMode();
                            Shader.TileMode tileMode = (wrapMode != null && wrapMode.intValue() == 10497) ? Shader.TileMode.REPEAT : (wrapMode != null && wrapMode.intValue() == 33648) ? Shader.TileMode.MIRROR : (wrapMode != null && wrapMode.intValue() == 33071) ? Shader.TileMode.CLAMP : (wrapMode != null && wrapMode.intValue() == 33069) ? Shader.TileMode.DECAL : Shader.TileMode.REPEAT;
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            if (options.getUseHardwareBitmap()) {
                                options2.inPreferredConfig = Bitmap.Config.HARDWARE;
                                Log.d(getTAG(), "create HardwareBitmap");
                            }
                            if (uniform.getValue() instanceof String) {
                                Object value = uniform.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                                List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split((String) value, 0);
                                if (listSplit.isEmpty()) {
                                    listEmptyList = CollectionsKt.emptyList();
                                    byte[] bArrDecode = Base64.decode(((String[]) listEmptyList.toArray(new String[0]))[1], 0);
                                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options2);
                                } else {
                                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                                    while (listIterator.hasPrevious()) {
                                        if (listIterator.previous().length() != 0) {
                                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                    listEmptyList = CollectionsKt.emptyList();
                                    byte[] bArrDecode2 = Base64.decode(((String[]) listEmptyList.toArray(new String[0]))[1], 0);
                                    Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
                                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length, options2);
                                }
                            } else if (uniform.getValue() instanceof ByteBuffer) {
                                Object value2 = uniform.getValue();
                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type java.nio.ByteBuffer");
                                ByteBuffer byteBuffer = (ByteBuffer) value2;
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity(), options2);
                            } else {
                                bitmapDecodeByteArray = null;
                            }
                            if (bitmapDecodeByteArray != null) {
                                if (options.getEnableFlipBitmap() && uniform.getFlip()) {
                                    bitmapDecodeByteArray = kn1.INSTANCE.a(bitmapDecodeByteArray, true);
                                }
                                runtimeShaderA.setInputShader(uniform.getName(), new BitmapShader(bitmapDecodeByteArray, tileMode, tileMode));
                                runtimeShaderA.setFloatUniform(uniform.getName() + "_size", bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                            }
                        }
                    } else if (Intrinsics.areEqual(uniform.getType(), "Color") || Intrinsics.areEqual(uniform.getType(), "Vec4")) {
                        runtimeShaderA.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY(), uniform.getZ(), uniform.getW());
                    } else if (Intrinsics.areEqual(uniform.getType(), "Vec3")) {
                        runtimeShaderA.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY(), uniform.getZ());
                    } else if (Intrinsics.areEqual(uniform.getType(), "Vec2")) {
                        runtimeShaderA.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY());
                    } else if (Intrinsics.areEqual(uniform.getType(), "Range")) {
                        if (uniform.getValue() instanceof Float) {
                            String name = uniform.getName();
                            Object value3 = uniform.getValue();
                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Float");
                            runtimeShaderA.setFloatUniform(name, ((Float) value3).floatValue());
                        }
                    } else if (Intrinsics.areEqual(uniform.getType(), TypedValues.Custom.S_FLOAT)) {
                        String name2 = uniform.getName();
                        Object value4 = uniform.getValue();
                        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Float");
                        runtimeShaderA.setFloatUniform(name2, ((Float) value4).floatValue());
                    } else if (Intrinsics.areEqual(uniform.getType(), "int")) {
                        String name3 = uniform.getName();
                        Object value5 = uniform.getValue();
                        Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Int");
                        runtimeShaderA.setIntUniform(name3, ((Integer) value5).intValue());
                    }
                }
            }
        }
        runtimeShaderA.setFloatUniform("u_matResolution", new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Log.i(getTAG(), getTAG() + "=>setUniform end");
        return runtimeShaderA;
    }

    @RequiresApi(33)
    public final void o() {
        k();
        for (Map.Entry<Integer, HashMap<String, szn<Object>>> entry : g().entrySet()) {
            entry.getKey().intValue();
            for (Map.Entry<String, szn<Object>> entry2 : entry.getValue().entrySet()) {
                entry2.getKey();
                szn<Object> value = entry2.getValue();
                value.j(new a(value, this));
            }
        }
        r();
        Log.d(getTAG(), "initUniformMap passSize:" + g().size());
        AbsAnimator.j(this, new b(), null, 0L, 6, null);
        h(new c());
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final RuntimeShaderOptions getOptions() {
        return this.options;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    public abstract void r();

    /* JADX WARN: Multi-variable type inference failed */
    @RequiresApi(33)
    public <T> void s(@Nullable String paraName, @NotNull T... value) {
        szn<Object> sznVarF;
        Intrinsics.checkNotNullParameter(value, "value");
        if (paraName == null || (sznVarF = f(paraName)) == null) {
            return;
        }
        sznVarF.k(true);
        int length = value.length;
        if (length != 0) {
            int i = 0;
            if (length == 1) {
                Object[] objArr = value[0];
                Intrinsics.checkNotNull(objArr, "null cannot be cast to non-null type kotlin.Any");
                sznVarF.l(objArr);
                return;
            }
            Object[] objArr2 = value[0];
            if (objArr2 instanceof Integer) {
                int[] iArr = new int[value.length];
                int length2 = value.length;
                while (i < length2) {
                    Object[] objArr3 = value[i];
                    Intrinsics.checkNotNull(objArr3, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i] = ((Integer) objArr3).intValue();
                    i++;
                }
                sznVarF.l(iArr);
                return;
            }
            if (objArr2 instanceof Float) {
                float[] fArr = new float[value.length];
                int length3 = value.length;
                while (i < length3) {
                    Object[] objArr4 = value[i];
                    Intrinsics.checkNotNull(objArr4, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i] = ((Float) objArr4).floatValue();
                    i++;
                }
                sznVarF.l(fArr);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void t(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        List listSplit$default = StringsKt.split$default((CharSequence) key, new String[]{"**_**"}, false, 0, 6, (Object) null);
        szn<Object> sznVarF = f((String) listSplit$default.get(0));
        if (sznVarF == null) {
            return;
        }
        sznVarF.k(true);
        String str = listSplit$default.size() > 1 ? (String) listSplit$default.get(1) : "";
        int iHashCode = str.hashCode();
        if (iHashCode == 0) {
            if (str.equals("")) {
                sznVarF.l(value);
                return;
            }
            return;
        }
        switch (iHashCode) {
            case 119:
                if (str.equals("w")) {
                    Object objF = sznVarF.f();
                    Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.FloatArray");
                    float[] fArr = (float[]) objF;
                    fArr[3] = ((Float) value).floatValue();
                    sznVarF.l(fArr);
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    Object objF2 = sznVarF.f();
                    Intrinsics.checkNotNull(objF2, "null cannot be cast to non-null type kotlin.FloatArray");
                    float[] fArr2 = (float[]) objF2;
                    fArr2[0] = ((Float) value).floatValue();
                    sznVarF.l(fArr2);
                    break;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    Object objF3 = sznVarF.f();
                    Intrinsics.checkNotNull(objF3, "null cannot be cast to non-null type kotlin.FloatArray");
                    float[] fArr3 = (float[]) objF3;
                    fArr3[1] = ((Float) value).floatValue();
                    sznVarF.l(fArr3);
                    break;
                }
                break;
            case 122:
                if (str.equals("z")) {
                    Object objF4 = sznVarF.f();
                    Intrinsics.checkNotNull(objF4, "null cannot be cast to non-null type kotlin.FloatArray");
                    float[] fArr4 = (float[]) objF4;
                    fArr4[2] = ((Float) value).floatValue();
                    sznVarF.l(fArr4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    @RequiresApi(33)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(@Nullable RuntimeShader shader, @NotNull HashMap<String, szn<Object>> uniformsMap) {
        Intrinsics.checkNotNullParameter(uniformsMap, "uniformsMap");
        for (Map.Entry<String, szn<Object>> entry : uniformsMap.entrySet()) {
            if (entry.getValue().getUpdateDirty()) {
                String type = entry.getValue().getType();
                switch (type.hashCode()) {
                    case 104431:
                        if (type.equals("int") && shader != null) {
                            String name = entry.getValue().getName();
                            Object objF = entry.getValue().f();
                            Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Int");
                            shader.setIntUniform(name, ((Integer) objF).intValue());
                            break;
                        }
                        break;
                    case 2662206:
                        if (type.equals("Vec2")) {
                            if (shader != null) {
                                String name2 = entry.getValue().getName();
                                Object objF2 = entry.getValue().f();
                                Intrinsics.checkNotNull(objF2, "null cannot be cast to non-null type kotlin.FloatArray");
                                shader.setFloatUniform(name2, (float[]) objF2);
                                break;
                            }
                        }
                        break;
                    case 2662207:
                        if (type.equals("Vec3")) {
                        }
                        break;
                    case 2662208:
                        if (type.equals("Vec4")) {
                        }
                        break;
                    case 78727453:
                        if (type.equals("Range")) {
                            if (shader != null) {
                                String name3 = entry.getValue().getName();
                                Object objF3 = entry.getValue().f();
                                Intrinsics.checkNotNull(objF3, "null cannot be cast to non-null type kotlin.Float");
                                shader.setFloatUniform(name3, ((Float) objF3).floatValue());
                                break;
                            }
                        }
                        break;
                    case 97526364:
                        if (type.equals(TypedValues.Custom.S_FLOAT)) {
                        }
                        break;
                }
                entry.getValue().k(false);
            }
        }
    }
}
