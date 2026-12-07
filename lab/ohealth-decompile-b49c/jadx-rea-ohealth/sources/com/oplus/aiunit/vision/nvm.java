package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J1\u0010$\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-J)\u00101\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b1\u00102J9\u00107\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\u000e2\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b:\u0010;J%\u0010>\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u000eH\u0002¢\u0006\u0004\b>\u0010?J-\u0010B\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010CJ'\u0010E\u001a\u00020\u00062\u0006\u0010D\u001a\u00020@2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bE\u0010FJ3\u0010J\u001a\u0004\u0018\u00010\u00062\b\u0010G\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u00152\u0006\u0010L\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u0010NJ!\u0010P\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010R\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010QJ!\u0010U\u001a\u0004\u0018\u00010\u00042\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010QJ!\u0010V\u001a\u0004\u0018\u00010\u00042\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bV\u0010WJ5\u0010Z\u001a\u0004\u0018\u00010\u00042\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010X\u001a\u0002032\b\u0010Y\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bZ\u0010[J!\u0010\\\u001a\u0004\u0018\u00010\u00042\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010QJ7\u0010b\u001a\u00020\b2\u0006\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u0006H\u0002¢\u0006\u0004\bb\u0010cJ)\u0010d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010(J)\u0010e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\be\u0010(J#\u0010f\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\b2\u0006\u0010k\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\b2\u0006\u0010k\u001a\u00020\u0006H\u0002¢\u0006\u0004\bn\u0010mJ\u001f\u0010q\u001a\u00020\b2\u0006\u0010o\u001a\u00020\u00042\b\u0010p\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bq\u0010\nJ\u001f\u0010t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bt\u0010uJ?\u0010z\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010h\u001a\u00020\u00062\b\u0010v\u001a\u0004\u0018\u00010\u00062\u0006\u0010x\u001a\u00020w2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\bz\u0010{J#\u0010}\u001a\u0004\u0018\u00010\u00062\b\u0010|\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0000¢\u0006\u0004\b}\u0010g¨\u0006~"}, d2 = {"Lcom/oplus/aiunit/vision/nvm;", "", "<init>", "()V", "Lcom/google/gson/JsonObject;", "root", "", "categoryId", "", "n", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "Lcom/google/gson/JsonArray;", "elements", "packRoot", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", TtmlNode.TAG_P, "(Lcom/google/gson/JsonArray;Ljava/lang/String;Ljava/util/List;)V", "imageElement", "oldContent", "", "H", "(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonArray;)Z", "q", "(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonArray;Ljava/lang/String;Ljava/util/List;)V", "slotObj", "item", "", "index", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/gson/JsonObject;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;I)V", "b", "(Lcom/google/gson/JsonObject;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)V", "key", "absoluteOrRel", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "widgetKey", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "source", "c", "(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", "d", "(Lcom/google/gson/JsonObject;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "timeColorStyleCurrent", "u", "(Lcom/google/gson/JsonArray;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/f2n;", "textSlots", "selectedTextSlotId", "textColorStyleCurrent", "t", "(Lcom/google/gson/JsonArray;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "selectedFrameId", "o", "(Lcom/google/gson/JsonArray;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/x4n;", "slots", "v", "(Lcom/google/gson/JsonArray;Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/hfl;", "snapshots", CmcdData.STREAMING_FORMAT_SS, "(Lcom/google/gson/JsonArray;Ljava/util/List;Ljava/lang/String;)V", "snapshot", "z", "(Lcom/oplus/aiunit/vision/hfl;Ljava/lang/String;I)Ljava/lang/String;", "layerPath", "slotIndex", "prefix", "C", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "rel", "k", "(Ljava/lang/String;)Z", "type", "g", "(Lcom/google/gson/JsonArray;Ljava/lang/String;)Lcom/google/gson/JsonObject;", CmcdData.STREAMING_FORMAT_HLS, DataCollection.CONTENT, "widgetId", "f", "e", "(Lcom/google/gson/JsonArray;I)Lcom/google/gson/JsonObject;", "slot", "textElementId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/google/gson/JsonArray;Lcom/oplus/aiunit/vision/f2n;Ljava/lang/String;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "j", "parent", "optionsKey", "optionId", "nestedKey", "currentValue", "r", "(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ExifInterface.LONGITUDE_EAST, "B", "D", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "configFileName", "G", "(Ljava/lang/String;)Ljava/lang/String;", "message", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "colorStyle", "current", "x", "Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "matched", "y", "(Lcom/google/gson/JsonObject;Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;)V", "templateId", "Lcom/oplus/aiunit/vision/x2n;", "state", "imageItems", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/x2n;Ljava/util/List;)Z", "absolutePath", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateOutConfigWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateOutConfigWriter.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateOutConfigWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,747:1\n1#2:748\n1878#3,3:749\n1869#3,2:752\n1878#3,3:754\n1869#3,2:757\n1869#3,2:759\n1878#3,3:761\n295#3,2:764\n*S KotlinDebug\n*F\n+ 1 TemplateOutConfigWriter.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateOutConfigWriter\n*L\n164#1:749,3\n211#1:752,2\n238#1:754,3\n434#1:757,2\n479#1:759,2\n495#1:761,3\n569#1:764,2\n*E\n"})
/* loaded from: classes2.dex */
public final class nvm {

