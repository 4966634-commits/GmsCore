package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0002\"\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/ksl;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ix6;)V", "", "Lcom/oplus/aiunit/vision/at9;", "g", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "", "outputDir", "j", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ix6;Ljava/lang/String;)Ljava/util/List;", "Lkotlinx/serialization/json/JsonArray;", "widgets", "", "logSuccess", "Lcom/oplus/aiunit/vision/ksl$b;", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonArray;Lcom/oplus/aiunit/vision/ix6;Z)Ljava/util/List;", "", "index", "Lkotlinx/serialization/json/JsonObject;", "d", "(I)Lkotlinx/serialization/json/JsonObject;", "widget", "c", "(Lkotlinx/serialization/json/JsonObject;I)Lkotlinx/serialization/json/JsonObject;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ix6;)V", "json", "e", "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ud7;", "k", "(Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/ud7;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleEncodingPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleEncodingPipeline.kt\ncom/heytap/facekit/converter/StyleEncodingPipeline\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,354:1\n1603#2,9:355\n1855#2:364\n1856#2:366\n1612#2:367\n1855#2,2:371\n1864#2,2:374\n1855#2,2:377\n1866#2:379\n1#3:365\n1#3:376\n50#4,3:368\n53#4:373\n27#4,4:380\n27#4,4:384\n27#4,4:388\n*S KotlinDebug\n*F\n+ 1 StyleEncodingPipeline.kt\ncom/heytap/facekit/converter/StyleEncodingPipeline\n*L\n94#1:355,9\n94#1:364\n94#1:366\n94#1:367\n190#1:371,2\n215#1:374,2\n228#1:377,2\n215#1:379\n94#1:365\n189#1:368,3\n189#1:373\n257#1:380,4\n270#1:384,4\n285#1:388,4\n*E\n"})
/* loaded from: classes8.dex */
public final class ksl {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ksl$b;", "", "Lkotlinx/serialization/json/JsonObject;", "json", "Lcom/oplus/aiunit/vision/mkb;", "encoder", "<init>", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/mkb;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/serialization/json/JsonObject;", "b", "()Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/mkb;", "()Lcom/oplus/aiunit/vision/mkb;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ksl$b, reason: from toString */
    public static final /* data */ class EncodedWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final JsonObject json;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final mkb encoder;

        public EncodedWidget(@NotNull JsonObject json, @Nullable mkb mkbVar) {
            Intrinsics.checkNotNullParameter(json, "json");
            this.json = json;
            this.encoder = mkbVar;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final mkb getEncoder() {
            return this.encoder;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final JsonObject getJson() {
            return this.json;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EncodedWidget)) {
                return false;
            }
            EncodedWidget encodedWidget = (EncodedWidget) other;
            return Intrinsics.areEqual(this.json, encodedWidget.json) && Intrinsics.areEqual(this.encoder, encodedWidget.encoder);
        }

        public int hashCode() {
            int iHashCode = this.json.hashCode() * 31;
            mkb mkbVar = this.encoder;
            return iHashCode + (mkbVar == null ? 0 : mkbVar.hashCode());
        }

