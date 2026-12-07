package com.heytap.facekit.converter;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.converter.context.pool.FontPool;
import com.oplus.aiunit.vision.EncodingContext;
import com.oplus.aiunit.vision.RootConfigInput;
import com.oplus.aiunit.vision.RootNameLocaleTable;
import com.oplus.aiunit.vision.WatchFaceEditColorItem;
import com.oplus.aiunit.vision.WatchFaceEditColors;
import com.oplus.aiunit.vision.WatchFaceManifest;
import com.oplus.aiunit.vision.WidgetCustomColorSpec;
import com.oplus.aiunit.vision.apo;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.brl;
import com.oplus.aiunit.vision.f7n;
import com.oplus.aiunit.vision.g3a;
import com.oplus.aiunit.vision.im0;
import com.oplus.aiunit.vision.ja3;
import com.oplus.aiunit.vision.jkc;
import com.oplus.aiunit.vision.jy4;
import com.oplus.aiunit.vision.km0;
import com.oplus.aiunit.vision.kqe;
import com.oplus.aiunit.vision.ksl;
import com.oplus.aiunit.vision.ly4;
import com.oplus.aiunit.vision.mm0;
import com.oplus.aiunit.vision.n83;
import com.oplus.aiunit.vision.nkb;
import com.oplus.aiunit.vision.npl;
import com.oplus.aiunit.vision.p83;
import com.oplus.aiunit.vision.q5h;
import com.oplus.aiunit.vision.r1a;
import com.oplus.aiunit.vision.s88;
import com.oplus.aiunit.vision.s9b;
import com.oplus.aiunit.vision.sua;
import com.oplus.aiunit.vision.te0;
import com.oplus.aiunit.vision.uk1;
import com.oplus.aiunit.vision.uua;
import com.oplus.aiunit.vision.xfn;
import com.oplus.aiunit.vision.ys6;
import com.oplus.aiunit.vision.z1i;
import com.oplus.aiunit.vision.z5h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013Jg\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/facekit/converter/WatchFaceEncoder;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/kto;", "editColors", "", "packageResourceRoot", "", "wfVersionCode", "", "wristRaiseSwitchPic", "", "Lcom/oplus/aiunit/vision/jpp;", "widgetCustomColors", "", "d", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/kto;Ljava/lang/String;Ljava/lang/Integer;ZLjava/util/List;)V", "isAod", "styleId", "Lcom/heytap/facekit/converter/context/pool/FontPool;", "sharedFontPool", "Lcom/oplus/aiunit/vision/npl;", "sharedStringPool", "Lcom/oplus/aiunit/vision/g3a;", "sharedImagePool", "widgetCustomColor", "Lcom/oplus/aiunit/vision/ix6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nvo;ZILcom/oplus/aiunit/vision/kto;Ljava/lang/String;Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/g3a;Lcom/oplus/aiunit/vision/jpp;)Lcom/oplus/aiunit/vision/ix6;", "Lcom/oplus/aiunit/vision/p5h;", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/nvo;)Lcom/oplus/aiunit/vision/p5h;", "Lcom/oplus/aiunit/vision/ksl;", "b", "Lcom/oplus/aiunit/vision/ksl;", "pipeline", "Lcom/oplus/aiunit/vision/uk1;", "Lcom/oplus/aiunit/vision/uk1;", "binPackingPipeline", "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/Json;", "jsonForEditColors", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceEncoder.kt\ncom/heytap/facekit/converter/WatchFaceEncoder\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,230:1\n201#2:231\n*S KotlinDebug\n*F\n+ 1 WatchFaceEncoder.kt\ncom/heytap/facekit/converter/WatchFaceEncoder\n*L\n187#1:231\n*E\n"})
/* loaded from: classes8.dex */
public final class WatchFaceEncoder {

    @NotNull
    public static final WatchFaceEncoder a = new WatchFaceEncoder();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ksl pipeline;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final uk1 binPackingPipeline;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Json jsonForEditColors;