    @NotNull
    public static final nvm a = new nvm();

    public final void A(JsonObject slotObj, String key, String absoluteOrRel, String packRoot) {
        String strD = D(absoluteOrRel, packRoot);
        if (strD == null) {
            slotObj.remove(key);
        } else {
            slotObj.addProperty(key, strD);
        }
    }

    public final String B(TemplateImageItem item, String packRoot, String widgetKey) {
        if (!item.getDofEnabled() && !item.getCutoutEnabled()) {
            return null;
        }
        String strT = q1n.a.t(widgetKey, "dof");
        return new File(packRoot, strT).exists() ? strT : I(item.getDofBitmapPath(), packRoot);
    }

    public final String C(String layerPath, String packRoot, int slotIndex, String prefix) {
        Object next;
        String strI = I(layerPath, packRoot);
        if (strI != null && !a.k(strI) && new File(packRoot, strI).exists()) {
            return strI;
        }
        Iterator<T> it = x0n.a.b(slotIndex, prefix).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (new File(packRoot, (String) next).exists()) {
                break;
            }
        }
        return (String) next;
    }

    public final String D(String absoluteOrRel, String packRoot) {
        String strI = I(absoluteOrRel, packRoot);
        if (strI == null) {
            return null;
        }
        String strReplace$default = StringsKt.replace$default(strI, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
        if (new File(packRoot, strReplace$default).exists()) {
            return strReplace$default;
        }
        return null;
    }

    public final String E(TemplateImageItem item, String packRoot, String widgetKey) {
        if (item.getUserImageReplaced()) {
            String strT = q1n.a.t(widgetKey, "src");
            if (new File(packRoot, strT).exists()) {
                return strT;
            }
        }
        String strI = I(item.getSourceUri(), packRoot);
        return strI == null ? I(item.getPresetImagePath(), packRoot) : strI;
    }

    public final String F(TemplateImageItem item, String packRoot, String widgetKey) {
        String strS = q1n.a.s(widgetKey);
        return new File(packRoot, strS).exists() ? strS : I(item.getSourceUri(), packRoot);
    }

    public final String G(String configFileName) {
        String string = StringsKt.trim((CharSequence) configFileName).toString();
        if (StringsKt.isBlank(string)) {
            return "template.json";
        }
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '/', (String) null, 2, (Object) null);
        String str = StringsKt.endsWith$default(strSubstringAfterLast$default, ".json", false, 2, (Object) null) ? strSubstringAfterLast$default : null;
        return str == null ? "template.json" : str;
    }

    public final boolean H(JsonObject imageElement, JsonArray oldContent) {
        JsonElement jsonElement;
        JsonElement jsonElement2 = imageElement.get("contentType");
        if (ImageContentType.INSTANCE.a(jsonElement2 != null ? jsonElement2.getAsString() : null).isMulti()) {
            return true;
        }
        if (oldContent == null) {
            return false;
        }
        int size = oldContent.size();
        for (int i = 0; i < size; i++) {
            JsonElement jsonElement3 = oldContent.get(i);
            if (jsonElement3.isJsonObject() && (jsonElement = jsonElement3.getAsJsonObject().get("locked")) != null && jsonElement.getAsBoolean()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String I(@Nullable String absolutePath, @NotNull String packRoot) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        if (absolutePath == null || StringsKt.isBlank(absolutePath)) {
            return null;
        }
        if (!StringsKt.contains$default((CharSequence) absolutePath, '/', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) absolutePath, AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) absolutePath, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            return StringsKt.trimStart(absolutePath, '/');
        }
        File file = new File(absolutePath);
        if (!file.isAbsolute()) {
            return StringsKt.trimStart(absolutePath, '/');
        }
        File file2 = new File(packRoot);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(file2.getCanonicalPath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        String absolutePath2 = file2.getAbsolutePath();
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = absolutePath2;
        }
        String str = (String) objM4889constructorimpl;
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(file.getCanonicalPath());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        String absolutePath3 = file.getAbsolutePath();
        if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
            objM4889constructorimpl2 = absolutePath3;
        }
        String str2 = (String) objM4889constructorimpl2;
        Character chValueOf = str2.length() > str.length() ? Character.valueOf(str2.charAt(str.length())) : null;
        if (!Intrinsics.areEqual(str2, str) && ((chValueOf == null || chValueOf.charValue() != '/') && (chValueOf == null || chValueOf.charValue() != '\\'))) {
            return null;
        }
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str);
        return StringsKt.replace$default(StringsKt.trimStart(StringsKt.removePrefix(str2, (CharSequence) str), '/', AbstractJsonLexerKt.STRING_ESC), AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
    }

    public final void a(JsonObject slotObj, TemplateImageItem item, String packRoot, int index) throws IOException {
        if (item.getLocked()) {
            slotObj.addProperty("locked", Boolean.TRUE);
            return;
        }
        String strJ = q1n.a.J(item, index);
        slotObj.addProperty("widgetId", strJ);
        slotObj.remove("locked");
        boolean zIsVideoType = item.isVideoType();
        String strF = zIsVideoType ? F(item, packRoot, strJ) : E(item, packRoot, strJ);
        if (strF != null) {
            JsonArray jsonArray = new JsonArray();
            jsonArray.add(strF);
            Unit unit = Unit.INSTANCE;
            slotObj.add("src", jsonArray);
        } else if (item.getUserImageReplaced()) {
            slotObj.remove("src");
        }
        q3a q3aVar = q3a.a;
        q3aVar.a(slotObj, "bgPath", C(item.getBgPath(), packRoot, index, "bg"));
        q3aVar.a(slotObj, "fgPath", C(item.getFgPath(), packRoot, index, "fg"));
        String strB = B(item, packRoot, strJ);
        if (strB != null) {
            slotObj.addProperty("dofBitmapPath", strB);
        } else {
            slotObj.remove("dofBitmapPath");
        }
        slotObj.addProperty("dof", Boolean.valueOf(item.getDofEnabled()));
        slotObj.addProperty("cutoutEnabled", Boolean.valueOf(item.getCutoutEnabled()));
        String bgColor = item.getBgColor();
        if (bgColor != null) {
            if (StringsKt.isBlank(bgColor)) {
                bgColor = null;
            }
            if (bgColor != null) {
                slotObj.addProperty("bgColor", bgColor);
            }
        }
        slotObj.addProperty("contentScale", Float.valueOf(item.getContentScale()));
        if (item.getContentTranslateX() == 0.0f) {
            slotObj.remove("contentTranslateX");
        } else {
            slotObj.addProperty("contentTranslateX", Float.valueOf(item.getContentTranslateX()));
        }
        if (item.getContentTranslateY() == 0.0f) {
            slotObj.remove("contentTranslateY");
        } else {
            slotObj.addProperty("contentTranslateY", Float.valueOf(item.getContentTranslateY()));
        }
        if (item.getContentViewWidth() > 0) {
            slotObj.addProperty("contentViewWidth", Integer.valueOf(item.getContentViewWidth()));
        } else {
            slotObj.remove("contentViewWidth");
        }
        if (item.getContentViewHeight() > 0) {
            slotObj.addProperty("contentViewHeight", Integer.valueOf(item.getContentViewHeight()));
        } else {
            slotObj.remove("contentViewHeight");
        }
        if (item.getUserImageReplaced()) {
            slotObj.addProperty("userImageReplaced", Boolean.TRUE);
        } else {
            slotObj.remove("userImageReplaced");
        }
        if (zIsVideoType) {
            b(slotObj, item, packRoot);
        } else {
            q3aVar.g(slotObj, D(item.getCover(), packRoot));
            q3aVar.h(slotObj, item);
        }
        y(slotObj, item.getMatched());
        String strI = I(item.getBorderDofBitmapPath(), packRoot);
        if (strI == null) {
            strI = "";
        }
        slotObj.add("stroke", lql.a.d(item, strI));
    }

    public final void b(JsonObject slotObj, TemplateImageItem item, String packRoot) {
        slotObj.remove("videoUri");
        slotObj.remove("portraitSplitVideoPath");
        q3a q3aVar = q3a.a;
        q3aVar.g(slotObj, D(item.getCover(), packRoot));
        q3aVar.h(slotObj, item);
        A(slotObj, "videoMaskUri", item.getVideoMaskUri(), packRoot);
        A(slotObj, "videoStrokeMaskUri", item.getVideoStrokeMaskUri(), packRoot);
        A(slotObj, "videoFusedUri", item.getVideoFusedUri(), packRoot);
        String videoFusionModeName = item.getVideoFusionModeName();
        if (videoFusionModeName != null) {
            if (StringsKt.isBlank(videoFusionModeName)) {
                videoFusionModeName = null;
            }
            if (videoFusionModeName != null) {
                slotObj.addProperty("videoFusionModeName", videoFusionModeName);
                return;
            }
        }
        slotObj.remove("videoFusionModeName");
    }

    public final JsonObject c(JsonObject source) {
        JsonObject asJsonObject = JsonParser.parseString(source.toString()).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    public final void d(JsonObject slotObj) {
        if (slotObj.has("rect")) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("x", (Number) 0);
        jsonObject.addProperty("y", (Number) 0);
        jsonObject.addProperty("w", Integer.valueOf(TemplateImageItem.DEFAULT_WIDTH));
        jsonObject.addProperty(CmcdData.STREAMING_FORMAT_HLS, Integer.valueOf(TemplateImageItem.DEFAULT_HEIGHT));
        Unit unit = Unit.INSTANCE;
        slotObj.add("rect", jsonObject);
    }

    public final JsonObject e(JsonArray content, int index) {
        if (index < 0 || index >= content.size()) {
            return null;
        }
        JsonElement jsonElement = content.get(index);
        if (jsonElement.isJsonObject()) {
            return jsonElement.getAsJsonObject();
        }
        return null;
    }

    public final JsonObject f(JsonArray content, String widgetId) {
        int size = content.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                return null;
            }
            JsonElement jsonElement = content.get(i);
            if (jsonElement.isJsonObject()) {
                JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("widgetId");
                if (Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, widgetId)) {
                    return jsonElement.getAsJsonObject();
                }
            }
            i++;
        }
    }

    public final JsonObject g(JsonArray elements, String type) {
        int size = elements.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                return null;
            }
            JsonElement jsonElement = elements.get(i);
            if (jsonElement.isJsonObject()) {
                JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("type");
                if (Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, type)) {
                    return jsonElement.getAsJsonObject();
                }
            }
            i++;
        }
    }

    public final JsonObject h(JsonArray elements, String type) {
        JsonObject jsonObjectG = g(elements, type);
        if (jsonObjectG != null) {
            return jsonObjectG;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", type);
        jsonObject.addProperty("id", type + "_persist");
        elements.add(jsonObject);
        return jsonObject;
    }

    public final JsonObject i(JsonArray content, TemplateTextState slot, String textElementId, String selectedTextSlotId) {
        if (content.size() == 1 && content.get(0).isJsonObject()) {
            return content.get(0).getAsJsonObject();
        }
        if (textElementId != null && !StringsKt.isBlank(textElementId)) {
            if (StringsKt.startsWith$default(slot.getSlotId(), textElementId + "_", false, 2, (Object) null)) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(slot.getSlotId(), (CharSequence) (textElementId + "_")));
                if (intOrNull != null && RangesKt.until(0, content.size()).contains(intOrNull.intValue())) {
                    JsonElement jsonElement = content.get(intOrNull.intValue());
                    if (jsonElement.isJsonObject()) {
                        return jsonElement.getAsJsonObject();
                    }
                }
            }
        }
        int size = content.size();
        for (int i = 0; i < size; i++) {
            JsonElement jsonElement2 = content.get(i);
            if (jsonElement2.isJsonObject()) {
                JsonObject asJsonObject = jsonElement2.getAsJsonObject();
                JsonElement jsonElement3 = asJsonObject.get("relatedId");
                String asString = jsonElement3 != null ? jsonElement3.getAsString() : null;
                JsonElement jsonElement4 = asJsonObject.get("slotName");
                String asString2 = jsonElement4 != null ? jsonElement4.getAsString() : null;
                JsonElement jsonElement5 = asJsonObject.get("nameId");
                String asString3 = jsonElement5 != null ? jsonElement5.getAsString() : null;
                if ((!StringsKt.isBlank(slot.getSlotId()) && (Intrinsics.areEqual(slot.getSlotId(), asString) || Intrinsics.areEqual(slot.getSlotId(), asString2) || Intrinsics.areEqual(slot.getSlotId(), asString3) || Intrinsics.areEqual(slot.getSlotId(), selectedTextSlotId))) || ((slot.getRelatedId() != null && Intrinsics.areEqual(slot.getRelatedId(), asString)) || (!StringsKt.isBlank(slot.getSlotName()) && Intrinsics.areEqual(slot.getSlotName(), asString2)))) {
                    return asJsonObject;
                }
            }
        }
        return null;
    }

    public final JsonObject j(JsonArray content, String widgetId) {
        if (StringsKt.isBlank(widgetId)) {
            return null;
        }
        int size = content.size();
        for (int i = 0; i < size; i++) {
            JsonElement jsonElement = content.get(i);
            if (jsonElement.isJsonObject()) {
                JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("widgetId");
                if (Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, widgetId)) {
                    return jsonElement.getAsJsonObject();
                }
            }
        }
        return null;
    }

    public final boolean k(String rel) {
        String name = new File(rel).getName();
        if (Intrinsics.areEqual(name, "template_bg.png") || Intrinsics.areEqual(name, "template_fg.png")) {
            return true;
        }
        x0n x0nVar = x0n.a;
        Intrinsics.checkNotNull(name);
        return x0nVar.a(name);
    }

    public final void l(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.d("TemplateOutConfigWriter", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void m(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.g("TemplateOutConfigWriter", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void n(JsonObject root, String categoryId) {
        if (categoryId != null) {
            if (StringsKt.isBlank(categoryId)) {
                categoryId = null;
            }
            if (categoryId == null) {
                return;
            }
            JsonObject asJsonObject = root.getAsJsonObject("dataSource");
            if (asJsonObject == null) {
                asJsonObject = new JsonObject();
                root.add("dataSource", asJsonObject);
            }
            asJsonObject.addProperty("current", categoryId);
        }
    }

    public final void o(JsonArray elements, String selectedFrameId) {
        JsonObject jsonObjectG;
        if (selectedFrameId != null) {
            if (StringsKt.isBlank(selectedFrameId)) {
                selectedFrameId = null;
            }
            if (selectedFrameId == null || (jsonObjectG = g(elements, TypedValues.AttributesType.S_FRAME)) == null) {
                return;
            }
            jsonObjectG.addProperty("current", selectedFrameId);
        }
    }

    public final void p(JsonArray elements, String packRoot, List<TemplateImageItem> items) throws IOException {
        JsonObject jsonObjectC;
        JsonObject jsonObjectH = h(elements, "image");
        JsonArray asJsonArray = jsonObjectH.getAsJsonArray(DataCollection.CONTENT);
        if (H(jsonObjectH, asJsonArray)) {
            q(jsonObjectH, asJsonArray, packRoot, items);
            return;
        }
        JsonArray jsonArray = new JsonArray();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            String widgetId = templateImageItem.getWidgetId();
            JsonObject jsonObjectF = null;
            if (widgetId == null || StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (asJsonArray != null) {
                nvm nvmVar = a;
                JsonObject jsonObjectE = nvmVar.e(asJsonArray, i);
                if (jsonObjectE != null) {
                    jsonObjectF = jsonObjectE;
                } else if (widgetId != null) {
                    jsonObjectF = nvmVar.f(asJsonArray, widgetId);
                }
            }
            if (jsonObjectF != null) {
                jsonObjectC = a.c(jsonObjectF);
            } else {
                JsonObject jsonObject = new JsonObject();
                if (widgetId != null) {
                    jsonObject.addProperty("widgetId", widgetId);
                }
                a.d(jsonObject);
                jsonObjectC = jsonObject;
            }
            a.a(jsonObjectC, templateImageItem, packRoot, i);
            jsonArray.add(jsonObjectC);
            i = i2;
        }
        jsonObjectH.add(DataCollection.CONTENT, jsonArray);
        l("patchImageElement content=" + jsonArray.size() + " items=" + items.size());
    }

    public final void q(JsonObject imageElement, JsonArray oldContent, String packRoot, List<TemplateImageItem> items) throws IOException {
        String widgetId;
        String asString;
        JsonArray jsonArray = new JsonArray();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<TemplateImageItem> list = items;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) it.next();
            String widgetId2 = templateImageItem.getWidgetId();
            if (widgetId2 != null) {
                String str = StringsKt.isBlank(widgetId2) ? null : widgetId2;
                if (str != null) {
                    linkedHashMap.put(str, templateImageItem);
                }
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        if (oldContent != null) {
            int size = oldContent.size();
            for (int i2 = 0; i2 < size; i2++) {
                JsonElement jsonElement = oldContent.get(i2);
                if (jsonElement.isJsonObject()) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    JsonElement jsonElement2 = asJsonObject.get("locked");
                    if (jsonElement2 == null || !jsonElement2.getAsBoolean()) {
                        JsonElement jsonElement3 = asJsonObject.get("widgetId");
                        if (jsonElement3 == null || (asString = jsonElement3.getAsString()) == null || StringsKt.isBlank(asString)) {
                            asString = null;
                        }
                        TemplateImageItem templateImageItem2 = asString != null ? (TemplateImageItem) linkedHashMap.get(asString) : null;
                        if (templateImageItem2 == null) {
                            Intrinsics.checkNotNull(asJsonObject);
                            jsonArray.add(c(asJsonObject));
                        } else {
                            linkedHashSet.add(asString);
                            Intrinsics.checkNotNull(asJsonObject);
                            JsonObject jsonObjectC = c(asJsonObject);
                            a(jsonObjectC, templateImageItem2, packRoot, RangesKt.coerceAtLeast(items.indexOf(templateImageItem2), 0));
                            jsonArray.add(jsonObjectC);
                        }
                    } else {
                        Intrinsics.checkNotNull(asJsonObject);
                        jsonArray.add(c(asJsonObject));
                    }
                }
            }
        }
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem3 = (TemplateImageItem) obj;
            if (!templateImageItem3.getLocked() && (widgetId = templateImageItem3.getWidgetId()) != null) {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId != null && !linkedHashSet.contains(widgetId)) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("widgetId", widgetId);
                    nvm nvmVar = a;
                    nvmVar.d(jsonObject);
                    nvmVar.a(jsonObject, templateImageItem3, packRoot, i);
                    jsonArray.add(jsonObject);
                }
            }
            i = i3;
        }
        imageElement.add(DataCollection.CONTENT, jsonArray);
    }

    public final void r(JsonObject parent, String optionsKey, String optionId, String nestedKey, String currentValue) {
        JsonArray asJsonArray = parent.getAsJsonArray(optionsKey);
        if (asJsonArray == null) {
            return;
        }
        int size = asJsonArray.size();
        for (int i = 0; i < size; i++) {
            JsonElement jsonElement = asJsonArray.get(i);
            if (jsonElement.isJsonObject()) {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                JsonElement jsonElement2 = asJsonObject.get("id");
                if (Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, optionId)) {
                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject(nestedKey);
                    if (asJsonObject2 == null) {
                        asJsonObject2 = new JsonObject();
                        asJsonObject.add(nestedKey, asJsonObject2);
                    }
                    asJsonObject2.addProperty("current", currentValue);
                    return;
                }
            }
        }
    }

    public final void s(JsonArray elements, List<StickerSnapshot> snapshots, String packRoot) {
        if (snapshots.isEmpty()) {
            return;
        }
        JsonObject jsonObjectH = h(elements, "sticker");
        JsonArray jsonArray = new JsonArray();
        int i = 0;
        for (Object obj : snapshots) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StickerSnapshot stickerSnapshot = (StickerSnapshot) obj;
            String strZ = a.z(stickerSnapshot, packRoot, i);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("id", stickerSnapshot.getId());
            jsonObject.addProperty("path", strZ);
            jsonObject.addProperty("scale", Float.valueOf(stickerSnapshot.getScale()));
            jsonObject.addProperty(Key.ROTATION, Float.valueOf(stickerSnapshot.getRotation()));
            jsonObject.addProperty("centerX", Float.valueOf(stickerSnapshot.getCenterX()));
            jsonObject.addProperty("centerY", Float.valueOf(stickerSnapshot.getCenterY()));
            jsonArray.add(jsonObject);
            i = i2;
        }
        jsonObjectH.add(DataCollection.CONTENT, jsonArray);
    }

    public final void t(JsonArray elements, List<TemplateTextState> textSlots, String selectedTextSlotId, String textColorStyleCurrent) {
        JsonObject jsonObjectG;
        if (textSlots.isEmpty() || (jsonObjectG = g(elements, "text")) == null) {
            return;
        }
        JsonObject asJsonObject = jsonObjectG.getAsJsonObject("colorStyle");
        if (asJsonObject == null) {
            asJsonObject = new JsonObject();
            jsonObjectG.add("colorStyle", asJsonObject);
        }
        x(asJsonObject, textColorStyleCurrent);
        JsonArray asJsonArray = jsonObjectG.getAsJsonArray(DataCollection.CONTENT);
        if (asJsonArray == null) {
            return;
        }
        JsonElement jsonElement = jsonObjectG.get("id");
        String asString = jsonElement != null ? jsonElement.getAsString() : null;
        for (TemplateTextState templateTextState : textSlots) {
            JsonObject jsonObjectI = a.i(asJsonArray, templateTextState, asString, selectedTextSlotId);
            if (jsonObjectI != null) {
                String slotId = templateTextState.getSlotId();
                if (StringsKt.isBlank(slotId)) {
                    slotId = null;
                }
                if (slotId != null) {
                    jsonObjectI.addProperty("relatedId", slotId);
                }
                String text = templateTextState.getText();
                if (text != null) {
                    jsonObjectI.addProperty("text", text);
                }
                jsonObjectI.addProperty("align", d2n.a.c(templateTextState.getAlign()));
                jsonObjectI.addProperty("changed", Boolean.valueOf(templateTextState.getChanged()));
                String colorHex = templateTextState.getColorHex();
                if (colorHex != null) {
                    if (StringsKt.isBlank(colorHex)) {
                        colorHex = null;
                    }
                    if (colorHex != null) {
                        jsonObjectI.addProperty("textColor", colorHex);
                    }
                }
                String fontId = templateTextState.getFontId();
                if (fontId != null) {
                    if (StringsKt.isBlank(fontId)) {
                        fontId = null;
                    }
                    if (fontId != null) {
                        JsonObject asJsonObject2 = jsonObjectI.getAsJsonObject(TtmlNode.ATTR_TTS_FONT_STYLE);
                        if (asJsonObject2 == null) {
                            asJsonObject2 = new JsonObject();
                            jsonObjectI.add(TtmlNode.ATTR_TTS_FONT_STYLE, asJsonObject2);
                        }
                        asJsonObject2.addProperty("current", fontId);
                    }
                }
                Integer fontWeight = templateTextState.getFontWeight();
                if (fontWeight != null) {
                    jsonObjectI.addProperty(TtmlNode.ATTR_TTS_FONT_WEIGHT, Integer.valueOf(fontWeight.intValue()));
                }
                Float textSize = templateTextState.getTextSize();
                if (textSize != null) {
                    jsonObjectI.addProperty(TtmlNode.ATTR_TTS_FONT_SIZE, Integer.valueOf((int) textSize.floatValue()));
                }
                Float maxFontSize = templateTextState.getMaxFontSize();
                if (maxFontSize != null) {
                    jsonObjectI.addProperty("maxFontSize", Integer.valueOf((int) maxFontSize.floatValue()));
                }
                Float minFontSize = templateTextState.getMinFontSize();
                if (minFontSize != null) {
                    jsonObjectI.addProperty("minFontSize", Integer.valueOf((int) minFontSize.floatValue()));
                }
                Float maxWidth = templateTextState.getMaxWidth();
                if (maxWidth != null) {
                    jsonObjectI.addProperty("maxWidth", Integer.valueOf((int) maxWidth.floatValue()));
                }
                if (templateTextState.u() != null || templateTextState.v() != null || templateTextState.getRectW() != null || templateTextState.getRectH() != null) {
                    JsonObject jsonObject = new JsonObject();
                    Float fU = templateTextState.u();
                    if (fU != null) {
                        float fFloatValue = fU.floatValue();
                        Float rectW = templateTextState.getRectW();
                        if (rectW != null) {
                            jsonObject.addProperty("x", Integer.valueOf((int) (fFloatValue - (rectW.floatValue() / 2))));
                        }
                    }
                    Float fV = templateTextState.v();
                    if (fV != null) {
                        float fFloatValue2 = fV.floatValue();
                        Float rectH = templateTextState.getRectH();
                        if (rectH != null) {
                            jsonObject.addProperty("y", Integer.valueOf((int) (fFloatValue2 - (rectH.floatValue() / 2))));
                        }
                    }
                    Float rectW2 = templateTextState.getRectW();
                    if (rectW2 != null) {
                        jsonObject.addProperty("w", Integer.valueOf((int) rectW2.floatValue()));
                    }
                    Float rectH2 = templateTextState.getRectH();
                    if (rectH2 != null) {
                        jsonObject.addProperty(CmcdData.STREAMING_FORMAT_HLS, Integer.valueOf((int) rectH2.floatValue()));
                    }
                    jsonObjectI.add("rect", jsonObject);
                }
            }
        }
    }

    public final void u(JsonArray elements, TemplateTimeState time, String timeColorStyleCurrent) {
        JsonObject asJsonObject;
        JsonObject jsonObjectG = g(elements, "time");
        if (jsonObjectG == null) {
            return;
        }
        String timeStyleId = time.getTimeStyleId();
        if (timeStyleId != null) {
            String str = !StringsKt.isBlank(timeStyleId) ? timeStyleId : null;
            if (str != null) {
                JsonObject asJsonObject2 = jsonObjectG.getAsJsonObject("timeStyles");
                if (asJsonObject2 == null) {
                    asJsonObject2 = new JsonObject();
                    jsonObjectG.add("timeStyles", asJsonObject2);
                }
                JsonObject jsonObject = asJsonObject2;
                jsonObject.addProperty("current", str);
                String fontId = time.getFontId();
                if (fontId != null) {
                    String str2 = !StringsKt.isBlank(fontId) ? fontId : null;
                    if (str2 != null) {
                        a.r(jsonObject, "options", str, "fontStyles", str2);
                    }
                }
            }
        }
        String fontWeightId = time.getFontWeightId();
        if (fontWeightId != null) {
            String str3 = StringsKt.isBlank(fontWeightId) ? null : fontWeightId;
            if (str3 != null && (asJsonObject = jsonObjectG.getAsJsonObject(TtmlNode.ATTR_TTS_FONT_WEIGHT)) != null) {
                asJsonObject.addProperty("current", str3);
            }
        }
        JsonObject asJsonObject3 = jsonObjectG.getAsJsonObject("colorStyle");
        if (asJsonObject3 == null) {
            asJsonObject3 = new JsonObject();
            jsonObjectG.add("colorStyle", asJsonObject3);
        }
        x(asJsonObject3, timeColorStyleCurrent);
    }

    public final void v(JsonArray elements, List<TemplateWidgetSlotState> slots) {
        JsonObject jsonObjectG;
        JsonArray asJsonArray;
        if (slots.isEmpty() || (jsonObjectG = g(elements, "widget")) == null || (asJsonArray = jsonObjectG.getAsJsonArray(DataCollection.CONTENT)) == null) {
            return;
        }
        for (TemplateWidgetSlotState templateWidgetSlotState : slots) {
            JsonObject jsonObjectJ = a.j(asJsonArray, templateWidgetSlotState.getWidgetId());
            if (jsonObjectJ != null && templateWidgetSlotState.getProviderId() > 0) {
                jsonObjectJ.addProperty("currentProviderId", Integer.valueOf(templateWidgetSlotState.getProviderId()));
            }
        }
    }

    public final boolean w(@Nullable String packRoot, @NotNull String configFileName, @Nullable String templateId, @NotNull TemplateUiState state, @NotNull List<TemplateImageItem> imageItems) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            m("persist skip blank packRoot");
            return false;
        }
        File file = new File(packRoot, G(configFileName));
        if (!file.exists() || !file.canRead()) {
            m("persist skip missing " + file.getAbsolutePath());
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Charset charset = Charsets.UTF_8;
            JsonObject asJsonObject = JsonParser.parseString(FilesKt.readText(file, charset)).getAsJsonObject();
            if (templateId != null) {
                if (StringsKt.isBlank(templateId)) {
                    templateId = null;
                }
                if (templateId != null) {
                    asJsonObject.addProperty("templateId", templateId);
                }
            }
            Intrinsics.checkNotNull(asJsonObject);
            n(asJsonObject, state.getDataSourceCategoryId());
            JsonArray asJsonArray = asJsonObject.getAsJsonArray("elements");
            if (asJsonArray == null) {
                asJsonArray = new JsonArray();
                asJsonObject.add("elements", asJsonArray);
            }
            p(asJsonArray, packRoot, imageItems);
            u(asJsonArray, state.getTimeRender().f(), state.getTimeColorStyleCurrent());
            t(asJsonArray, state.o(), state.getSelectedTextSlotId(), state.getTextColorStyleCurrent());
            TemplateFrameItem selectedItem = state.getFrame().getSelectedItem();
            o(asJsonArray, selectedItem != null ? selectedItem.getId() : null);
            v(asJsonArray, state.getWidget().b());
            TemplateStickerLayer sticker = state.getSticker();
            List<StickerSnapshot> listB = sticker != null ? sticker.b() : null;
            if (listB == null) {
                listB = CollectionsKt.emptyList();
            }
            s(asJsonArray, listB, packRoot);
            String json = new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement) asJsonObject);
            Intrinsics.checkNotNull(json);
            FilesKt.writeText(file, json, charset);
            l("persist ok path=" + file.getAbsolutePath() + " images=" + imageItems.size());
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            a.m("persist failed path=" + file.getAbsolutePath() + " " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final void x(@NotNull JsonObject colorStyle, @Nullable String current) {
        String string;
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        if (current == null || (string = StringsKt.trim((CharSequence) current).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        colorStyle.addProperty("current", string);
    }

    public final void y(@NotNull JsonObject slotObj, @Nullable MatchedColorInfo matched) {
        String string;
        String string2;
        String primaryColor;
        String string3;
        String color;
        String time;
        Intrinsics.checkNotNullParameter(slotObj, "slotObj");
        String str = null;
        if (matched == null || (time = matched.getTime()) == null || (string = StringsKt.trim((CharSequence) time).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (matched == null || (color = matched.getColor()) == null || (string2 = StringsKt.trim((CharSequence) color).toString()) == null || string2.length() <= 0) {
            string2 = null;
        }
        if (matched != null && (primaryColor = matched.getPrimaryColor()) != null && (string3 = StringsKt.trim((CharSequence) primaryColor).toString()) != null && string3.length() > 0) {
            str = string3;
        }
        if (string == null && string2 == null && str == null) {
            slotObj.remove("matched");
            return;
        }
        JsonObject jsonObject = new JsonObject();
        if (string != null) {
            jsonObject.addProperty("time", string);
        }
        if (string2 != null) {
            jsonObject.addProperty("color", string2);
        }
        if (str != null) {
            jsonObject.addProperty("primaryColor", str);
        }
        slotObj.add("matched", jsonObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String z(StickerSnapshot snapshot, String packRoot, int index) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        q1n q1nVar = q1n.a;
        String strP = q1nVar.p(index);
        File fileO = q1nVar.o(packRoot, index);
        if (Intrinsics.areEqual(I(snapshot.getPath(), packRoot), strP) && fileO.isFile() && fileO.length() > 0) {
            return strP;
        }
        String path = snapshot.getPath();
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        File file = path != null ? new File(path) : null;
        if (file == null || !file.isFile() || Intrinsics.areEqual(file.getAbsolutePath(), fileO.getAbsolutePath())) {
            Bitmap bitmap = snapshot.getBitmap();
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap == null) {
                hnp.g("TemplateOutConfigWriter", "persist sticker skip missing src index=" + index + " id=" + snapshot.getId());
                return strP;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                FileOutputStream fileOutputStream = new FileOutputStream(fileO);
                try {
                    boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(zCompress));
                } finally {
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                a.m("persist sticker encode failed index=" + index + " " + thM4892exceptionOrNullimpl.getMessage());
                return strP;
            }
        } else {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                FilesKt.copyTo$default(file, fileO, true, 0, 4, null);
                objM4889constructorimpl2 = Result.m4889constructorimpl(Boolean.TRUE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                objM4889constructorimpl2 = bool;
            }
            if (!((Boolean) objM4889constructorimpl2).booleanValue()) {
            }
        }
        l("persist sticker ok index=" + index + " path=" + strP);
        return strP;
    }
}
