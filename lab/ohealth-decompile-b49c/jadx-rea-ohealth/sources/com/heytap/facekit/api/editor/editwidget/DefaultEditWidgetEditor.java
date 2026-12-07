package com.heytap.facekit.api.editor.editwidget;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.EditorSession;
import com.oplus.aiunit.vision.at6;
import com.oplus.aiunit.vision.dt6;
import com.oplus.aiunit.vision.jf0;
import com.oplus.aiunit.vision.ud7;
import com.oplus.aiunit.vision.vs6;
import com.oplus.aiunit.vision.ws6;
import com.oplus.aiunit.vision.x7a;
import com.oplus.aiunit.vision.xs6;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u0010B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/heytap/facekit/api/editor/editwidget/DefaultEditWidgetEditor;", "Lcom/oplus/aiunit/vision/ws6;", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/ct6;", "sessionProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "index", "providerId", "Lkotlin/Result;", "", "b", "(ILjava/lang/Integer;)Ljava/lang/Object;", "", "fixedColor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Object;", "", "", "elements", "Lcom/oplus/aiunit/vision/xs6;", "c", "(Ljava/util/List;I)Lcom/oplus/aiunit/vision/xs6;", TtmlNode.RUBY_CONTAINER, "d", "(Lcom/oplus/aiunit/vision/xs6;I)V", "Lkotlin/jvm/functions/Function0;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultEditWidgetEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultEditWidgetEditor.kt\ncom/heytap/facekit/api/editor/editwidget/DefaultEditWidgetEditor\n+ 2 FaceKitLogScope.kt\ncom/heytap/facekit/platform/FaceKitLogScopeKt\n+ 3 FaceKitLogScope.kt\ncom/heytap/facekit/platform/FaceKitLogScopeKt$loggedResult$1\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,242:1\n82#2,10:243\n92#2,11:254\n82#2,10:265\n92#2,3:276\n95#2,8:294\n82#2,10:302\n92#2,3:313\n95#2,8:327\n82#2,10:335\n92#2,3:346\n95#2,8:360\n85#3:253\n85#3:275\n85#3:312\n85#3:345\n800#4,11:279\n1549#4:290\n1620#4,3:291\n1559#4:316\n1590#4,3:317\n1593#4:326\n1559#4:349\n1590#4,3:350\n1593#4:359\n800#4,11:368\n27#5,3:320\n30#5:325\n27#5,3:353\n30#5:358\n27#5,3:379\n50#5,4:382\n50#5,4:386\n30#5:390\n215#6,2:323\n215#6,2:356\n*S KotlinDebug\n*F\n+ 1 DefaultEditWidgetEditor.kt\ncom/heytap/facekit/api/editor/editwidget/DefaultEditWidgetEditor\n*L\n36#1:243,10\n36#1:254,11\n62#1:265,10\n62#1:276,3\n62#1:294,8\n79#1:302,10\n79#1:313,3\n79#1:327,8\n111#1:335,10\n111#1:346,3\n111#1:360,8\n36#1:253\n62#1:275\n79#1:312\n111#1:345\n67#1:279,11\n69#1:290\n69#1:291,3\n92#1:316\n92#1:317,3\n92#1:326\n125#1:349\n125#1:350,3\n125#1:359\n144#1:368,11\n95#1:320,3\n95#1:325\n128#1:353,3\n128#1:358\n163#1:379,3\n166#1:382,4\n173#1:386,4\n163#1:390\n96#1:323,2\n129#1:356,2\n*E\n"})
/* loaded from: classes8.dex */
public final class DefaultEditWidgetEditor implements ws6 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<EditorSession> sessionProvider;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/heytap/facekit/api/editor/editwidget/DefaultEditWidgetEditor$a;", "", "<init>", "()V", "", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "KEY_COORDINATES", "Ljava/lang/String;", "KEY_FIXED_COLOR", "KEY_FONT_SIZE", "KEY_ICON_SIZE", "KEY_ID", "KEY_PROVIDER_ID", "KEY_PROVIDER_MODE", "KEY_SEPARATE", "KEY_SIZES", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.api.editor.editwidget.DefaultEditWidgetEditor$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            String upperCase = StringsKt.removePrefix(value, (CharSequence) "#").toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (upperCase.length() == 6) {
                return "#FF" + upperCase;
            }
            return "#" + upperCase;
        }

        public Companion() {
        }
    }

    public DefaultEditWidgetEditor(@NotNull Function0<EditorSession> sessionProvider) {
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        this.sessionProvider = sessionProvider;
    }

    @Override // com.oplus.aiunit.vision.ws6
    @NotNull
    public Object a(@Nullable String fixedColor) {
        Object objM4889constructorimpl;
        ud7 ud7Var = new ud7("FaceKitService", "editWidget.updateColor", "fixedColor=" + fixedColor);
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        ud7Var.a("begin");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (fixedColor != null && !x7a.a(fixedColor)) {
                throw new IllegalArgumentException("editWidget.updateColor fixedColor 非法（需可选 # + 6/8 位 hex）: " + fixedColor);
            }
            EditorSession editorSessionA = dt6.a(this.sessionProvider);
            at6.a(editorSessionA.getManifest());
            int i = 0;
            final xs6 xs6VarC = c(at6.b(editorSessionA.getManifest()).a(), 0);
            d(xs6VarC, 0);
            if (fixedColor != null) {
                JsonArray group = xs6VarC.getGroup();
                final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(group, 10));
                for (Object obj : group) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Object objBuild = (JsonElement) obj;
                    if (i == 0) {
                        JsonObject jsonObject = objBuild instanceof JsonObject ? (JsonObject) objBuild : null;
                        if (jsonObject == null) {
                            jsonObject = new JsonObject(MapsKt.emptyMap());
                        }
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                            jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                        }
                        jsonObjectBuilder.put("mFixedColor", JsonElementKt.JsonPrimitive(INSTANCE.a(fixedColor)));
                        objBuild = jsonObjectBuilder.build();
                    }
                    arrayList.add(objBuild);
                    i = i2;
                }
                jf0.a.c(editorSessionA, new Function0<Unit>() { // from class: com.heytap.facekit.api.editor.editwidget.DefaultEditWidgetEditor$updateColor$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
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
                        xs6VarC.w(new JsonArray(arrayList));
                    }
                }, new Function0<Unit>() { // from class: com.heytap.facekit.api.editor.editwidget.DefaultEditWidgetEditor$updateColor$1$1$2
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                });
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms");
        } else {
            ud7Var.c("end failed cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms", thM4892exceptionOrNullimpl);
        }
        return objM4889constructorimpl;
    }

    @Override // com.oplus.aiunit.vision.ws6
    @NotNull
    public Object b(int index, @Nullable Integer providerId) {
        Object objM4889constructorimpl;
        ud7 ud7Var = new ud7("FaceKitService", "editWidget.update", "index=" + index + " providerId=" + providerId);
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        ud7Var.a("begin");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (providerId != null && vs6.a.a(providerId.intValue()) == null) {
                throw new IllegalArgumentException("editWidget.update providerId=" + providerId + " 不在 EditWidgetDataMap 中");
            }
            EditorSession editorSessionA = dt6.a(this.sessionProvider);
            at6.a(editorSessionA.getManifest());
            final xs6 xs6VarC = c(at6.b(editorSessionA.getManifest()).a(), index);
            d(xs6VarC, index);
            if (providerId != null) {
                JsonArray group = xs6VarC.getGroup();
                final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(group, 10));
                int i = 0;
                for (Object obj : group) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Object objBuild = (JsonElement) obj;
                    if (i == index) {
                        JsonObject jsonObject = objBuild instanceof JsonObject ? (JsonObject) objBuild : null;
                        if (jsonObject == null) {
                            jsonObject = new JsonObject(MapsKt.emptyMap());
                        }
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                            jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                        }
                        jsonObjectBuilder.put("mProviderId", JsonElementKt.JsonPrimitive(providerId.toString()));
                        objBuild = jsonObjectBuilder.build();
                    }
                    arrayList.add(objBuild);
                    i = i2;
                }
                jf0.a.c(editorSessionA, new Function0<Unit>() { // from class: com.heytap.facekit.api.editor.editwidget.DefaultEditWidgetEditor$update$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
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
                        xs6VarC.w(new JsonArray(arrayList));
                    }
                }, new Function0<Unit>() { // from class: com.heytap.facekit.api.editor.editwidget.DefaultEditWidgetEditor$update$1$1$2
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                });
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms");
        } else {
            ud7Var.c("end failed cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms", thM4892exceptionOrNullimpl);
        }
        return objM4889constructorimpl;
    }

    public final xs6 c(List<? extends Object> elements, int index) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (obj instanceof xs6) {
                arrayList.add(obj);
            }
        }
        xs6 xs6Var = (xs6) CollectionsKt.firstOrNull((List) arrayList);
        if (xs6Var != null) {
            return xs6Var;
        }
        throw new IllegalStateException("manifest 在 style0 内不存在 EditWidget 容器（子项总数=0），无法按 index=" + index + " 定位");
    }

    public final void d(xs6 container, int index) {
        int size = container.getGroup().size();
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("EditWidget group 子项 index=" + index + " 越界（总数=" + size + "）");
        }
    }
}
