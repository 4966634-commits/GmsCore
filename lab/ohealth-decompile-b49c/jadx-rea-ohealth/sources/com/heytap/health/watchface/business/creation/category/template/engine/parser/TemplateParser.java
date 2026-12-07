package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParser;
import com.oplus.aiunit.vision.TemplateConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002!\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u0004*\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fRX\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser;", "", "<init>", "()V", "", "json", "Lcom/oplus/aiunit/vision/rom;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/rom;", "Lcom/google/gson/JsonObject;", "key", "g", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "tag", "message", "", "b", "Lkotlin/jvm/functions/Function2;", "getLogger", "()Lkotlin/jvm/functions/Function2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function2;)V", "getLogger$annotations", "logger", "Lcom/google/gson/Gson;", "c", "Lkotlin/Lazy;", "d", "()Lcom/google/gson/Gson;", "gson", "TemplateElementAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateParser.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n774#2:122\n865#2,2:123\n1#3:125\n*S KotlinDebug\n*F\n+ 1 TemplateParser.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser\n*L\n64#1:122\n64#1:123,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateParser {

    @NotNull
    public static final TemplateParser a = new TemplateParser();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static Function2<? super String, ? super String, Unit> logger = new Function2() { // from class: com.oplus.aiunit.vision.rym
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return TemplateParser.f((String) obj, (String) obj2);
        }
    };

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sym
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TemplateParser.e();
        }
    });
    public static final int d = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser$TemplateElementAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "jsonElement", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateParser.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser$TemplateElementAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
    public static final class TemplateElementAdapter implements JsonDeserializer<com.heytap.health.watchface.business.creation.category.template.engine.parser.a> {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TemplateElementType.values().length];
                try {
                    iArr[TemplateElementType.IMAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TemplateElementType.TIME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TemplateElementType.TEXT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TemplateElementType.FRAME.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TemplateElementType.STICKER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[TemplateElementType.WIDGET.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[TemplateElementType.UNKNOWN.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.google.gson.JsonDeserializer
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.heytap.health.watchface.business.creation.category.template.engine.parser.a deserialize(@NotNull JsonElement jsonElement, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws JsonParseException {
            JsonObject asJsonObject;
            Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            if (!jsonElement.isJsonObject()) {
                jsonElement = null;
            }
            if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
                throw new JsonParseException("element should be an object");
            }
            JsonElement jsonElement2 = asJsonObject.get("type");
            switch (a.$EnumSwitchMapping$0[TemplateElementType.INSTANCE.a(jsonElement2 != null ? jsonElement2.getAsString() : null).ordinal()]) {
                case 1:
                    Object objDeserialize = context.deserialize(asJsonObject, ImageElement.class);
                    Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
                    return (com.heytap.health.watchface.business.creation.category.template.engine.parser.a) objDeserialize;
                case 2:
                    Object objDeserialize2 = context.deserialize(asJsonObject, TimeElement.class);
                    Intrinsics.checkNotNullExpressionValue(objDeserialize2, "deserialize(...)");
                    return (com.heytap.health.watchface.business.creation.category.template.engine.parser.a) objDeserialize2;
                case 3:
                    Object objDeserialize3 = context.deserialize(asJsonObject, TextElement.class);
                    Intrinsics.checkNotNullExpressionValue(objDeserialize3, "deserialize(...)");
                    return (com.heytap.health.watchface.business.creation.category.template.engine.parser.a) objDeserialize3;
                case 4:
                    Object objDeserialize4 = context.deserialize(asJsonObject, FrameElement.class);
                    Intrinsics.checkNotNullExpressionValue(objDeserialize4, "deserialize(...)");
                    return (com.heytap.health.watchface.business.creation.category.template.engine.parser.a) objDeserialize4;
                case 5:
                    Object objDeserialize5 = context.deserialize(asJsonObject, StickerElement.class);
                    Intrinsics.checkNotNullExpressionValue(objDeserialize5, "deserialize(...)");
                    return (com.heytap.health.watchface.business.creation.category.template.engine.parser.a) objDeserialize5;
                case 6:
                    Object objDeserialize6 = context.deserialize(asJsonObject, WidgetElement.class);
                    Intrinsics.checkNotNullExpressionValue(objDeserialize6, "deserialize(...)");
                    return (com.heytap.health.watchface.business.creation.category.template.engine.parser.a) objDeserialize6;
                case 7:
                    TemplateParser templateParser = TemplateParser.a;
                    return new UnknownElement(templateParser.g(asJsonObject, "id"), templateParser.g(asJsonObject, "titleId"));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser$a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "getTitleId", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParser$a, reason: from toString */
    public static final /* data */ class UnknownElement extends a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String titleId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownElement(@NotNull String id, @NotNull String titleId) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(titleId, "titleId");
            this.id = id;
            this.titleId = titleId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnknownElement)) {
                return false;
            }
            UnknownElement unknownElement = (UnknownElement) other;
            return Intrinsics.areEqual(this.id, unknownElement.id) && Intrinsics.areEqual(this.titleId, unknownElement.titleId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
        @NotNull
        public String getTitleId() {
            return this.titleId;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
        @NotNull
        public TemplateElementType getType() {
            return TemplateElementType.UNKNOWN;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.titleId.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnknownElement(id=" + this.id + ", titleId=" + this.titleId + ")";
        }
    }

    public static final Gson e() {
        return new GsonBuilder().registerTypeAdapter(a.class, new TemplateElementAdapter()).create();
    }

    public static final Unit f(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void i(@NotNull Function2<? super String, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        logger = function2;
    }

    public final Gson d() {
        Object value = gson.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    public final String g(JsonObject jsonObject, String str) {
        String asString;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return "";
        }
        if (!jsonElement.isJsonPrimitive()) {
            jsonElement = null;
        }
        return (jsonElement == null || (asString = jsonElement.getAsString()) == null) ? "" : asString;
    }

    @NotNull
    public final TemplateConfig h(@Nullable String json) throws TemplateParseException {
        if (json == null || StringsKt.isBlank(json)) {
            throw new TemplateParseException("template json is null or blank", null, 2, null);
        }
        try {
            TemplateConfig templateConfig = (TemplateConfig) d().fromJson(json, TemplateConfig.class);
            if (templateConfig == null) {
                throw new TemplateParseException("template json parsed to null", null, 2, null);
            }
            if (StringsKt.isBlank(templateConfig.getTemplateId())) {
                throw new TemplateParseException("template json missing templateId", null, 2, null);
            }
            if (templateConfig.j().isEmpty()) {
                throw new TemplateParseException("template json missing elements", null, 2, null);
            }
            List<a> listJ = templateConfig.j();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (((a) obj).getType() != TemplateElementType.UNKNOWN) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != templateConfig.j().size()) {
                logger.invoke("TemplateParser", "template " + templateConfig.getTemplateId() + " dropped " + (templateConfig.j().size() - arrayList.size()) + " unknown elements");
            }
            return TemplateConfig.b(templateConfig, null, null, null, arrayList, 7, null);
        } catch (JsonSyntaxException e) {
            throw new TemplateParseException("invalid template json", e);
        }
    }
}