    static {
        nkb nkbVar = nkb.a;
        nkbVar.b(new r1a());
        nkbVar.b(new jkc());
        nkbVar.b(new f7n());
        nkbVar.b(new b4a());
        nkbVar.b(new jy4());
        nkbVar.b(new z5h());
        nkbVar.b(new sua());
        nkbVar.b(new km0());
        nkbVar.b(new uua());
        nkbVar.b(new z1i());
        nkbVar.b(new n83());
        nkbVar.b(new p83());
        nkbVar.b(new ja3());
        nkbVar.b(new xfn());
        nkbVar.b(new mm0());
        nkbVar.b(new im0());
        nkbVar.b(new ys6());
        nkbVar.b(new brl());
        nkbVar.b(new ly4());
        nkbVar.b(new s9b());
        nkbVar.b(new s88());
        nkbVar.b(new apo());
        nkbVar.b(new kqe());
        ksl kslVar = new ksl();
        pipeline = kslVar;
        binPackingPipeline = new uk1(kslVar);
        jsonForEditColors = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.heytap.facekit.converter.WatchFaceEncoder$jsonForEditColors$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                invoke2(jsonBuilder);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull JsonBuilder Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.setIgnoreUnknownKeys(true);
                Json.setLenient(true);
            }
        }, 1, null);
    }

    public static /* synthetic */ EncodingContext b(WatchFaceEncoder watchFaceEncoder, WatchFaceManifest watchFaceManifest, boolean z, int i, WatchFaceEditColors watchFaceEditColors, String str, FontPool fontPool, npl nplVar, g3a g3aVar, WidgetCustomColorSpec widgetCustomColorSpec, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            fontPool = null;
        }
        if ((i2 & 64) != 0) {
            nplVar = null;
        }
        if ((i2 & 128) != 0) {
            g3aVar = null;
        }
        if ((i2 & 256) != 0) {
            widgetCustomColorSpec = null;
        }
        return watchFaceEncoder.a(watchFaceManifest, z, i, watchFaceEditColors, str, fontPool, nplVar, g3aVar, widgetCustomColorSpec);
    }

    @NotNull
    public final EncodingContext a(@NotNull WatchFaceManifest manifest, boolean isAod, int styleId, @NotNull WatchFaceEditColors editColors, @NotNull String packageResourceRoot, @Nullable FontPool sharedFontPool, @Nullable npl sharedStringPool, @Nullable g3a sharedImagePool, @Nullable WidgetCustomColorSpec widgetCustomColor) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        DeviceProfile deviceProfileA = DeviceProfile.INSTANCE.a(manifest.getWatchName());
        Json json = jsonForEditColors;
        List<WatchFaceEditColorItem> listA = editColors.a();
        json.getSerializersModule();
        JsonElement jsonElementEncodeToJsonElement = json.encodeToJsonElement(new ArrayListSerializer(WatchFaceEditColorItem.a.a), listA);
        Intrinsics.checkNotNull(jsonElementEncodeToJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
        RootConfigInput rootConfigInput = new RootConfigInput(manifest.getUuid(), 0, null, 0, (JsonArray) jsonElementEncodeToJsonElement, 14, null);
        FontPool fontPool = sharedFontPool == null ? new FontPool() : sharedFontPool;
        npl nplVar = sharedStringPool == null ? new npl() : sharedStringPool;
        if (sharedStringPool == null) {
            q5h.a.b(c(packageResourceRoot, manifest), nplVar);
        }
        return new EncodingContext(deviceProfileA, isAod ? EncodingMode.AOD : EncodingMode.NORMAL, packageResourceRoot, styleId, manifest.m(isAod).size(), null, rootConfigInput, fontPool, nplVar, sharedImagePool == null ? new g3a(null, null, null, 7, null) : sharedImagePool, new te0(), widgetCustomColor, 32, null);
    }

    @NotNull
    public final RootNameLocaleTable c(@NotNull String packageResourceRoot, @NotNull WatchFaceManifest manifest) {
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        return q5h.a.a(packageResourceRoot, manifest);
    }

    public final void d(@NotNull WatchFaceManifest manifest, @NotNull WatchFaceEditColors editColors, @NotNull String packageResourceRoot, @Nullable Integer wfVersionCode, boolean wristRaiseSwitchPic, @NotNull List<WidgetCustomColorSpec> widgetCustomColors) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(widgetCustomColors, "widgetCustomColors");
        binPackingPipeline.f(manifest, editColors, packageResourceRoot, wfVersionCode, wristRaiseSwitchPic, widgetCustomColors);
    }
}