        @NotNull
        public String toString() {
            return "EncodedWidget(json=" + this.json + ", encoder=" + this.encoder + ")";
        }
    }

    public static final String f(JsonObject jsonObject, String str) {
        String content;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonNull ? null : jsonPrimitive;
            return (jsonPrimitive2 == null || (content = jsonPrimitive2.getContent()) == null || StringsKt.isBlank(content)) ? "-" : content;
        }
        return "-";
    }

    public static final void i(boolean z, ud7 ud7Var, ksl kslVar, String str, JsonObject jsonObject) {
        if (z) {
            if (StringsKt.isBlank(str)) {
                str = "-";
            }
            ud7Var.a("widget ok name=" + ((Object) str) + " " + kslVar.e(jsonObject));
        }
    }

    public final void a(EncodingContext context) {
        context.getAnimationBlobPool().c(context.getImagePool().f(context));
    }

    public final void b(@NotNull WatchFaceManifest manifest, @NotNull EncodingContext context) {
        JsonArray jsonArray;
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(context, "context");
        ssl sslVar = (ssl) CollectionsKt.getOrNull(manifest.m(context.getEncodingMode() == EncodingMode.AOD), context.getStyleIndex());
        if (sslVar == null || (jsonArray = ath.a(sslVar)) == null) {
            jsonArray = new JsonArray(CollectionsKt.emptyList());
        }
        h(jsonArray, context, false);
    }

    public final JsonObject c(JsonObject widget, int index) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(index)));
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.NONE.getValue())));
        Object obj = widget.get("widget");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        if (content == null) {
            content = "";
        }
        jsonObjectBuilder.put("widget_name", JsonElementKt.JsonPrimitive(content));
        return jsonObjectBuilder.build();
    }

    public final JsonObject d(int index) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(index)));
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.MINUTE_MOVE.getValue())));
        jsonObjectBuilder.put("type", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("w", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put(CmcdData.STREAMING_FORMAT_HLS, JsonElementKt.JsonPrimitive((Number) 0));
        return jsonObjectBuilder.build();
    }

    public final String e(JsonObject json) {
        return "type=" + f(json, "widget_type") + " id=" + f(json, "id") + " x=" + f(json, "x") + " y=" + f(json, "y") + " w=" + f(json, "w") + " h=" + f(json, CmcdData.STREAMING_FORMAT_HLS);
    }

    @NotNull
    public final List<at9> g(@NotNull WatchFaceManifest manifest, @NotNull EncodingContext context) {
        JsonArray jsonArray;
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(context, "context");
        ssl sslVar = (ssl) CollectionsKt.getOrNull(manifest.m(context.getEncodingMode() == EncodingMode.AOD), context.getStyleIndex());
        if (sslVar == null || (jsonArray = ath.a(sslVar)) == null) {
            jsonArray = new JsonArray(CollectionsKt.emptyList());
        }
        List<EncodedWidget> listH = h(jsonArray, context, true);
        a(context);
        ud7 ud7VarK = k(context);
        ArrayList arrayList = new ArrayList();
        for (EncodedWidget encodedWidget : listH) {
            try {
                mkb encoder = encodedWidget.getEncoder();
                at9 at9VarA = encoder != null ? encoder.a(encodedWidget.getJson(), context) : null;
                if (at9VarA != null) {
                    arrayList.add(at9VarA);
                }
            } catch (Throwable th) {
                ud7VarK.c("widget toMcuBase failed pass=encode " + e(encodedWidget.getJson()), th);
                throw th;
            }
        }
        List<at9> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        WidgetCustomColorSpec widgetCustomColor = context.getWidgetCustomColor();
        if (widgetCustomColor != null) {
            mutableList.add(ikb.INSTANCE.b(widgetCustomColor, context.getDeviceProfile()));
        }
        return mutableList;
    }

    public final List<EncodedWidget> h(JsonArray widgets, EncodingContext context, boolean logSuccess) {
        ud7 ud7VarK = k(context);
        String str = logSuccess ? "encode" : "collect";
        int i = 0;
        context.getWidgetIndex().b(0);
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : widgets) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement2 = jsonElement;
            JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject != null) {
                Object obj = jsonObject.get("widget");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                if (content == null) {
                    content = "";
                }
                ManifestWidgetType manifestWidgetTypeA = ManifestWidgetType.INSTANCE.a(content);
                mkb mkbVarA = manifestWidgetTypeA != null ? nkb.a.a(manifestWidgetTypeA) : null;
                if (mkbVarA != null) {
                    try {
                        for (JsonObject jsonObject2 : mkbVarA.b(jsonObject, context)) {
                            i(logSuccess, ud7VarK, this, content, jsonObject2);
                            arrayList.add(new EncodedWidget(jsonObject2, mkbVarA));
                        }
                    } catch (Throwable th) {
                        if (StringsKt.isBlank(content)) {
                            content = "-";
                        }
                        ud7VarK.c("widget encode failed name=" + ((Object) content) + " index=" + i + " pass=" + str, th);
                        throw th;
                    }
                } else {
                    JsonObject jsonObjectC = c(jsonObject, context.l());
                    i(logSuccess, ud7VarK, this, content, jsonObjectC);
                    arrayList.add(new EncodedWidget(jsonObjectC, null));
                }
            }
            i = i2;
        }
        if (context.getEncodingMode() == EncodingMode.AOD) {
            JsonObject jsonObjectD = d(context.l());
            i(logSuccess, ud7VarK, this, "MinuteMove", jsonObjectD);
            arrayList.add(new EncodedWidget(jsonObjectD, cac.a));
        }
        return arrayList;
    }

    @NotNull
    public final List<at9> j(@NotNull WatchFaceManifest manifest, @NotNull EncodingContext context, @NotNull String outputDir) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        List<at9> listG = g(manifest, context);
        alb albVar = new alb(null, 1, null);
        Iterator<at9> it = listG.iterator();
        while (it.hasNext()) {
            it.next().a(albVar);
        }
        byte[] bArrB = albVar.b();
        byte[] bArrPlus = ArraysKt.plus(context.getImagePool().a(context), context.getAnimationBlobPool().b());
        EncodingMode encodingMode = context.getEncodingMode();
        EncodingMode encodingMode2 = EncodingMode.AOD;
        xjb xjbVarA = xjb.INSTANCE.a(listG.size(), bArrB, bArrPlus, context.getStyleIndex(), encodingMode == encodingMode2 ? context.getFontPool().getAodFonts().size() : context.getFontPool().getFonts().size());
        String str = context.getEncodingMode() == encodingMode2 ? "bin/aod" : "bin";
        String str2 = StringsKt.trimEnd(outputDir, '/', AbstractJsonLexerKt.STRING_ESC) + "/" + str + "/style" + context.getStyleIndex() + ".bin";
        PlatformFileIO_androidKt.e(str2);
        PlatformFileIO_androidKt.j(str2, xjbVarA.a());
        return listG;
    }

    public final ud7 k(EncodingContext context) {
        return new ud7("StyleEncodingPipeline", "widgetEncode", "style=" + context.getStyleIndex() + " mode=" + context.getEncodingMode().name());
    }
}
